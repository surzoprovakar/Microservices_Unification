package edu.mjuniter;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.RequestMapping;

//only valid with spring versions after 5.0
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PatchExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import edu.mjuniter.endpoints.ClientEndpoint;
import edu.mjuniter.endpoints.ServerEndpoint;
import edu.mjuniter.endpoints.HttpMethod;
import edu.mjuniter.repositories.NeoRepository;

import org.aspectj.apache.bcel.generic.Type;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import spoon.reflect.code.CtAbstractInvocation;
import spoon.reflect.code.CtAssignment;
import spoon.reflect.code.CtBinaryOperator;
import spoon.reflect.code.CtBlock;
import spoon.reflect.code.CtCodeElement;
import spoon.reflect.code.CtConstructorCall;
import spoon.reflect.code.CtExpression;
import spoon.reflect.code.CtIf;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.code.CtLiteral;
import spoon.reflect.code.CtLocalVariable;
import spoon.reflect.code.CtStatement;
import spoon.reflect.code.CtVariableAccess;
import spoon.reflect.code.CtVariableRead;
import spoon.reflect.code.CtVariableWrite;
import spoon.reflect.cu.SourcePosition;
import spoon.reflect.declaration.CtAnnotation;
import spoon.reflect.declaration.CtClass;
import spoon.reflect.declaration.CtElement;
import spoon.reflect.declaration.CtExecutable;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtPackage;
import spoon.reflect.declaration.CtParameter;
import spoon.reflect.declaration.CtType;
import spoon.reflect.declaration.CtVariable;
import spoon.reflect.reference.CtExecutableReference;
import spoon.reflect.reference.CtLocalVariableReference;
import spoon.reflect.reference.CtTypeReference;
import spoon.reflect.reference.CtVariableReference;
import spoon.reflect.visitor.CtScanner;
import spoon.reflect.visitor.CtVisitable;
import spoon.reflect.visitor.Filter;
import spoon.reflect.visitor.filter.TypeFilter;
import spoon.reflect.factory.Factory;
import spoon.reflect.declaration.CtInterface;

public class Microservice {
    private String name;
    private List<ServerEndpoint> serverEndpoints;
    private List<ClientEndpoint> clientEndpoints;
    private Factory factory;
    private CtPackage servPack;
    private String basePath;
    private Map<String, String> serviceNameToPath;

    //globals for uri extraction
    private boolean foundArg;
    private List<CtExpression<?>> uriArgumentExpressions;
    private CtIf ifStatement;
    private CtVariableRead<?> uriVarRead;
    private Boolean isFixed;

    private static final List<Class<? extends Annotation>> SPRING_MAPPING_ANNOTATIONS = Arrays.asList(
        RequestMapping.class,
        GetMapping.class,
        PostMapping.class,
        PutMapping.class,
        DeleteMapping.class,
        PatchMapping.class
    );

    //for after spring 5.0
    private static final List<Class<? extends Annotation>> SPRING_EXCHANGE_ANNOTATIONS = Arrays.asList(
        HttpExchange.class,
        GetExchange.class,
        PostExchange.class,
        PutExchange.class,
        DeleteExchange.class,
        PatchExchange.class
    );

    public Microservice(Factory factory, CtPackage servPack, Map<String,String> serviceNameToPath, String basePath){
        this.factory = factory;
        this.servPack = servPack;
        this.serviceNameToPath = serviceNameToPath;
        this.basePath = basePath;
        name = servPack.getSimpleName();
 
        serverEndpoints = new ArrayList<ServerEndpoint>();
        clientEndpoints = new ArrayList<ClientEndpoint>();

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addMicroservice(name);
    }

    public String getBasePath() {
        return basePath;
    }

    public CtPackage getPackage() {
        return servPack;
    }

    public List<ServerEndpoint> getServerEndpoints(){
        return serverEndpoints;
    }

    public List<ClientEndpoint> getClientEndpoints(){
        return clientEndpoints;
    }


    public String getName(){
        return name;
    }

    //must recursively search through the microservice's /src/main/java directory looking for Controllers and Clients
    public void analyze(){
        System.out.println("Beginning analysis of " + name);   

        //the filter first finds any elements that could contain endpoints
        //then the extractor extracts all endpoints from the element

        //look for all server elements
        System.out.println("\tServer Endpoints:");
        for (CtElement elementWithEndpoints : servPack.getElements(new ServerFilter())) {
            //now look for the endpoint urls
            extractServerEndpoints(elementWithEndpoints);
        }

        //look for all client elements
        System.out.println("\tClient Endpoints:");
        for (CtElement elementWithEndpoints : servPack.getElements(new ClientFilter())) {
            //now look for the endpoint
            extractClientEndpoints(elementWithEndpoints);
        }
    }


    //extracts the uri endpoints out of any CtElement
    //only supports extraction from a limited amount of annotations
    private void extractServerEndpoints(CtElement element){
        if (element instanceof CtClass){
            CtClass<?> ctClass = (CtClass<?>)element;
            
            if (ctClass.hasAnnotation(org.springframework.web.bind.annotation.RestController.class) || 
                ctClass.hasAnnotation(org.springframework.stereotype.Controller.class)){

                //get shared uri if possible
                String sharedUri = "";
                if (ctClass.hasAnnotation(org.springframework.web.bind.annotation.RequestMapping.class)){
                    CtTypeReference<RequestMapping> reqMapRef= factory.Type().createReference(org.springframework.web.bind.annotation.RequestMapping.class);
                    sharedUri = ctClass.getAnnotation(reqMapRef).getValue("value").toString().replaceAll("\"", "");
                }

                for (CtMethod<?> method : ctClass.getAllMethods()){
                    //check for any of the possible SPRING_MAPPING_ANNOTATIONS within a controller class
                    for (Class<? extends Annotation> annClass : SPRING_MAPPING_ANNOTATIONS){
                        if (method.hasAnnotation(annClass)) {
                            CtTypeReference<? extends Annotation> mapRef = factory.Type().createReference(annClass);
                            CtAnnotation<?> curAnn = method.getAnnotation(mapRef);

                            HttpMethod httpMethod = null;
                            if (curAnn.getValues().containsValue("method"))
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getValue("method").toString().substring(54));
                            else if (curAnn.getValues().containsKey("method"))
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getValue("method").toString().substring(14));
                            else
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getName().substring(0, curAnn.getName().indexOf("Mapping")));

                            String curUri = "";
                            String path = curAnn.getValue("path").toString();
                            if (!path.equals("new java.lang.String[]{  }") && !path.equals("new String[]{  }")) curUri += path;
                            String value = curAnn.getValue("value").toString();
                            if (!value.equals("new java.lang.String[]{  }") && !value.equals("new String[]{  }")) curUri += value;

                            curUri = curUri.replaceAll("\"", "").replaceAll("\\{.*?\\}", "{pathVariable}");
                            if (!curUri.contains("/")) curUri = "";
                            if (sharedUri != "") curUri = sharedUri + curUri;
                            if (curUri.startsWith("/")) curUri = curUri.substring(1);
                            if (basePath != null) curUri = basePath + "/" + curUri;

                            //search for all parameters, they will have @PathVariable or @RequestBody annotations
                            //  these annotations are not needed but the parameters can be used by the api method
                            List<CtParameter<?>> params = new ArrayList<CtParameter<?>>();
                            for (CtParameter<?> mParam : method.getParameters()){

                                CtParameter<?> param = factory.createParameter();
                                //copy type and name, not the annotation
                                param.setType(mParam.getType().clone());
                                param.setSimpleName(mParam.getSimpleName());
                                param.addAnnotation(mParam.getAnnotation(factory.Type().createReference(org.springframework.web.bind.annotation.RequestHeader.class)));
                                params.add(param);
                            }

                            CtBlock<?> body = method.getBody();

                            CtTypeReference<?> returnType = method.getType();
                            
                            ServerEndpoint serverEndpoint= new ServerEndpoint(name, curUri, httpMethod, params, body, returnType, method, this);
                            serverEndpoints.add(serverEndpoint);
                            System.out.println("\t\t" + serverEndpoint.toString());
                        }
                    }
                }
            }
        }
    }

    //extracts the uri endpoints out of any CtElement
    //only supports extraction from a limited amount of annotations
    private void extractClientEndpoints(CtElement element){
        if (element instanceof CtInterface){
            CtInterface<?> ctInt = (CtInterface<?>)element;

            //Spring HttpExchange only for after spring 5.0
            if (ctInt.hasAnnotation(org.springframework.web.service.annotation.HttpExchange.class)){

                //get shared uri if possible
                CtTypeReference<HttpExchange> httpExRef = factory.Type().createReference(org.springframework.web.service.annotation.HttpExchange.class);
                String sharedUri = ctInt.getAnnotation(httpExRef).getValue("value").toString().replaceAll("\"", "");
    
                for (CtMethod<?> method : ctInt.getAllMethods()){
                    //check for any of the possible SPRING_EXCHANGE_ANNOTATIONS within a HttpExchange interface
                    for (Class<? extends Annotation> annClass : SPRING_EXCHANGE_ANNOTATIONS){
                        if (method.hasAnnotation(annClass)) {
                            CtTypeReference<? extends Annotation> exRef = factory.Type().createReference(annClass);
                            CtAnnotation<?> curAnn = method.getAnnotation(exRef);

                            String curUri = curAnn.getValue("value").toString();
                            curUri = curUri.replaceAll("\"", "").replaceAll("\\{.*?\\}", "{pathVariable}");
                            if (sharedUri != "") curUri = sharedUri + curUri;
                            if (curUri.startsWith("/")) curUri = curUri.substring(1);

                            HttpExchange map = curAnn.getAnnotationType().getActualClass().getAnnotation(HttpExchange.class);
                            HttpMethod httpMethod = HttpMethod.valueOfIgnoreCase(map.method());
                            
                            ClientEndpoint clientEndpoint = new ClientEndpoint(name, curUri, httpMethod, method);
                            clientEndpoints.add(clientEndpoint);
                            System.out.println("\t\t" + clientEndpoint.toString());
                        }
                    }
                }
            }
        
            //Spring Openfeign
            if (ctInt.hasAnnotation(org.springframework.cloud.openfeign.FeignClient.class)){
                CtTypeReference<FeignClient> feignRef = factory.Type().createReference(org.springframework.cloud.openfeign.FeignClient.class);
                String sharedUri = null;
                String clientServiceName = ctInt.getAnnotation(feignRef).getValueAsString("name");
                if (clientServiceName!= null && serviceNameToPath.get(clientServiceName)!=null) sharedUri = serviceNameToPath.get(clientServiceName); //replace with a better method
                
                for (CtMethod<?> method : ctInt.getAllMethods()){
                    //check for any of the possible SPRING_MAPPING_ANNOTATIONS within a controller class
                    for (Class<? extends Annotation> annClass : SPRING_MAPPING_ANNOTATIONS){
                        if (method.hasAnnotation(annClass)) {
                            CtTypeReference<? extends Annotation> mapRef = factory.Type().createReference(annClass);
                            CtAnnotation<?> curAnn = method.getAnnotation(mapRef);

                            HttpMethod httpMethod = null;
                            if (curAnn.getValues().containsValue("method"))
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getValue("method").toString().substring(54));
                            else if (curAnn.getValues().containsKey("method"))
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getValue("method").toString().substring(14));
                            else
                                httpMethod = HttpMethod.valueOfIgnoreCase(curAnn.getName().substring(0, curAnn.getName().indexOf("Mapping")));

                            String curUri = "";
                            String path = curAnn.getValue("path").toString();
                            if (!path.equals("new java.lang.String[]{  }")) curUri = path;
                            String value = curAnn.getValue("value").toString();
                            if (!value.equals("new java.lang.String[]{  }")) curUri = value;

                            if (sharedUri != null) curUri = sharedUri + curUri;
                            curUri = curUri.replaceAll("\"", "")
                                .replace(Character.toString('$'), "")
                                .replaceAll("\\{.*?\\}", "{pathVariable}");
                            if (curUri.startsWith("/")) curUri = curUri.substring(1);

                            ClientEndpoint clientEndpoint = new ClientEndpoint(name, curUri, httpMethod, method);
                            clientEndpoints.add(clientEndpoint);
                            System.out.println("\t\t" + clientEndpoint.toString());
                        }
                    }
                }

            }

        }


        if (element instanceof CtClass){

            // For the outdated Spring RestTemplate
            //      Looks for any use of the method RestTemplate.exchange()
            CtTypeReference<org.springframework.web.client.RestTemplate> restRef = factory.Type().createReference(org.springframework.web.client.RestTemplate.class);

            for (CtInvocation<?> invocation : element.getElements(new TypeFilter<>(CtInvocation.class))){
                List<CtExpression<?>> argumentExpressions = new ArrayList<CtExpression<?>>();
                CtExecutableReference<?> executable = invocation.getExecutable();
                if (executable != null && "exchange".equals(executable.getSimpleName()) && executable.getDeclaringType().equals(restRef)) {
                    //Now must process data into a clientEndpoint

                    //use global variables
                    foundArg = false;
                    uriArgumentExpressions = argumentExpressions;
                    ifStatement = null;
                    isFixed = false;

                    String curUri = uriExtractor(invocation.getArguments().get(0));
                    if (curUri == null) {
                        //error extracting the uri because of uncertain or condition url with an if statement

                        CtBlock<?> methodBody = invocation.getParent(CtMethod.class).getBody();
                        CtElement invocationParent = invocation.getParent(); //either an assignment or a local variable, it must be changed to an assignment

                        //move up the if statement to right after the exchange invocation
                        methodBody.removeStatement(ifStatement);
                        if (invocationParent instanceof CtStatement) {
                            ((CtStatement)invocationParent).insertAfter(ifStatement);
                        }
                        
                        //change the exchange invocation to just be a declaration of the output (and store the invocation)
                        CtVariableReference<?> exchangeResultVariableReference = null;
                        if (invocationParent instanceof CtLocalVariable) {
                            ((CtLocalVariable<?>)invocationParent).setAssignment(factory.Code().createLiteral(null));
                            exchangeResultVariableReference = ((CtLocalVariable<?>)invocationParent).getReference();
                        } else if (invocationParent instanceof CtAssignment){
                            exchangeResultVariableReference = ((CtVariableAccess<?>)((CtAssignment<?,?>)invocationParent).getAssigned()).getVariable();
                        } else {
                            System.out.println("MJUniter Error");
                        }
                        

                        //find the parts of the if statement where each of the uri assignments happen
                        //put the invocations right after each of these uri assignments

                        List<CtInvocation<?>> newInvocations = new ArrayList<CtInvocation<?>>();
                        CtAssignment<?, ?> curAssignment;
                        CtVariableAccess<?> curAccess = uriVarRead;
                        while (curAccess != null && (curAssignment = findMostRecentAssignment(curAccess, ifStatement)) != null) {
                            if (curAssignment.getAssigned() instanceof CtVariableAccess) curAccess = (CtVariableAccess<?>)curAssignment.getAssigned();
                            
                            List<CtExpression<?>> copiedArgs = new ArrayList<CtExpression<?>>();
                            for (CtExpression<?> arg : invocation.getArguments()) copiedArgs.add(arg.clone());

                            CtAssignment<?, ?> newAssignment = factory.createVariableAssignment(
                                (CtVariableReference<Object>) exchangeResultVariableReference.clone(), 
                                false, 
                                factory.createInvocation(invocation.getTarget().clone(), invocation.getExecutable().clone(), copiedArgs));

                            newInvocations.add((CtInvocation<?>)newAssignment.getAssignment());
                            curAssignment.insertAfter(newAssignment);
                        }
                        
                        isFixed = true;
                        //try to resume but make endpoints for each of the uri assignments
                        for (CtInvocation<?> fixedInvocation : newInvocations){
                            argumentExpressions = new ArrayList<CtExpression<?>>();
                            executable = fixedInvocation.getExecutable();
                            if (executable != null && "exchange".equals(executable.getSimpleName()) && executable.getDeclaringType().equals(restRef)) {
                                //Now must process data into a clientEndpoint
            
                                //use global variables
                                foundArg = false;
                                uriArgumentExpressions = argumentExpressions;
                                ifStatement = null;

                                curUri = uriExtractor(fixedInvocation.getArguments().get(0));

                                if (curUri.charAt(0) == '/') curUri = curUri.substring(1);

                                //get the body variables stored in the request entity if any. header is also stored there..
                                for (CtExpression<?> arg : invocation.getArguments()) {
                                    if (!(arg instanceof CtBinaryOperator) && arg.getType().getQualifiedName().equals("org.springframework.http.HttpEntity")) {
                                        if (arg instanceof CtVariableRead) {
                                            CtVariableRead<?> variableRead = (CtVariableRead<?>) arg;

                                            CtAssignment<?,?> recentAssignment = findMostRecentAssignment(variableRead, variableRead.getParent(CtMethod.class));
                                            CtExpression<?> httpConExpression = null;
                                            if (recentAssignment != null)
                                                httpConExpression = findMostRecentAssignment(variableRead, variableRead.getParent(CtMethod.class)).getAssignment();
                                            if (httpConExpression == null)
                                                httpConExpression = variableRead.getVariable().getDeclaration().getDefaultExpression();


                                            if (httpConExpression instanceof CtAbstractInvocation) {
                                                CtAbstractInvocation<?> inv = (CtAbstractInvocation<?>)httpConExpression;
                                                argumentExpressions.addAll(inv.getArguments());
                                            }  
                                        } else if (arg instanceof CtConstructorCall) {
                                            CtConstructorCall<?> con = (CtConstructorCall<?>)arg;
                                            argumentExpressions.addAll(con.getArguments());
                                        }
                                    }
                                }

                                String hm = fixedInvocation.getArguments().get(1).toString();
                                HttpMethod httpMethod = HttpMethod.valueOfIgnoreCase(hm.substring(hm.lastIndexOf('.')+1));

                                ClientEndpoint clientEndpoint = new ClientEndpoint(name, curUri, httpMethod, fixedInvocation, argumentExpressions);
                                clientEndpoints.add(clientEndpoint);
                                System.out.println("\t\t" + clientEndpoint.toString());
                            }
                        }

                    } else {

                        
                        if (curUri.charAt(0) == '/') curUri = curUri.substring(1);

                        //get the body variables stored in the request entity if any. header is also stored there..
                        for (CtExpression<?> arg : invocation.getArguments()) {
                            if (!(arg instanceof CtBinaryOperator) && arg.getType().getQualifiedName().equals("org.springframework.http.HttpEntity")) {
                                if (arg instanceof CtVariableRead) {
                                    CtVariableRead<?> variableRead = (CtVariableRead<?>) arg;

                                    CtAssignment<?,?> recentAssignment = findMostRecentAssignment(variableRead, variableRead.getParent(CtMethod.class));
                                    CtExpression<?> httpConExpression = null;
                                    if (recentAssignment != null)
                                        httpConExpression = findMostRecentAssignment(variableRead, variableRead.getParent(CtMethod.class)).getAssignment();
                                    if (httpConExpression == null)
                                        httpConExpression = variableRead.getVariable().getDeclaration().getDefaultExpression();


                                    if (httpConExpression instanceof CtAbstractInvocation) {
                                        CtAbstractInvocation<?> inv = (CtAbstractInvocation<?>)httpConExpression;
                                        argumentExpressions.addAll(inv.getArguments());
                                    }  
                                } else if (arg instanceof CtConstructorCall) {
                                    CtConstructorCall<?> con = (CtConstructorCall<?>)arg;
                                    argumentExpressions.addAll(con.getArguments());
                                }
                            }
                        }

                        String hm = invocation.getArguments().get(1).toString();
                        HttpMethod httpMethod = HttpMethod.valueOfIgnoreCase(hm.substring(hm.lastIndexOf('.')+1));

                        ClientEndpoint clientEndpoint = new ClientEndpoint(name, curUri, httpMethod, invocation, argumentExpressions);
                        clientEndpoints.add(clientEndpoint);
                        System.out.println("\t\t" + clientEndpoint.toString());
                    }
                }
            }
        }
    }

    // Recursively searches a CtExpression to find hard coded string literals used to build the URI
    private String uriExtractor(CtExpression<?> exp) {
        String curUri = "";

        //Can be a string literal, variable read, invocation, or sum of expressions - these are all that are considered

        if (exp instanceof CtLiteral) {
            curUri += exp.toString().replace("\"", "");
            foundArg = true;
        }
        else if (exp instanceof CtVariableRead) {
            CtVariableRead<?> variableRead = (CtVariableRead<?>) exp;

            CtExpression<?> recentChange = null;

            //must look for the most recent assign of the variable, then look for the declaration
            CtAssignment<?, ?> recentAssignment = findMostRecentAssignment(variableRead, variableRead.getParent(CtMethod.class));

            if (recentAssignment != null){
                recentChange = recentAssignment.getAssignment();
                
                if (!isFixed && recentAssignment.getParent(CtIf.class)!= null) {
                    //while loop to look for other assignments not yet considered
                    CtAssignment<?, ?> otherAssignment = findMostRecentAssignment((CtVariableWrite<?>)recentAssignment.getAssigned(), recentAssignment.getParent(CtIf.class));
                    if (otherAssignment!= null) {
                        ifStatement = recentAssignment.getParent(CtIf.class);
                        uriVarRead = variableRead;
                        return null; //uncertain url the method must be reworked to provide certain urls
                    }
                }
            } else {
                recentChange = variableRead.getVariable().getDeclaration().getDefaultExpression();
            }

            if (recentChange != null) {
                String nextUri = uriExtractor(recentChange);
                if (nextUri != null)
                    curUri += nextUri;
                else return null;
            }
            else {
                //likely a parameter
                if (foundArg){ 
                    curUri += "{pathVariable}";
                    uriArgumentExpressions.add(exp);
                }
                foundArg = true;
            }
        }
        else if (exp instanceof CtInvocation) {
            //any invocation in the beginning of the uri is likely a service identifier, else it is likely a path variable
            if (foundArg){
                curUri += "{pathVariable}";
                uriArgumentExpressions.add(exp);
            } 
            foundArg = true;
        }
        else if (exp != null) {
            //it is likely a sum of expressions
            for (CtElement ele : exp.getDirectChildren()){
                if (ele instanceof CtExpression) {
                    String nextUri = uriExtractor((CtExpression<?>)ele);
                    if (nextUri != null)
                        curUri += nextUri;
                    else return null;
                }
            }
        }
        return curUri;
    }

    public CtAssignment<?, ?> findMostRecentAssignment(CtVariableAccess<?> ctVariableAccess, CtVisitable scope) {
        // Get the variable reference from the CtVariableRead
        CtVariableReference<?> varRef = ctVariableAccess.getVariable();
        List<CtVariableAccess<?>> accesses = new ArrayList<CtVariableAccess<?>>();

        // Custom scanner to collect assignments for the variable
        CtScanner scanner = new CtScanner() {
            
            @Override
            public <T> void visitCtLocalVariableReference(CtLocalVariableReference<T> reference) {
                if (reference.equals(varRef) && (reference.getParent() instanceof CtVariableAccess)){
                    accesses.add((CtVariableAccess<?>)reference.getParent());
                }
                super.visitCtLocalVariableReference(reference);
            }
        };

        // Scan the parent method or scope for accesses
        scope.accept(scanner);


        //get the one that matches the ctVariableAccess, then remove it and all that come before it (list is backward in order of the code)
        //not the most efficient way to do this but the list should never be that long.
        int index = 0;
        int removeAfterIndex = accesses.size();
        for (CtVariableAccess<?> access: accesses) {
            if (access.getParent() == ctVariableAccess.getParent() ) {
                removeAfterIndex = index;
                break;
            }
            index++;
        }
        int oldSize = accesses.size();
        for (int i = 0; i < oldSize - removeAfterIndex; i++) {
            accesses.remove(removeAfterIndex);
        }

        List<CtAssignment<?, ?>> assignments = new ArrayList<>();
        for (CtVariableAccess<?> access : accesses) {
            if (access.getParent() instanceof CtAssignment) {
                assignments.add((CtAssignment<?,?>)access.getParent());
            }
        }

        if (assignments.isEmpty()) return null;
    
        // Get the most recent assignment or declaration
        CtAssignment<?, ?> mostRecentAssignment = assignments.get(assignments.size()-1);
        return mostRecentAssignment;
    }


    // Custom filter to search for controller classes with either @RestController or @Controller annotation
    private static class ServerFilter implements Filter<CtElement> {
        @Override
        public boolean matches(CtElement element) {
            return 
                element.hasAnnotation(org.springframework.web.bind.annotation.RestController.class) || 
                element.hasAnnotation(org.springframework.stereotype.Controller.class);

        }
    }

    // Custom filter to search for client elements 
    private static class ClientFilter implements Filter<CtElement> {
        @Override
        public boolean matches(CtElement element) {
            return 
                element.hasAnnotation(org.springframework.web.service.annotation.HttpExchange.class) ||
                element.hasAnnotation(org.springframework.cloud.openfeign.FeignClient.class) ||
                element.hasAnnotation(org.springframework.stereotype.Service.class);
        }
    }
}