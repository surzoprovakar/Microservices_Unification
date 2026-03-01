package edu.mjuniter;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import org.springframework.data.repository.CrudRepository;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;



import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import edu.mjuniter.endpoints.ClientEndpoint;
import edu.mjuniter.endpoints.ServerEndpoint;

import spoon.reflect.declaration.*;
import spoon.reflect.visitor.Filter;
import spoon.reflect.visitor.filter.AnnotationFilter;
import spoon.reflect.visitor.filter.TypeFilter;
import spoon.support.util.ModelList;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import static org.springframework.http.ResponseEntity.ok;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;

import spoon.Launcher;
import spoon.processing.AbstractProcessor;
import spoon.reflect.CtModel;
import spoon.reflect.CtModelImpl.CtRootPackage;
import spoon.reflect.code.BinaryOperatorKind;
import spoon.reflect.code.CtAssignment;
import spoon.reflect.code.CtBinaryOperator;
import spoon.reflect.code.CtBlock;
import spoon.reflect.code.CtCatch;
import spoon.reflect.code.CtConditional;
import spoon.reflect.code.CtConstructorCall;
import spoon.reflect.code.CtExecutableReferenceExpression;
import spoon.reflect.code.CtExpression;
import spoon.reflect.code.CtFieldAccess;
import spoon.reflect.code.CtFieldRead;
import spoon.reflect.code.CtForEach;
import spoon.reflect.code.CtIf;
import spoon.reflect.code.CtInvocation;
import spoon.reflect.code.CtLocalVariable;
import spoon.reflect.code.CtNewClass;
import spoon.reflect.code.CtThisAccess;
import spoon.reflect.code.CtTryWithResource;
import spoon.reflect.code.CtVariableAccess;
import spoon.reflect.code.CtVariableRead;
import spoon.reflect.cu.CompilationUnit;
import spoon.reflect.reference.CtExecutableReference;
import spoon.reflect.reference.CtFieldReference;
import spoon.reflect.reference.CtPackageReference;
import spoon.reflect.reference.CtReference;
import spoon.reflect.reference.CtTypeMemberWildcardImportReference;
import spoon.reflect.reference.CtTypeReference;
import spoon.reflect.factory.Factory;

import lombok.Data;

//this class will take in all of the microservice objects (use names and paths)
//  and uses it along with the neo4j repository's analysis to build the united service
public class UnitedSystem {
    private static final boolean USE_MODULES = false;

    private List<Microservice> services;
    private Launcher launcher;
    private CtModel model;
    private Factory factory;
    private String path;
    private String[] serviceNames;
    private CtPackage modPack;
    private String outfile;
    
    private int localVarCounter;

    private int internalClientEndpoints = 0;
    private int internalServerEndpoints = 0;
    
    /*
     * Constructor
     */
    public UnitedSystem(String path, String[] serviceNames, String[] basePaths, String[] javaDependencies, boolean[] basePathsRemoved, String outfile){
        this.path = path;
        this.serviceNames = serviceNames;
        this.outfile = outfile;
        services = new ArrayList<Microservice>();
        launcher = new Launcher();
        launcher.getEnvironment().setAutoImports(true);

        if (USE_MODULES) launcher.getEnvironment().setComplianceLevel(9);

        buildTempServices(javaDependencies);
        buildDependencies(javaDependencies);

        launcher.addInputResource(outfile + "-temp");
        launcher.run();
        model = launcher.getModel();
        factory = launcher.getFactory();

        modPack = model.getRootPackage().getPackage("modules");

        
        Map<String,String> serviceNameToPath = new HashMap<String,String>();
        for (int serviceIndex = 0; serviceIndex < serviceNames.length; serviceIndex++) {
            if (basePaths != null && (basePathsRemoved == null || !basePathsRemoved[serviceIndex])) 
                serviceNameToPath.put(serviceNames[serviceIndex], basePaths[serviceIndex]);
        }

        //now build all of the Microservices
        for (int serviceIndex = 0; serviceIndex < serviceNames.length; serviceIndex++) {
            CtPackage servPack = modPack.getPackage(serviceNames[serviceIndex].replace("-", ""));
            Microservice newService;
            if (basePaths != null)
                newService = new Microservice(factory, servPack, serviceNameToPath, basePaths[serviceIndex]);
            else 
                newService = new Microservice(factory, servPack, serviceNameToPath, null);
            services.add(newService);
        }
    }

    /*
     * Analyze each individual service and then match endpoints
     */
    public void analyzeServices(){
        for (Microservice service : services){
            service.analyze();
        }

        checkInternalEndpoints();
    }

    //builds the modular monolith
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public void buildMonolith(){
        modPack = model.getRootPackage().getPackage("modules");

        //need to create a new main class to start everything up
        buildMainClass(modPack);

        //REFACTOR ALL SERVER ENDPOINTS
        for (Microservice service : services){
            CtPackage servPack = service.getPackage();
            removeMainClass(servPack);
            CtClass<?> apiClass = null;
            for (ServerEndpoint serverEndpoint : service.getServerEndpoints()){
                if (serverEndpoint.isInternal()){
                    internalServerEndpoints++;
                    if (apiClass == null) apiClass = buildApiClass(service);

                    //if the controller method, requires authorization, create a copy that does not - this does not compromise security
                    if (serverEndpoint.getControllerMethod().hasAnnotation(org.springframework.security.access.prepost.PreAuthorize.class)) {
                        CtMethod copiedMethod = serverEndpoint.getControllerMethod().clone();
                        copiedMethod.setAnnotations(Collections.emptyList());
                        copiedMethod.setSimpleName(copiedMethod.getSimpleName() + "Local");
                        serverEndpoint.getControllerMethod().getParent(CtClass.class).addMethod(copiedMethod);
                        serverEndpoint.setControllerMethod(copiedMethod);
                    }

                    //create a public method in the service's api class with the same logic as the endpoint's method
                    CtMethod<?> apiMeth = launcher.getFactory().createMethod();
                    apiMeth.setSimpleName(serverEndpoint.getApiMethodName());
                    apiMeth.setType(serverEndpoint.getReturnType());
                    apiMeth.addModifier(ModifierKind.PUBLIC);
                    //add all of the parameters used in that communication of that endpoint - except for RequestHeaders
                    List<CtParameter<?>> apiMethParams = new ArrayList<CtParameter<?>>();
                    for (CtParameter<?> param : serverEndpoint.getParams()) {
                        if (!param.hasAnnotation(org.springframework.web.bind.annotation.RequestHeader.class)) apiMethParams.add(param);
                        else {
                            CtParameter reqParam = param.clone();
                            CtAnnotation reqAnn = reqParam.getAnnotation(factory.Type().createReference(org.springframework.web.bind.annotation.RequestHeader.class));
                            reqParam.removeAnnotation(reqAnn);
                            apiMethParams.add(reqParam);
                        }
                    }
                    apiMeth.setParameters(apiMethParams); 
                    apiClass.addMethod(apiMeth);

                    //add controller field if not aready there
                    CtTypeReference<?> controllerClass = serverEndpoint.getControllerMethod().getParent(CtClass.class).getReference();
                    String fieldName = Character.toLowerCase(controllerClass.getSimpleName().charAt(0)) + controllerClass.getSimpleName().substring(1);
                    CtField<?> controllerClassField = factory.createField();
                    controllerClassField.setSimpleName(fieldName);
                    controllerClassField.setType(controllerClass);
                    CtTypeReference<org.springframework.beans.factory.annotation.Autowired> compRef = factory.Type().createReference(org.springframework.beans.factory.annotation.Autowired.class);
                    controllerClassField.addAnnotation(factory.createAnnotation(compRef));
                    
                    //add or find controller field
                    boolean hadConField = false;
                    for (CtField<?> field : apiClass.getFields()){
                        if (field.equals(controllerClassField)){
                            hadConField = true;
                            controllerClassField = field;
                            break;
                        }
                    }
                    if (!hadConField) apiClass.addFieldAtTop(controllerClassField);

                    CtFieldRead fieldRead = factory.createFieldRead();
                    fieldRead.setVariable(controllerClassField.getReference());

                    List<CtExpression<?>> args = new ArrayList<CtExpression<?>>();
                    for (CtParameter<?> param : serverEndpoint.getParams()){
                        CtExpression argumentExpression;
                        
                        
                        CtVariableRead variableRead = launcher.getFactory().createVariableRead();
                        variableRead.setVariable(param.getReference());
                        argumentExpression = variableRead;
                        args.add(argumentExpression);
                    }
                    
                    CtInvocation newInvocation = factory.createInvocation(
                        fieldRead, 
                        serverEndpoint.getControllerMethod().getReference(),
                        args
                    );

                    if (!serverEndpoint.getControllerMethod().getType().equals(factory.Type().voidPrimitiveType())) {
                        apiMeth.setBody(factory.createReturn().setReturnedExpression(newInvocation));
                    } else {
                        apiMeth.setBody(newInvocation);
                    }

                    
                    serverEndpoint.setApiMethod(apiMeth);
                }
            }
        }

        //REFACTOR ALL CLIENT ENDPOINTS
        for (Microservice service : services){
            CtPackage clientPack = service.getPackage();
            CtClass<?> clientClass = null;
            for (ClientEndpoint clientEndpoint : service.getClientEndpoints()){
                if (clientEndpoint.isInternal()){
                    internalClientEndpoints++;

                    //build clientClass if not already built
                    if (clientClass == null) clientClass = buildClientClass(service);
                    ServerEndpoint serverEndpoint = clientEndpoint.getServerEndpoint();

                    //add api field for controller if not already exists
                    CtTypeReference<?> apiClassRef = clientEndpoint.getServerEndpoint().getApiMethod().getParent(CtClass.class).getReference();
                    String fieldName = Character.toLowerCase(apiClassRef.getSimpleName().charAt(0)) + apiClassRef.getSimpleName().substring(1);
                    CtField<?> apiClassField = factory.createField();
                    apiClassField.setSimpleName(fieldName);
                    apiClassField.setType(apiClassRef);
                    CtTypeReference<org.springframework.beans.factory.annotation.Autowired> compRef = factory.Type().createReference(org.springframework.beans.factory.annotation.Autowired.class);
                    apiClassField.addAnnotation(factory.createAnnotation(compRef));
                    boolean hadApiField = false;
                    for (CtField<?> field : clientClass.getFields()){
                        if (field.equals(apiClassField)){
                            hadApiField = true;
                            apiClassField = field;
                            break;
                        }
                    }
                    if (!hadApiField) clientClass.addFieldAtTop(apiClassField);


                    //add method for the endpoint if not already exists
                    //  first get method name, parameters, and parameter types
                    String clientMethodName = serverEndpoint.getApiMethodName();

                    //can only add a parameter if the server endpoint will accept it -> sometimes they do not accept headers
                    List<CtParameter<?>> clientParams = new ArrayList<CtParameter<?>>();
                    List<CtTypeReference<?>> clientParamTypes = new ArrayList<CtTypeReference<?>>();
                    CtTypeReference<HttpHeaders> headersRef = factory.Type().createReference(org.springframework.http.HttpHeaders.class);

                    int clientArgIndex = 0;
                    int serverParamIndex = 0;
                    
                    if (clientEndpoint.getOriginalMethod() instanceof CtInvocation){
                        while(clientArgIndex < clientEndpoint.getArgumentExpressions().size()) {
                            //create a parameter with the arguments type, in most cases this should be equal to the serverParams type
                            CtExpression clientArg = clientEndpoint.getArgumentExpressions().get(clientArgIndex);
                            CtParameter clientParameter = factory.createParameter();
                            CtTypeReference clientParamType = clientArg.getType();

                            if (serverParamIndex >= serverEndpoint.getParams().size()) {
                                //there are no more parameters needed for the endpoint, remove the current argumentExpression
                                //this usually means the client is passing something not important such as an HttpHeader
                                //  and the server does not care to accept it
                                if (!clientParamType.equals(headersRef) && !clientParamType.equals(factory.Type().nullType())) {
                                    System.err.println("MJUNITER ERROR More client arguments then parameters - not just null or HttpHeaders");
                                }
                                clientEndpoint.getArgumentExpressions().remove(clientArg);//should only be one left max
                                break;
                            }
                            //get the serverParam Type
                            CtTypeReference serverParamType = serverEndpoint.getParams().get(serverParamIndex).getType();

                            //time to match the client parameter type to the server parameter type
                            if (clientParamType==null) { 
                                //if type could not be found, it could be a lombok type
                                if (clientArg instanceof CtInvocation && ((CtInvocation)clientArg).getTarget().getType().getDeclaration().getAnnotation(lombok.Data.class) != null ) {
                                    //it is a lombok entity
                                    String typeFieldName = ((CtInvocation)clientArg).getExecutable().getSimpleName();

                                    if (typeFieldName.startsWith("get") && typeFieldName.length() > 3) {
                                        typeFieldName = typeFieldName.substring(3);
                                    }
                                    typeFieldName = typeFieldName.substring(0, 1).toLowerCase() + typeFieldName.substring(1);
                                    clientParamType = ((CtInvocation)clientArg).getTarget().getType().getDeclaration().getField(typeFieldName).getType();
                                }

                                if (clientParamType==null
                                    || !(clientParamType.getSimpleName().toLowerCase().equals(serverParamType.getSimpleName().toLowerCase())
                                    || clientParamType.getSimpleName().toLowerCase().contains(serverParamType.getSimpleName().toLowerCase()) 
                                    || serverParamType.getSimpleName().toLowerCase().contains(clientParamType.getSimpleName().toLowerCase())
                                    || serverParamType.equals(factory.Type().stringType()))
                                    ) {
                                    System.err.println("MJUNITER ERROR COULD NOT FIND clientParamType");
                                }
                                serverParamIndex++;
                            } else if ( clientParamType.getSimpleName().toLowerCase().equals(serverParamType.getSimpleName().toLowerCase())
                                || clientParamType.getSimpleName().toLowerCase().contains(serverParamType.getSimpleName().toLowerCase()) 
                                || serverParamType.getSimpleName().toLowerCase().contains(clientParamType.getSimpleName().toLowerCase())
                                || serverEndpoint.getParams().get(serverParamIndex).getSimpleName().toLowerCase().contains(clientParamType.getSimpleName().toLowerCase())
                                || clientParamType.getSimpleName().length()>=4  && serverParamType.getSimpleName().length()>=4
                                && clientParamType.getSimpleName().substring(0,4).equals(serverParamType.getSimpleName().substring(0,4)) ) { 
                                //everything matches good enough, nothing to do
                                serverParamIndex++;

                            } else if (clientParamType.equals(factory.Type().nullType())) {
                                //if the argument passed is just null, it is probably not important, this is probably a HttpHeader

                                if (serverEndpoint.getParams().get(serverParamIndex).getType().equals(headersRef)) {
                                    //check if any later clientArguments are HttpHeaders, if not, just use the current null value for the HttpHeader
                                    boolean otherHeader = false;
                                    for (int headerIndex = clientArgIndex+1; headerIndex < clientEndpoint.getArgumentExpressions().size(); headerIndex++) {
                                        if (clientEndpoint.getArgumentExpressions().get(headerIndex).getType().equals(headersRef)) {
                                            otherHeader = true; 
                                            break;
                                        }
                                    }
                                    
                                    if (otherHeader) {
                                        clientEndpoint.getArgumentExpressions().remove(clientArg);//current index now points at next arg
                                        continue;
                                    } else {
                                        clientParamType = headersRef;
                                    }
                                } else {
                                    //probably a hard coded path variable so endpoints do not directMatch
                                    if (clientEndpoint.directMatches(serverEndpoint)) {
                                        System.err.println("MJUNITER ERROR parameter is nulltype when it should not be");
                                    }
                                    serverParamIndex++;
                                    continue;
                                }
                                serverParamIndex++;
                            } else {
                                //types dont match, go to next parameter
                                serverParamIndex++;
                                continue;
                            }

                            clientParameter.setType(clientParamType);
                            clientParameter.setSimpleName(clientParameter.getType().getSimpleName().toLowerCase() + localVarCounter++);
                            clientParams.add(clientParameter);
                            clientParamTypes.add(clientParameter.getType());

                            clientArgIndex++;
                        }
                    } else if (clientEndpoint.getOriginalMethod() instanceof CtMethod) {
                        CtMethod<?> method = (CtMethod<?>)clientEndpoint.getOriginalMethod();
                        for (CtParameter param : method.getParameters() ) {
                            CtParameter newParam = factory.createParameter();
                            newParam.setType(param.getType());
                            newParam.setSimpleName(param.getSimpleName());
                            clientParams.add(newParam);
                            clientParamTypes.add(param.getType());
                        }
                    } else {
                        System.err.println("clientEndpoint originalMethod is of unknown type");
                    }



                    //try to get the method. If it fails because the method does not exist, build the method.
                    CtMethod clientMeth = clientClass.getMethod(clientMethodName, clientParamTypes.toArray(new CtTypeReference<?>[0]));
                    if (clientMeth == null) {
                        //build the method
                    
                        clientMeth = launcher.getFactory().createMethod();
                        clientClass.addMethod(clientMeth);
                        clientMeth.setSimpleName(clientMethodName);
                        CtTypeReference returnType = null;
                        if (clientEndpoint.getOriginalMethod() instanceof CtMethod<?>){
                            CtMethod originalMethod = (CtMethod<?>)clientEndpoint.getOriginalMethod();
                            returnType = removeInterfaces(originalMethod.getType());
                        } else if (clientEndpoint.getOriginalMethod() instanceof CtInvocation){
                            CtInvocation originalMethod = (CtInvocation)clientEndpoint.getOriginalMethod();
                            if (originalMethod.getParent() instanceof CtTypedElement) {
                                returnType = ((CtTypedElement)originalMethod.getParent()).getType();
                                if (returnType == null && originalMethod.getParent() instanceof CtAssignment) {
                                    returnType = ((CtAssignment)originalMethod.getParent()).getAssigned().getType();
                                }
                            }
                            //if the original method is not a CtTypedParent, the return value of the method is probably not even saved
                            //  so the return type can be set to void
                            else {
                                returnType = factory.Type().voidPrimitiveType();
                            }
                        }



                        clientMeth.setType(returnType);
                        clientMeth.addModifier(ModifierKind.PUBLIC);

                        clientMeth.setParameters(clientParams); 
                        CtFieldRead fieldRead = factory.createFieldRead();
                        fieldRead.setVariable(apiClassField.getReference());



                        //begin the body of the client method
                        CtBlock body = factory.createBlock();
                        clientMeth.setBody(body);

                        //used to ensure all local variables in the method have unique names
                        localVarCounter = 0;

                        //must deep copy the invocation args
                        //THE ARGS MAY HAVE TO BE CONVERTED TO A STRING OR OTHER TYPE -> ENSURE THAT THE OUTPUT TYPES MATCH THE PARAMETERS OF THE METHOD BEING INVOKED
                        CtPackage serverPack = serverEndpoint.getService().getPackage();

                        List<CtTypeReference> apiInvocationTypes = serverEndpoint.getApiMethod().getParameters().stream().map(param -> param.getType()).collect(Collectors.toList());
                        List<CtExpression<?>> apiInvocationArgs = new ArrayList<CtExpression<?>>();
                        int clientParamCounter = 0;

                        for (int i = 0; i < serverEndpoint.getParams().size(); i++){
                            CtTypeReference apiInvocationType = apiInvocationTypes.get(i);
                            CtVariableAccess outputAccess = null;

                            //some controllers request a HttpServletRequest or HttpServletResponse. These can be autowired.
                            if (apiInvocationType.getQualifiedName().equals("javax.servlet.http.HttpServletRequest")) {
                                CtField requestField = clientClass.getField("httpServletRequest");
                                if (requestField == null) {
                                    CtTypeReference<?> requestRef = factory.createCtTypeReference(javax.servlet.http.HttpServletRequest.class);
                                    requestField = factory.createField();
                                    requestField.setSimpleName("httpServletRequest");
                                    requestField.setType(requestRef);
                                    CtTypeReference<org.springframework.beans.factory.annotation.Autowired> autoRef = factory.Type().createReference(org.springframework.beans.factory.annotation.Autowired.class);
                                    requestField.addAnnotation(factory.createAnnotation(autoRef));
                                    clientClass.addFieldAtTop(requestField);
                                }
                                CtFieldRead requestRead = factory.createFieldRead();
                                requestRead.setVariable(requestField.getReference());
                                outputAccess = requestRead;

                            } else if (apiInvocationType.getQualifiedName().equals("javax.servlet.http.HttpServletResponse")) {
                                CtField responseField = clientClass.getField("HttpServletResponse");
                                if (responseField == null) {
                                    CtTypeReference<?> reponseRef = factory.createCtTypeReference(javax.servlet.http.HttpServletResponse.class);
                                    responseField = factory.createField();
                                    responseField.setSimpleName("HttpServletResponse");
                                    responseField.setType(reponseRef);
                                    CtTypeReference<org.springframework.beans.factory.annotation.Autowired> autoRef = factory.Type().createReference(org.springframework.beans.factory.annotation.Autowired.class);
                                    responseField.addAnnotation(factory.createAnnotation(autoRef));
                                    clientClass.addFieldAtTop(responseField);
                                }
                                CtFieldRead responseRead = factory.createFieldRead();
                                responseRead.setVariable(responseField.getReference());
                                outputAccess = responseRead;

                            }else if( clientParamCounter < clientParams.size() && (clientEndpoint.directMatches(serverEndpoint) //check rest if not directMatch
                                || apiInvocationType.equals(clientParams.get(clientParamCounter).getType()) //only look for pathVariable if types dont match and neither are strings
                                ) ) {

                                CtParameter<?> param = clientParams.get(clientParamCounter++);
                                CtVariableAccess variableRead = factory.createVariableRead(param.getReference(), false);

                                //the deep copy often requires the input to not be null, the input cannot be trusted to be not null and must be checked
                                //code generated will look like this:
                                // output0 sameType;
                                // if input != null {
                                //     output0 = deepCopyRecursive;
                                // }
                                // else {
                                //     output0 = null;
                                // }
                                //this only applies to non primitive types

                                CtLocalVariable newLocal = factory.createLocalVariable(apiInvocationType, "local" + localVarCounter++, null);
                                outputAccess = factory.createVariableRead(newLocal.getReference(), false);
                                body.addStatement(newLocal);

                                if (param.getType().isPrimitive()) {
                                    outputAccess = deepCopyRecursive(body, variableRead, apiInvocationType);
                                } else {
                                    CtIf nullIf = factory.createIf();
                                    CtBinaryOperator<Boolean> nullCond = factory.Code().createBinaryOperator(
                                        variableRead,
                                        factory.Code().createLiteral(null),
                                        BinaryOperatorKind.NE // BinaryOperatorKind.EQ represents the '==' operator
                                    );
                                    nullIf.setCondition(nullCond);
                                    CtBlock thenBlock = factory.createBlock();

                                    CtVariableAccess thenAccess = deepCopyRecursive(thenBlock, variableRead, apiInvocationType);
                                    CtAssignment thenAssignment = factory.createVariableAssignment(newLocal.getReference(), false, thenAccess);
                                    thenBlock.addStatement(thenAssignment);
                                    nullIf.setThenStatement(thenBlock);
                                    CtAssignment elseAssignment = factory.createVariableAssignment(newLocal.getReference(), false, factory.Code().createLiteral(null));
                                    nullIf.setElseStatement(elseAssignment);
                                    body.addStatement(nullIf);
                                }
                            } else {

                                //clientEndpoint.looseMatches(serverEndpoint) must be true
                                //(last resort) see if you can find a pathvariable that got hardcoded that matches the type

                                // Split the URIs into segments
                                String[] clientSegments = clientEndpoint.getUri().replaceAll("^(\\{pathVariable\\}/)+", "").split("/");
                                String[] serverSegments = serverEndpoint.getUri().replaceAll("^(\\{pathVariable\\}/)+", "").split("/");

                                //only accounts for string and int right now
                                boolean candidateFound = false;
                                for (int index = 0; index < clientSegments.length; index++) {
                                    if (!candidateFound && !clientSegments[index].equals("{pathVariable}") && serverSegments[index].equals("{pathVariable}")) {
                                        candidateFound = true;
                                        CtLocalVariable pathVar = factory.createLocalVariable();
                                        pathVar.setType(apiInvocationType);
                                        pathVar.setSimpleName("pathVar");
                                        body.addStatement(pathVar);
                                        outputAccess = factory.createVariableRead(pathVar.getReference(), false);
                                        if (apiInvocationType.equals(factory.Type().stringType())) {
                                            //leave segment as string
                                            pathVar.setDefaultExpression(factory.createCodeSnippetExpression("\"" + clientSegments[index] + "\""));
                                        } else if (apiInvocationType.isPrimitive()){
                                            //leave primitive to integer
                                            pathVar.setDefaultExpression(factory.createCodeSnippetExpression(clientSegments[index]));
                                        }
                                    }
                                }
                                if (outputAccess == null) System.err.println("MJUNITER ERROR CANT MATCH ARG");
                            }


                            apiInvocationArgs.add(outputAccess);
                        }

                        CtInvocation apiInvocation = factory.createInvocation(
                            fieldRead, 
                            serverEndpoint.getApiMethod().getReference(),
                            apiInvocationArgs);
                        CtTypeReference apiReturnType = serverEndpoint.getApiMethod().getType(); 
                        if (! apiReturnType.equals(factory.Type().voidPrimitiveType())) {                 
                            CtLocalVariable inputVariable = factory.createLocalVariable(
                                    apiReturnType, // type
                                    "input", // variable name
                                    apiInvocation);
                            body.addStatement(inputVariable);
                            CtVariableAccess inputAccess = factory.createVariableRead(inputVariable.getReference(), false);

                            //now must deep copy the returned value
                            CtVariableAccess outputAccess = deepCopyRecursive(body, inputAccess, returnType);
                            body.addStatement(factory.createReturn().setReturnedExpression(outputAccess));
                        }
                        else {
                            body.addStatement(apiInvocation);
                        }
                    }
                    //method has now been built or found with reference at clientMethReference
                    CtExecutableReference clientMethReference = clientMeth.getReference();




                    //REROUTE CONTROL FLOW
                    //this can either be rerouting from a custom method (such as the annotation @HttpExchange) or from a library method (such as the method HttpExchange())
                    //change calls to that endpoint from the client call to the new public api method
                    if (clientEndpoint.getOriginalMethod() instanceof CtMethod) {
                        String oldSig;
                        String oldType;
                        if (clientEndpoint.getOriginalMethod() instanceof CtMethod<?>){
                            CtMethod originalMethod = (CtMethod<?>)clientEndpoint.getOriginalMethod();
                            oldSig = originalMethod.getSignature();
                            oldType = originalMethod.getDeclaringType().getSimpleName();
                        } else {
                            oldSig = null;
                            oldType = null;
                            System.err.println("ERROR");
                        }

                        List<CtInvocation<?>> invocations = clientPack.getElements(new TypeFilter(CtInvocation.class));
                        invocations.removeIf(e -> !(e.getExecutable().getSignature().equals(oldSig)
                            && e.getExecutable().getDeclaringType().getSimpleName().equals(oldType)));
                        
                        // List<CtInvocation<?>> invocations = clientPack.getElements(e -> e instanceof CtInvocation 
                        //     && e.getExecutable().getSignature().equals(oldSig)
                        //     && e.getExecutable().getDeclaringType().getSimpleName().equals(oldType)
                        //     );

                        CtTypeReference<?> clientClassRef = clientClass.getReference();
                        String cliFieldName = Character.toLowerCase(clientClassRef.getSimpleName().charAt(0)) + clientClassRef.getSimpleName().substring(1);
                        CtField<?> clientClassField = factory.createField();
                        clientClassField.setSimpleName(cliFieldName);
                        clientClassField.setType(clientClassRef);
                        clientClassField.addAnnotation(factory.createAnnotation(compRef));
                        
                        for (CtInvocation<?> invocation : invocations){
                            CtClass<?> parentClass = invocation.getParent(CtClass.class);

                            boolean hadClientField = false;
                            for (CtField<?> field : parentClass.getFields()){
                                if (field.equals(clientClassField)){
                                    hadClientField = true;
                                    clientClassField = field;
                                    break;
                                }
                            }
                            if (!hadClientField) parentClass.addFieldAtTop(clientClassField);
                            

                            CtFieldRead clientFieldRead = factory.createFieldRead();
                            clientFieldRead.setVariable(clientClassField.getReference());

                            CtInvocation<?> clientCtInvocation = factory.createInvocation(
                                clientFieldRead, 
                                clientMethReference,
                                invocation.getArguments()
                            );
                            
                            
                            invocation.replace(clientCtInvocation);
                        }
                    }
                    else if (clientEndpoint.getOriginalMethod() instanceof CtInvocation) { 
                        //library method such as RestTemplate.exchange

                        CtInvocation invocation = (CtInvocation)clientEndpoint.getOriginalMethod();

                        CtTypeReference<?> clientClassRef = clientClass.getReference();
                        String cliFieldName = Character.toLowerCase(clientClassRef.getSimpleName().charAt(0)) + clientClassRef.getSimpleName().substring(1);
                        CtField<?> clientClassField = factory.createField();
                        clientClassField.setSimpleName(cliFieldName);
                        clientClassField.setType(clientClassRef);
                        clientClassField.addAnnotation(factory.createAnnotation(compRef));

                        //get or add clientClass field
                        CtClass<?> parentClass = invocation.getParent(CtClass.class);
                        boolean hadClientField = false;
                        for (CtField<?> field : parentClass.getFields()){
                            if (field.equals(clientClassField)){
                                hadClientField = true;
                                clientClassField = field;
                                break;
                            }
                        }
                        if (!hadClientField) parentClass.addFieldAtTop(clientClassField);
                        CtFieldRead clientFieldRead = factory.createFieldRead();
                        clientFieldRead.setVariable(clientClassField.getReference());

                        //this might work for HttpExchange
                        CtInvocation<?> clientCtInvocation = factory.createInvocation(
                            clientFieldRead, 
                            clientMethReference, 
                            clientEndpoint.getArgumentExpressions()
                        );

                        clientEndpoint.getOriginalMethod().replace(clientCtInvocation);
                        
                    }
                }
            }
        }

        //remove conflicting beans and entities -- that was not a problem when services where separate
        differentiateBeans();
        differentiateEntities();

        //remove no longer used clients -- spring will error if they are not configured
        removeOldClients();

        //if each service previously had a base path set by an outside configuration such as a gateway service
        //  then the controllers must be updated for that base path
        updateControllerMappings();

        //merge web configuration classes similarly to the way main class configuration code is merged
        mergeConfigs();


        //print the source code to a maven java directory
        launcher.setSourceOutputDirectory(outfile + "/src/main/java");
        launcher.prettyprint();

        System.out.println("MJUNITER running on " + path);
        System.out.println("internal server endpoints: " + internalServerEndpoints);
        System.out.println("internal client endpoints: " + internalClientEndpoints);
    }

    private void differentiateBeans(){
        Set<String> beanNames = new HashSet<String>();
        SpringBeanFilter springBeanFilter = new SpringBeanFilter();

        for (Microservice service : services){
            List<CtElement> newBeanElements = service.getPackage()
                .getElements(springBeanFilter);
    
            for (CtElement beanElement: newBeanElements){
                //get annotation
                String newBeanName;
                CtAnnotation beanAnn = springBeanFilter.getAnnotation(factory, beanElement);

                String key = "value";
                if (beanAnn.getValues().containsKey("name")) key = "name";

                if (!beanAnn.getValue(key).toString().equals("\"\"") &&
                    !beanAnn.getValue(key).toString().equals("new java.lang.String[]{  }") && 
                    !beanAnn.getValue(key).toString().equals("new String[]{  }")
                    )
                {
                    newBeanName = beanAnn.getValue(key).toString();
                } else {
                    if (beanElement instanceof CtClass){
                        newBeanName = Character.toLowerCase(((CtClass<?>)beanElement).getSimpleName().charAt(0))
                        + ((CtClass<?>)beanElement).getSimpleName().substring(1);
                    }
                    else if (beanElement instanceof CtMethod){
                        newBeanName = Character.toLowerCase(((CtMethod<?>)beanElement).getSimpleName().charAt(0))
                        + ((CtMethod<?>)beanElement).getSimpleName().substring(1);
                    } 
                    else if (beanElement instanceof CtInterface){
                        newBeanName = Character.toLowerCase(((CtInterface<?>)beanElement).getSimpleName().charAt(0))
                        + ((CtInterface<?>)beanElement).getSimpleName().substring(1);
                    }
                    else {
                        System.err.println("ERROR BEAN TYPE NOT ACCOUNTED FOR");
                        newBeanName = null;
                    }
                }


                //while the beanName is not unique, add the service name to it
                while(beanNames.contains(newBeanName)){
                    //create new bean name
                    newBeanName = newBeanName.replace("\"", "") + "From" + service.getName();
                    //update the bean annotation to contain this new bean name
                    HashMap<String, CtExpression<?>> map = new HashMap<String, CtExpression<?>>();
                    map.putAll(beanAnn.getValues());
                    CtExpression<?> newexp = factory.createCodeSnippetExpression("\"" + newBeanName + "\"");
                    map.put(key, newexp);
                    beanAnn.setValues(map);
                } 
                beanNames.add(newBeanName);
            }

        }
    }

    private static class SpringBeanFilter implements Filter<CtElement> {

        @Override
        public boolean matches(CtElement element) {
            return 
                element.hasAnnotation(org.springframework.context.annotation.Configuration.class) || 
                element.hasAnnotation(org.springframework.stereotype.Service.class) || 
                element.hasAnnotation(org.springframework.web.bind.annotation.RestController.class) ||
                element.hasAnnotation(org.springframework.stereotype.Component.class) ||
                element.hasAnnotation(org.springframework.cloud.openfeign.FeignClient.class) ||
                extendsCrudRepository(element) ||
                element.hasAnnotation(org.springframework.context.annotation.Bean.class);
        }

        public CtAnnotation<?> getAnnotation(Factory factory, CtElement element){
            if (element.hasAnnotation(org.springframework.context.annotation.Configuration.class)){
                CtTypeReference<Configuration> ref = factory.Type().createReference(org.springframework.context.annotation.Configuration.class);
                return element.getAnnotation(ref);
            }
            if (element.hasAnnotation(org.springframework.stereotype.Service.class)){
                CtTypeReference<Service> ref = factory.Type().createReference(org.springframework.stereotype.Service.class);
                return element.getAnnotation(ref);
            }
            if (element.hasAnnotation(org.springframework.context.annotation.Bean.class)){
                CtTypeReference<Bean> ref = factory.Type().createReference(org.springframework.context.annotation.Bean.class);
                return element.getAnnotation(ref);
            }
            if (element.hasAnnotation(org.springframework.web.bind.annotation.RestController.class)){
                CtTypeReference<org.springframework.web.bind.annotation.RestController> ref = factory.Type().createReference(org.springframework.web.bind.annotation.RestController.class);
                return element.getAnnotation(ref);
            }
            if (element.hasAnnotation(org.springframework.stereotype.Component.class)){
                CtTypeReference<org.springframework.stereotype.Component> ref = factory.Type().createReference(org.springframework.stereotype.Component.class);
                return element.getAnnotation(ref);
            }
            if (element.hasAnnotation(org.springframework.cloud.openfeign.FeignClient.class)){
                CtTypeReference<org.springframework.cloud.openfeign.FeignClient> ref = factory.Type().createReference(org.springframework.cloud.openfeign.FeignClient.class);
                return element.getAnnotation(ref);
            }
            if (extendsCrudRepository(element)) {
                // check if it has the crud annotation repo as well, if not then make one so the name can be fixed.
                CtTypeReference<org.springframework.stereotype.Repository> ref = factory.Type().createReference(org.springframework.stereotype.Repository.class);
                CtAnnotation<?> returnAnn = element.getAnnotation(ref);
                if (returnAnn == null) {
                    returnAnn = factory.createAnnotation(ref);
                    element.addAnnotation(returnAnn);
                }
                return returnAnn;
            }
            System.err.println("MJUNITER ERROR: Trying to retrieve bean annotation that does not exist");
            return null;
        }

        private static boolean extendsCrudRepository(CtElement element) {
            if (element instanceof CtInterface<?>) {
                CtInterface<?> inter = (CtInterface<?>)element;
                for (CtTypeReference<?> superInterface : inter.getSuperInterfaces()) {
                    if (superInterface.getQualifiedName().equals(CrudRepository.class.getName())) {
                        return true;
                    }
                }
            }
            
            return false;
        }
    }   


    private void differentiateEntities(){

        Set<String> entityNames = new HashSet<String>();

        for (Microservice service : services){
            List<CtClass<?>> newEntityClasses = service.getPackage().getElements(new TypeFilter<CtClass<?>>(CtClass.class));
            newEntityClasses.removeIf(e -> !(e.hasAnnotation(jakarta.persistence.Entity.class) || e.hasAnnotation(javax.persistence.Entity.class))); //this line is fine even though the ide doesn't like it

            for (CtClass<?> entityClass: newEntityClasses){
                String entityName = entityClass.getSimpleName();
                while(entityNames.contains(entityName)) {
                    String newEntityName = entityName + "From" + service.getName();

                    //update all references to it - spoon should automatically update references
                    List<CtTypeReference> refs = model.getElements(new TypeFilter<>(CtTypeReference.class)).stream().filter(ref -> ref.equals(entityClass.getReference())).collect(Collectors.toList());
                    refs.forEach(ref -> ref.setSimpleName(newEntityName));

                    entityClass.setSimpleName(newEntityName);
                    entityName = newEntityName;
                }


                entityNames.add(entityName);
            }
        }
    }

    //find all client classes, if no methods are used, remove all uses of them
    private void removeOldClients() {
        searchClients:
        for (CtElement clientElement : model.getElements(new ClientFilter())) {
            assert(clientElement instanceof CtInterface);
            CtInterface<?> client = (CtInterface<?>)clientElement;
            for (CtMethod<?> method : client.getElements(new TypeFilter<>(CtMethod.class))){
                for (CtInvocation<?> invocation : model.getElements(new TypeFilter<>(CtInvocation.class))) {
                    if (invocation.getExecutable().equals(method.getReference())) {
                        continue searchClients;
                    }
                }
            }

            CtTypeReference<?> clientReference = client.getReference();
            for (CtElement element: model.getElements(new TypeFilter<>(CtElement.class))){
                if (element.equals(clientReference)){
                    element.delete();
                    element.getParent().delete();
                }
            }
            client.delete();
        }
    }

    private void updateControllerMappings() {
        for (Microservice service : services){
            if (service.getBasePath() == null) continue;
            for (CtElement controllerElement : service.getPackage().getElements(new ControllerFilter())){
                assert(controllerElement instanceof CtClass);
                CtClass<?> controller = (CtClass<?>)controllerElement;
                CtTypeReference<org.springframework.web.bind.annotation.RequestMapping> rMapRef = factory.Type().createReference(org.springframework.web.bind.annotation.RequestMapping.class);
                CtAnnotation<?> rMapAnn = controller.getAnnotation(rMapRef);
                if (rMapAnn == null) { //add an annotation
                    rMapAnn = factory.createAnnotation(rMapRef);
                    rMapAnn.addValue("path", "/" + service.getBasePath());
                    controller.addAnnotation(rMapAnn);
                }
                else { //change the annotation to start with the basepath
                    HashMap<String, CtExpression> values = new HashMap<String, CtExpression>();
                    values.putAll(rMapAnn.getValues());
                    String key = null;
                    if (values.containsKey("value")) key = "value";
                    else if (values.containsKey("path")) key = "path";
                    CtExpression<?> newexp = factory.createCodeSnippetExpression("\"" + "/" + service.getBasePath() + values.get(key).toString().replace("\"", "") + "\"");
                    values.replace(key, newexp);
                    rMapAnn.setValues(values);
                }
            }
        }
        
    }

    //find the first config class, set it as the main config class, and add everything from the rest of them to it
    //  this is not to be confused with the main class which also contains in-code configuration
    //  could eventually rework this to generate an entirely new config class outside of the modules with the main class
    private void mergeConfigs() {

        CtClass<?> mainConfigClass = null;
        List<CtTypeReference<?>> deletedClassReferences = new ArrayList<CtTypeReference<?>>();
        CtTypeReference<org.springframework.security.config.annotation.web.builders.HttpSecurity> secRef = factory.createCtTypeReference(org.springframework.security.config.annotation.web.builders.HttpSecurity.class);


        for (Microservice service : services) {
            for (CtClass<?> configClass : service.getPackage().getElements(new TypeFilter<>(CtClass.class))){
                if (configClass.hasAnnotation(org.springframework.context.annotation.Configuration.class) &&
                (extendsByName("org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter", configClass) || 
                extendsByName("org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter", configClass))) {
                    
                    if (mainConfigClass == null) {
                        //set the main config class
                        mainConfigClass = configClass;

                        CtMethod<?> configMethod = mainConfigClass.getMethod("configure", secRef);
                        if (configMethod != null && service.getBasePath() != null) {
                            List<CtInvocation<?>> mainAnts = configMethod.getElements(new TypeFilter<>(CtInvocation.class));
                            mainAnts.removeIf(i -> !i.getExecutable().getSimpleName().equals("antMatchers"));
                            for (CtInvocation<?> ant : mainAnts) {
                                List<CtExpression<?>> args = new ArrayList<CtExpression<?>>();
                                for (CtExpression<?> arg : ant.getArguments()) {
                                    arg = factory.createLiteral("/" + service.getBasePath() +  arg.toString().replace("\"",""));
                                    args.add(arg);
                                }
                                ant.setArguments(args);
                            }
                        }
                    }
                    else { 
                        //merge all config data into the main config class

                        //gather annotations, fields, and methods while ensuring the additions are unique
                        for (CtAnnotation<?> configAnn : configClass.getAnnotations()){
                            if (mainConfigClass.getAnnotation(configAnn.getAnnotationType())==null){
                                mainConfigClass.addAnnotation(configAnn.clone());
                            } 
                        }

                        for (CtField<?> configField : configClass.getFields()) {
                            if (mainConfigClass.getField(configField.getSimpleName())==null) {
                                mainConfigClass.addField(configField.clone());
                            }
                        }
        
                        for (CtMethod<?> configMethod : configClass.getMethods()){
                            if (mainConfigClass.getMethodsByName(configMethod.getSimpleName()).isEmpty()){
                                mainConfigClass.addMethod(configMethod.clone());
                            }
                        }

                        //now merge the configure method if it is a WebSecurityConfigurerAdapterr
                        CtMethod<?> mainConfigMethod = mainConfigClass.getMethod("configure", secRef);
                        CtMethod<?> configMethod = configClass.getMethod("configure", secRef);
                        if (mainConfigMethod == configMethod) {
                            //just added dont do anything
                        }
                        else if (mainConfigMethod != null && configMethod != null) {
                            //merge
                            //first find the last instance of .antMatches() in the main config method
                            List<CtInvocation<?>> mainAnts = mainConfigMethod.getElements(new TypeFilter<>(CtInvocation.class));
                            mainAnts.removeIf(i -> !i.getExecutable().getSimpleName().equals("antMatchers"));
                            CtInvocation<?> lastMainAntAfter = mainAnts.get(0).getParent(CtInvocation.class);
                            CtInvocation<?> anyRequest = lastMainAntAfter.getParent(CtInvocation.class); //anyRequest is invoked after all antMatchers() invocations

                            //not get all of the new antInvocations to add to the mainConfig
                            List<CtInvocation<?>> ants = configMethod.getElements(new TypeFilter<>(CtInvocation.class));
                            ants.removeIf(i -> !i.getExecutable().getSimpleName().equals("antMatchers"));
                            for (CtInvocation<?> ant : ants) {

                                if (service.getBasePath() != null) {
                                    List<CtExpression<?>> args = new ArrayList<CtExpression<?>>();
                                    for (CtExpression<?> arg : ant.getArguments()) {
                                        arg = factory.createLiteral("/" + service.getBasePath() +  arg.toString().replace("\"",""));
                                        args.add(arg);
                                    }
                                    ant.setArguments(args);
                                }

                                //add the antMatchers invocation and the method after
                                CtInvocation<?> methodAfterClone = ant.getParent(CtInvocation.class).clone();
                                CtInvocation<?> antClone = ant.clone();

                                methodAfterClone.setTarget(antClone);
                                antClone.setTarget(lastMainAntAfter);
                                lastMainAntAfter = methodAfterClone;
                            }
                            anyRequest.setTarget(lastMainAntAfter);
                        } 
                        else if (mainConfigMethod != null && configMethod == null){
                            List<CtInvocation<?>> mainAnts = mainConfigMethod.getElements(new TypeFilter<>(CtInvocation.class));
                            mainAnts.removeIf(i -> !i.getExecutable().getSimpleName().equals("antMatchers"));
                            CtInvocation<?> lastMainAntAfter = mainAnts.get(0).getParent(CtInvocation.class);
                            CtInvocation<?> anyRequest = lastMainAntAfter.getParent(CtInvocation.class); //anyRequest is invoked after all antMatchers() invocations

                            //need to add a blank antMatcher to accept everything to this service
                            CtExecutableReference<?> antMatchersRef = factory.createExecutableReference().setSimpleName("antMatchers");
                            String path = "/**";
                            if (service.getBasePath() != null) path = "/" + service.getBasePath() + "/**";
                            CtInvocation<?> antMatchersInvocation = factory.Code().createInvocation(null, antMatchersRef, factory.Code().createLiteral(path));
                            CtExecutableReference<?> permitAllRef = factory.createExecutableReference().setSimpleName("permitAll");
                            CtInvocation<?> permitAllInvocation = factory.Code().createInvocation(antMatchersInvocation, permitAllRef);

                            antMatchersInvocation.setTarget(lastMainAntAfter);
                            anyRequest.setTarget(permitAllInvocation);
                        }

                        //remove all other config classes
                        deletedClassReferences.add(configClass.getReference());
                        configClass.delete();
                    }
                }
            }
        }

        
        
        if (mainConfigClass!=null) {
            //some old references will usually remain from the new methods even though they cannot be seen. 
            //They must be deleted since they can no longer be imported.
            List<CtTypeReference<?>> typeReferences = mainConfigClass.getElements(new TypeFilter<>(CtTypeReference.class));
            for (CtTypeReference<?> typeReference : typeReferences) {
                for (CtTypeReference<?> deletedClassReference : deletedClassReferences) {
                    if (typeReference.equals(deletedClassReference)) {
                        typeReference.delete();
                    }
                }
            }
        }
    }

    //only for before spring 5.0
    private static boolean extendsByName(String superClassName, CtElement element) {
        if (element instanceof CtClass<?>) {
            CtClass<?> clazz = (CtClass<?>)element;
            if (clazz.getSuperclass() != null && clazz.getSuperclass().getQualifiedName().equals(superClassName)) {                                                                                  
                return true;
            }
        }
        return false;
    }



    // Custom filter to search for controller elements
    private static class ControllerFilter implements Filter<CtElement> {
        @Override
        public boolean matches(CtElement element) {
            return element.hasAnnotation(org.springframework.web.bind.annotation.RestController.class) || 
                element.hasAnnotation(org.springframework.stereotype.Controller.class);
        }
    }

    // Custom filter to search for client elements 
    private static class ClientFilter implements Filter<CtElement> {
        @Override
        public boolean matches(CtElement element) {
            return 
                //ONLY FOR AFTER SPRING 5.0 element.hasAnnotation(org.springframework.web.service.annotation.HttpExchange.class) ||
                // dont need this either??? element.hasAnnotation(org.springframework.cloud.openfeign.FeignClient.class);
                false;
        }
    }

    

    private boolean isWrapper(Class<?> type){
        return type == Double.class || type == Float.class || type == Long.class ||
            type == Integer.class || type == Short.class || type == Character.class ||
            type == Byte.class || type == Boolean.class;
    }


    @SuppressWarnings({ "unchecked", "rawtypes" })
    private CtVariableAccess deepCopyRecursive  (CtBlock body, CtVariableAccess inputAccess, CtTypeReference outputType){

        //any void output types should not return anything -> this should not be possible through a recursive call
        if (outputType.equals(factory.Type().voidPrimitiveType())) return null;

        //sometimes a controller returns a type and spring automatically wraps it in an HttpEntity object
        if ((outputType.getQualifiedName().equals("org.springframework.http.ResponseEntity") || //weird inconsistency with library
            outputType.getQualifiedName().equals("org.springframework.http.HttpEntity")) &&
            outputType.getActualTypeArguments().size()==1 &&
            (outputType.getActualTypeArguments().get(0).equals(inputAccess.getType()) ||
            outputType.getActualTypeArguments().get(0).box().equals(inputAccess.getType().box())) ) {

            //create a new HttpEntity and put the deepCopied input into it
            CtTypeReference<ResponseEntity> respEntityRef = factory.Type().createReference(org.springframework.http.ResponseEntity.class);
            CtConstructorCall httpCon = factory.createConstructorCall();
            httpCon.setType(respEntityRef);
            httpCon.addArgument(deepCopyRecursive(body, inputAccess, outputType.getActualTypeArguments().get(0)));
            
            CtTypeReference<HttpStatus> httpStatusRef = factory.Type().createReference(org.springframework.http.HttpStatus.class);                        
            CtFieldReference<HttpStatus> createdFieldRef = factory.Core().createFieldReference();
            createdFieldRef.setDeclaringType(httpStatusRef);
            createdFieldRef.setSimpleName("CREATED");
            CtFieldRead<HttpStatus> httpStatusCreatedRead = factory.Core().createFieldRead();
            httpStatusCreatedRead.setVariable(createdFieldRef);
            httpStatusCreatedRead.setTarget(factory.Code().createTypeAccess(httpStatusRef));
            httpCon.addArgument(httpStatusCreatedRead);

            CtLocalVariable outputVar = factory.createLocalVariable(
                respEntityRef, // type
                "output" + localVarCounter++, // variable name
                httpCon);
            body.addStatement(outputVar);
            CtVariableAccess outputAccess = factory.createVariableRead(outputVar.getReference(), false);
            return outputAccess;
        }
        
        Exception exception = null;
        Class actualClass = null;
        try {
            actualClass = inputAccess.getType().getActualClass();
        } catch (Exception e) {
            exception = e;
        }

        if (exception == null) {
            //common PRIMITIVE, LIBRARY, or PACKAGE TYPE
            if (actualClass.isPrimitive() || actualClass.equals(String.class) || isWrapper(actualClass) || actualClass.equals(UUID.class)){
                //PRIMITIVE TYPE, STRING TYPE, or WRAPPER TYPE 
                //should be fine but potential for error with wrappers

                //sometimes a primitive is converted to a string by a Spring library or the serialization/deserialization process
                if (!actualClass.equals(String.class) && outputType.equals(factory.Type().stringType())) {
                    //return String.valueOf
                    CtExecutableReference valueOf = factory.Executable().createReference(
                        factory.Type().createReference(String.class),
                        true,
                        factory.Type().STRING,
                        "valueOf");
                    
                    CtInvocation valueOfInv = factory.Code().createInvocation(
                        factory.Code().createTypeAccess(factory.Type().createReference(String.class)),
                        valueOf,
                        inputAccess);

                    CtLocalVariable stringConversion = factory.createLocalVariable(
                        factory.Type().STRING,
                        "local" + localVarCounter++,
                        valueOfInv);
                    body.addStatement(stringConversion);
                    return factory.createVariableRead(stringConversion.getReference(), false);
                }

                return inputAccess;
            }
            else if (actualClass.isArray()){
                //ARRAY TYPE
                System.err.println("MJUniter does not yet support Arrays in inter module communication");
            }
            // else if (actualClass is wrapper Integer Long etc) {
                // System.err.println("MJUniter does not yet support wrapper classes in inter module communication");
                // return null;
            // }
            else if (java.util.Collection.class.isAssignableFrom(actualClass)) {
                // COLLECTION TYPE

                //fix the outputType so it is not a interface - set standard for it
                if (actualClass.isInterface()) {
                    if (actualClass == List.class){
                        CtTypeReference newType = factory.createCtTypeReference(ArrayList.class);
                        newType.setActualTypeArguments(outputType.getActualTypeArguments());
                        outputType = newType;
                    }
                    else {
                        System.err.println("Collection of type " + outputType.toString() + " not supported");
                    }
                }
        
                CtLocalVariable outputVar = factory.createLocalVariable( 
                        outputType,
                        "output" + localVarCounter++,
                        factory.createConstructorCall(outputType));
                body.addStatement(outputVar);
                CtVariableAccess outputAccess = factory.createVariableRead(outputVar.getReference(), false);

                CtForEach forEach = factory.Core().createForEach();
                CtTypeReference loopVarType = inputAccess.getType().getActualTypeArguments().get(0);
                CtLocalVariable loopVar = factory.createLocalVariable(loopVarType, "listType" + localVarCounter++, null);
                forEach.setVariable(loopVar);
                CtVariableAccess loopVarAcc = factory.createVariableRead(loopVar.getReference(), false);
                forEach.setExpression(inputAccess);
                CtBlock innerBody = factory.createBlock();
                forEach.setBody(innerBody);
                
                //recursive call
                CtTypeReference innerOutputType = outputType.getActualTypeArguments().get(0);
                CtVariableAccess innerAccess = deepCopyRecursive(innerBody, loopVarAcc, innerOutputType);

                CtInvocation addInvocation = factory.createInvocation(
                    outputAccess,
                    factory.Executable().createReference(outputAccess.getType().getDeclaringType(), outputAccess.getType(), "add"),
                    innerAccess
                );
                innerBody.addStatement(addInvocation);
                
                body.addStatement(forEach);

                return outputAccess;
            } else if (inputAccess.getType().getQualifiedName().equals("org.springframework.http.HttpEntity") ||
                inputAccess.getType().getQualifiedName().equals("org.springframework.http.ResponseEntity")) {
                //deep copying a HttpEntity object for the outdated Spring RestTemplate library.
                //  First recursively copy the body, deep copy all of the headers in a for loop, and then simply copy the status. THen create a new HttpEntity object with those parameters.
                
                CtTypeReference<ResponseEntity> respEntityRef = factory.Type().createReference(org.springframework.http.ResponseEntity.class);
                
                //get and recursively deep copy the body
                // TODO: currently uses serialization due to difficulties getting exact types -> need better server endpoint analysis to get exact type
                CtExecutableReference getBody = respEntityRef.getAllExecutables().stream()
                    .filter(exRef -> exRef.getSimpleName().equals("getBody")).findFirst().orElse(null);
                CtInvocation<Object> getBodyInvocation = factory.createInvocation();
                getBodyInvocation.setTarget(inputAccess);
                getBodyInvocation.setExecutable(getBody);
                CtLocalVariable bodyVar = factory.createLocalVariable(
                    factory.Type().objectType(), // type
                    "local" + localVarCounter++, // variable name
                    getBodyInvocation);
                body.addStatement(bodyVar);
                CtVariableAccess bodyVarAccess = factory.createVariableRead(bodyVar.getReference(), false);
                CtTypeReference responseEntityBodyType = outputType.getActualTypeArguments().get(0);
                CtVariableAccess bodyCopyAccess = deepCopyRecursive(body, bodyVarAccess, responseEntityBodyType);

                //get and deep copy the headers
                CtTypeReference<HttpHeaders> headersRef = factory.Type().createReference(org.springframework.http.HttpHeaders.class);
                CtInvocation getHeadersInvocation = factory.createInvocation();
                getHeadersInvocation.setTarget(inputAccess);
                CtExecutableReference getHeaders = respEntityRef.getAllExecutables().stream()
                    .filter(exRef -> exRef.getSimpleName().equals("getHeaders")).findFirst().orElse(null);
                getHeadersInvocation.setExecutable(getHeaders);
                CtLocalVariable oldHeadersVar = factory.createLocalVariable(
                    headersRef, // type
                    "local" + localVarCounter++, // variable name
                    getHeadersInvocation);
                body.addStatement(oldHeadersVar);
                CtVariableAccess oldHeadersAccess = factory.createVariableRead(oldHeadersVar.getReference(), false);
                CtVariableAccess headersAccess = deepCopyRecursive(body, oldHeadersAccess, headersRef);

                //get the status if the output type is ResponseEntity (and not HttpEntity)
                CtExpression<?> getStatus = null;
                if (outputType.getQualifiedName().equals("org.springframework.http.ResponseEntity")){
                    if (inputAccess.getType().getQualifiedName().equals("org.springframework.http.ResponseEntity")) {
                        CtExecutableReference getStatusEx = respEntityRef.getAllExecutables().stream()
                        .filter(exRef -> exRef.getSimpleName().equals("getStatusCode")).findFirst().orElse(null);
                        CtInvocation getStatusInvocation = factory.createInvocation();
                        getStatusInvocation.setTarget(inputAccess);
                        getStatusInvocation.setExecutable(getStatusEx);
                        getStatus = getStatusInvocation;
                    } else {
                        //if just an httpEntity is sent, then no status code is given, and a responseEntity should have a response
                        // we will assume it is 202 OK since it not actually using HTTP anymore
                        CtTypeReference<HttpStatus> httpStatusRef = factory.Type().createReference(org.springframework.http.HttpStatus.class);
                                                
                        CtFieldReference<HttpStatus> createdFieldRef = factory.Core().createFieldReference();
                        createdFieldRef.setDeclaringType(httpStatusRef);
                        createdFieldRef.setSimpleName("CREATED");

                        CtFieldRead<HttpStatus> httpStatusCreatedRead = factory.Core().createFieldRead();
                        httpStatusCreatedRead.setVariable(createdFieldRef);
                        httpStatusCreatedRead.setTarget(factory.Code().createTypeAccess(httpStatusRef));

                        getStatus = httpStatusCreatedRead;

                    }
                    
                }
                
                CtConstructorCall respCon = factory.createConstructorCall();
                respCon.setType(respEntityRef);
                respCon.addArgument(bodyCopyAccess);
                respCon.addArgument(headersAccess);
                respCon.addArgument(getStatus);
                CtLocalVariable outputVar = factory.createLocalVariable(
                    respEntityRef.addActualTypeArgument(bodyCopyAccess.getType()), // type
                    "output" + localVarCounter++, // variable name
                    respCon);
                body.addStatement(outputVar);
                CtVariableAccess outputAccess = factory.createVariableRead(outputVar.getReference(), false);
                return outputAccess;

            } else if (inputAccess.getType().getQualifiedName().equals("org.springframework.http.HttpHeaders")) {

                CtTypeReference<HttpHeaders> headersRef = factory.Type().createReference(org.springframework.http.HttpHeaders.class);
                CtTypeReference<ResponseEntity> respEntityRef = factory.Type().createReference(org.springframework.http.ResponseEntity.class);

                CtLocalVariable headersVar = factory.createLocalVariable(
                    headersRef, // type
                    "local" + localVarCounter++, // variable name
                    factory.createConstructorCall(headersRef));
                body.addStatement(headersVar);
                CtVariableAccess headersAccess = factory.createVariableRead(headersVar.getReference(), false);
                //copy into the new HttpHeaders map object - most HttpHeaders are just String literals so this should be fine
                CtExecutableReference getHeaders = respEntityRef.getAllExecutables().stream()
                    .filter(exRef -> exRef.getSimpleName().equals("getHeaders")).findFirst().orElse(null);
                CtExecutableReference putAll = headersRef.getAllExecutables().stream()
                    .filter(exRef -> exRef.getSimpleName().equals("putAll")).findFirst().orElse(null);
                CtInvocation putAllInvocation = factory.createInvocation();
                putAllInvocation.setTarget(headersAccess);
                putAllInvocation.setExecutable(putAll);
                putAllInvocation.addArgument(inputAccess);
                body.addStatement(putAllInvocation);    
                return headersAccess;

            } else {
                //ERROR PARSING TYPE
                // System.err.println("Actual class from " + inputAccess.getType().getQualifiedName() + " was loaded but MJUniter does not yet support it");
            }
        } else if (inputAccess.getType().getSimpleName().equals(outputType.getSimpleName())){

            //probable CUSTOM TYPE from server service
            //  if output is not an isomorphic custom type of the same name, must use serialization

            if (inputAccess.getType().isEnum()) {//enum does not need to be deep copied
                return inputAccess;
            }

            //loop through all classes in the server package to see if the class object was custom made (not from library)
            for (CtClass serverClass : model.getRootPackage().getElements(new TypeFilter<>(CtClass.class))){
                if (serverClass.getQualifiedName().equals(inputAccess.getType().getQualifiedName())) {

                    //find the class for the object from input
                    CtTypeReference inputModelType = inputAccess.getType();
                    CtClass inputClass = null;
                    for (CtClass<?> c : model.getRootPackage().getElements(new TypeFilter<>(CtClass.class))){
                        if (c.getQualifiedName().equals(inputModelType.getQualifiedName())) inputClass = c;
                    }

                    CtClass outputClass = null;
                    for (CtClass<?> c : model.getRootPackage().getElements(new TypeFilter<>(CtClass.class))){
                        if (c.getQualifiedName().equals(outputType.getQualifiedName())) outputClass = c;
                    }

                    //if the fields don't match, fall back to serialization, just check number for now
                    if (inputClass.getFields().size() != outputClass.getFields().size()) break;

                    //call the default constructor for the client side object
                    CtConstructorCall innerCon = factory.createConstructorCall(outputType);
                    CtLocalVariable outputVar = factory.createLocalVariable(
                            outputType, // type
                            "output" + localVarCounter++, // variable name
                            innerCon);
                    body.addStatement(outputVar);
                    CtVariableAccess outputAccess = factory.createVariableRead(outputVar.getReference(), false);

                    //now must set all of the fields via getters and setter
                    for (CtFieldReference<?> field : inputClass.getAllFields()){
                        String fieldNameCap = Character.toUpperCase(field.getSimpleName().charAt(0)) + field.getSimpleName().substring(1);
                        String fieldNameLow = field.getSimpleName();
                        CtFieldReference outputField = outputClass.getDeclaredField(fieldNameCap);
                        if (outputField == null) {
                            outputField = outputClass.getDeclaredField(fieldNameLow);
                        }
                        if (outputField == null) {
                            System.err.println("MJUNITER ERROR LOOKING FOR " + fieldNameCap);
                        }

                        String getterName;
                        String setterName;
                        if (field.getType().equals(factory.Type().BOOLEAN) || field.getType().equals(factory.Type().BOOLEAN_PRIMITIVE)){
                            getterName = "is" + fieldNameCap.substring(2); //convention is they start with Is
                            setterName = "set" + fieldNameCap.substring(2);
                        } else {
                            getterName = "get" + fieldNameCap;
                            setterName = "set" + fieldNameCap;
                        }
                        
                        //find the appropriate getter from the input model
                        CtExecutableReference getter = null;
                        for (CtExecutableReference exRef : inputModelType.getAllExecutables()){
                            if (exRef.getSimpleName().equals(getterName)){
                                getter = exRef;
                                break;
                            }
                        }
                        //sometimes lombok is used to generate getters and setters with the @Data annotation
                        if (getter==null && inputClass.hasAnnotation(lombok.Data.class)) {
                            getter = factory.createExecutableReference().setSimpleName(getterName);
                            getter.setType(field.getType());
                        }

                        //find the appropriate setter from the client model
                        CtExecutableReference setter = null;
                        for (CtExecutableReference exRef : outputClass.getAllExecutables()){
                            if (exRef.getSimpleName().equals(setterName)){
                                setter = exRef;
                                break;
                            }
                        }
                        if (setter==null && inputClass.hasAnnotation(lombok.Data.class)) {
                            setter = factory.createExecutableReference().setSimpleName(setterName);
                            setter.setType(outputField.getType());
                        }
                        if (setter.getType().equals(factory.Type().voidPrimitiveType())) setter.setType(getter.getType());

                        //use the getter to get a local variable of that field
                        CtInvocation<?> getterInvocation = factory.createInvocation();
                        getterInvocation.setTarget(inputAccess);
                        getterInvocation.setExecutable(getter);
                        CtLocalVariable fieldVar = factory.createLocalVariable(
                            getter.getType(), // type!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                            "field" + localVarCounter++, // variable name
                            getterInvocation);
                        body.addStatement(fieldVar);
                        CtVariableAccess fieldAccess = factory.createVariableRead(fieldVar.getReference(), false);

                        //ensure the field is copied properly
                        CtVariableAccess copiedFieldAccess = deepCopyRecursive(body, fieldAccess, setter.getType());

                        //use setter on the field
                        CtInvocation<?> setterInvocation = factory.createInvocation();
                        setterInvocation.setTarget(outputAccess);
                        setterInvocation.setExecutable(setter);
                        setterInvocation.addArgument(copiedFieldAccess);
                        body.addStatement(setterInvocation);
                    }
                    
                    return outputAccess;
                }
            }
            //ERROR PARSING TYPE
            System.err.println("Class from type " + inputAccess.getType().getQualifiedName() + " could not be manually copied, falling back to serialization");
        }


        /* ATTEMPTING SERIALIZATION */
        //could not find effective strategy to copy object, using serialization and deserialization
        //  this is the last resort due to the large performance cost
        // System.err.println("Falling back to serialization - NOT FULLY TESTED");

        //EXAMPLE with return type (B) -> returns local3 access
        // B local3 = null;
        // try {
        //     ObjectMapper mapper = new ObjectMapper();
        //     byte[] bytes = mapper.writeValueAsBytes(input);
        //     local3 = mapper.readValue(bytes, B.class);
        // } catch (Exception e) {
        //     System.err.println(e.toString());
        // }

        //declare and initialize the value to be returned
        CtLocalVariable outputVar = factory.createLocalVariable( 
            outputType,
            "local" + localVarCounter++,
            factory.Code().createLiteral(null));
        body.addStatement(outputVar);
        CtVariableAccess outputAccess = factory.createVariableRead(outputVar.getReference(), false);

        //place all serialization/deserialization logic in a try body
        CtTryWithResource tryWith = launcher.getFactory().createTryWithResource();
        CtBlock<?> tryBlockBody = factory.createBlock();

        CtTypeReference omType = factory.Type().createReference(ObjectMapper.class);
        CtLocalVariable<ObjectMapper> mapVar = launcher.getFactory().Code().createLocalVariable(
            omType,
            "mapper",
            factory.createConstructorCall(omType)
        );
        CtVariableAccess mapVarAccess = factory.createVariableRead(mapVar.getReference(), false);
        tryBlockBody.addStatement(mapVar);

        tryBlockBody.addStatement(factory.createCodeSnippetStatement("mapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)"));
        tryBlockBody.addStatement(factory.createCodeSnippetStatement("mapper.registerModule(new com.fasterxml.jackson.datatype.jdk8.Jdk8Module())"));

        CtInvocation<byte[]> writeBytesInvocation = factory.createInvocation();
        CtExecutableReference writeBytesEx = omType.getAllExecutables().stream()
                    .filter(exRef -> exRef.getSimpleName().equals("writeValueAsBytes")).findFirst().orElse(null);
        writeBytesInvocation.setExecutable(writeBytesEx);
        writeBytesInvocation.setTarget(mapVarAccess);
        writeBytesInvocation.addArgument(inputAccess);
        CtLocalVariable<?> bytesVar = factory.Code().createLocalVariable(
            writeBytesEx.getType(),
            "bytes",
            writeBytesInvocation
        );
        CtVariableAccess bytesAccess = factory.createVariableRead(bytesVar.getReference(), false);
        tryBlockBody.addStatement(bytesVar);

        CtInvocation readValueInvocation = factory.createInvocation();
        readValueInvocation.setExecutable(factory.Executable().createReference(omType.getDeclaringType(), omType, "readValue"));
        readValueInvocation.setTarget(mapVarAccess);
        readValueInvocation.addArgument(bytesAccess);

        CtTypeReference<?> typeReferenceRef = factory.Type().createReference(com.fasterxml.jackson.core.type.TypeReference.class);
        typeReferenceRef.addActualTypeArgument(outputType);
        CtNewClass<?> newTypeReference = factory.Core().createNewClass();
        newTypeReference.setType(typeReferenceRef);
        newTypeReference.setAnonymousClass(factory.createClass());
        readValueInvocation.addArgument(newTypeReference);

        CtAssignment<?, ?> outAssignment = factory.Code().createVariableAssignment(
            outputVar.getReference(),
            false,
            readValueInvocation
        );
        tryBlockBody.addStatement(outAssignment);

        tryWith.setBody(tryBlockBody);
        
        //catch any exceptions
        CtCatch catchBlock = factory.createCatch();
        catchBlock.setParameter(factory.createCatchVariable(launcher.getFactory().Type().createReference("java.lang.Exception"), "e"));
        catchBlock.setBody(factory.createBlock().addStatement(launcher.getFactory().createCodeSnippetStatement("System.err.println(e.toString())")));
        tryWith.addCatcher(catchBlock);

        body.addStatement(tryWith);

        return outputAccess;
    }


    //checks if each server endpoint is used by another service's client endpoint
    //  if they match, set both to internal=true
    //  this can be sped up using a hashmap of server endpoints with uris but this is unnecessary
    private void checkInternalEndpoints(){
        List<ServerEndpoint> allServerEndpoints = new ArrayList<ServerEndpoint>();
        List<ClientEndpoint> allClientEndpoints = new ArrayList<ClientEndpoint>();
        for (Microservice service: services){
            allServerEndpoints.addAll(service.getServerEndpoints());
            allClientEndpoints.addAll(service.getClientEndpoints());
        }

        
        for (ClientEndpoint clientEndpoint: allClientEndpoints){
            //first look for a direct match in the uri
            for (ServerEndpoint serverEndpoint: allServerEndpoints){
                if (clientEndpoint.directMatches(serverEndpoint)){
                    serverEndpoint.setInternal(true);
                    clientEndpoint.setInternal(true);
                    clientEndpoint.setServerEndpoint(serverEndpoint);
                    serverEndpoint.getClientEndpoints().add(clientEndpoint);
                    break;
                }
            }
            //then look for a loose match (which matches clientEndpoint with hard coded path variables)
            //this is just a backup
            if (!clientEndpoint.isInternal()) {
                for (ServerEndpoint serverEndpoint: allServerEndpoints){
                    if (clientEndpoint.looseMatches(serverEndpoint)){
                        serverEndpoint.setInternal(true);
                        clientEndpoint.setInternal(true);
                        clientEndpoint.setServerEndpoint(serverEndpoint);
                        serverEndpoint.getClientEndpoints().add(clientEndpoint);
                        break;
                    }
                }
            }
        }
    }


    //use an annotation filter to find the class with @SpringBootApplication
    private void removeMainClass(CtPackage servPack){
        AnnotationFilter<?> filter = new AnnotationFilter<>(CtClass.class, org.springframework.boot.autoconfigure.SpringBootApplication.class);
        servPack.filterChildren(filter).forEach((CtClass<?> ctClass) -> ctClass.delete());
    }

    //This just builds the api class in the service package that the services will direct internal communciations through
    private CtClass<?> buildApiClass(Microservice service){
        String className = Character.toUpperCase(service.getPackage().getSimpleName().charAt(0))
            + service.getPackage().getSimpleName().substring(1) + "Api";
        CtClass<?> apiClass = factory.createClass(service.getPackage(),  className);
        apiClass.addModifier(ModifierKind.PUBLIC);
        CtTypeReference<org.springframework.stereotype.Component> compRef = factory.Type().createReference(org.springframework.stereotype.Component.class);
        apiClass.addAnnotation(factory.createAnnotation(compRef));
        return apiClass;
    }

    private CtClass<?> buildClientClass(Microservice service){
        String className = Character.toUpperCase(service.getPackage().getSimpleName().charAt(0))
            + service.getPackage().getSimpleName().substring(1) + "Client";
        CtClass<?> clientClass = factory.createClass(service.getPackage(),  className);
        clientClass.addModifier(ModifierKind.PUBLIC);
        CtTypeReference<org.springframework.stereotype.Component> compRef = factory.Type().createReference(org.springframework.stereotype.Component.class);
        clientClass.addAnnotation(factory.createAnnotation(compRef));
        return clientClass;
    }


    //build main class and merge all of the annotations from each service's main classes
    //  not guaranteed to work for any complex configuration but should get close
    private void buildMainClass(CtPackage modPack){
        CtClass<?> mainClass = factory.createClass(modPack, "Application");

        //every spring boot application needs this annotation
        CtTypeReference<SpringBootApplication> sbaRef = factory.Type().createReference(org.springframework.boot.autoconfigure.SpringBootApplication.class);
        CtAnnotation<?> sbaAnn = factory.createAnnotation(sbaRef);
        mainClass.addAnnotation(sbaAnn);
        mainClass.addModifier(ModifierKind.PUBLIC);

        //create the main method the starts the spring boot applciation
        CtMethod<?> mainMeth = factory.createMethod();
        mainClass.addMethod(mainMeth);
        mainMeth.setSimpleName("main");
        mainMeth.setType(factory.Type().voidPrimitiveType());
        mainMeth.addModifier(ModifierKind.PUBLIC);
        mainMeth.addModifier(ModifierKind.STATIC);
        CtParameter<String[]> param = factory.createParameter().setType(factory.Type().createArrayReference(factory.Type().STRING));
        param.setSimpleName("args");
        mainMeth.addParameter(param);
        CtBlock<Void> block = factory.createBlock();
        // Set the target of the invocation (the method to be called)
        CtTypeReference<?> springApplicationTypeRef = factory.createCtTypeReference(org.springframework.boot.SpringApplication.class);
        CtExpression<?> classAccess = factory.createTypeAccess(springApplicationTypeRef);
        //springApplicationTypeRef.getT
        CtExecutableReference<?> runMethodRef = springApplicationTypeRef.getTypeDeclaration().getMethodsByName("run").get(0).getReference();
        // Set the arguments of the invocation
        List<CtExpression<?>> args = new ArrayList<CtExpression<?>>();
        CtExpression<?> classRef = factory.createClassAccess(mainClass.getReference());
        args.add(classRef);
        CtVariableRead variableRead = launcher.getFactory().createVariableRead();
        CtExpression<?> arg = variableRead.setVariable(param.getReference());
        args.add(arg);
        CtInvocation<?> newInvocation = factory.createInvocation(
            classAccess, 
            runMethodRef,
            args
        );
        block.addStatement(newInvocation);
        mainMeth.setBody(block);

        //gather all of the annotations and methods from the other main classes
        for (Microservice service : services){
            CtPackage servPack = service.getPackage();
            AnnotationFilter<?> filter = new AnnotationFilter<>(CtClass.class, org.springframework.boot.autoconfigure.SpringBootApplication.class);
            for (CtElement serviceMainElement : servPack.getElements(filter)){
                CtClass<?> serviceMainClass = (CtClass<?>)serviceMainElement;

                //gather annotations - can usually only have one of each annotation
                for (CtAnnotation<?> serviceAnn : serviceMainClass.getAnnotations()){
                    if (mainClass.getAnnotation(serviceAnn.getAnnotationType())==null){
                        mainClass.addAnnotation(serviceAnn.clone());
                    } 
                }

                //gather methods other than main, must ensure unique method names
                for (CtMethod<?> method : serviceMainClass.getMethods()){
                    if (method.getSimpleName().equals("main")) continue;
                    method.setSimpleName(method.getSimpleName() + "From" + Character.toUpperCase(service.getName().charAt(0)) + service.getName().substring(1));
                    mainClass.addMethod(method);
                }
            }
        }

        //remove these deprecated annotations - spring can now autoconfigure these?????
        CtTypeReference<EntityScan> entityScanRef = factory.createCtTypeReference(org.springframework.boot.autoconfigure.domain.EntityScan.class);
        CtTypeReference<EnableJpaRepositories> enableJRRef = factory.createCtTypeReference(org.springframework.data.jpa.repository.config.EnableJpaRepositories.class);
        if (mainClass.getAnnotation(entityScanRef) != null) mainClass.getAnnotation(entityScanRef).delete();
        if (mainClass.getAnnotation(enableJRRef) != null) mainClass.getAnnotation(enableJRRef).delete();

        //if mainClass now has a io.swagger.v3.oas.annotations.OpenAPIDefinition annotation
        //  then it must be reconfigured for the united monolith
        CtAnnotation<?> openApiAnn = mainClass.getAnnotation(factory.createCtTypeReference(io.swagger.v3.oas.annotations.OpenAPIDefinition.class));
        if (openApiAnn != null) {
            mainClass.removeAnnotation(openApiAnn);
            CtTypeReference<io.swagger.v3.oas.annotations.OpenAPIDefinition> openRef = factory.Type().createReference(io.swagger.v3.oas.annotations.OpenAPIDefinition.class);
            CtAnnotation<?> newOpenAnn = factory.createAnnotation(openRef);
            mainClass.addAnnotation(newOpenAnn);

            CtTypeReference<io.swagger.v3.oas.annotations.info.Info> infoRef = factory.Type().createReference(io.swagger.v3.oas.annotations.info.Info.class);
            CtAnnotation<?> infoAnn = factory.createAnnotation(infoRef);
            newOpenAnn.addValue("info", infoAnn);
            infoAnn.addValue("title", "United-Monolith API");
            infoAnn.addValue("version", "1.0");
            infoAnn.addValue("description", "United-Monolith API v1.0 generated by MJUniter");
        }

        //for the outdated RestTemplate library, there is a RestTemplate bean in this class, there must only be one
        boolean hasRestTemplate = false;
        for (CtMethod method : mainClass.getElements(new TypeFilter<>(CtMethod.class))) {
            if (method.hasAnnotation(Bean.class) && method.getType().equals(factory.Type().createReference(org.springframework.web.client.RestTemplate.class))) {
                if (!hasRestTemplate) {
                    hasRestTemplate = true;
                } else {
                    method.delete();
                }
            }
        }

    }


    //builds the service in a new package in a temporary directory to keep all of the services
    //  seperate when inputing them into the UnitedSystem Spoon model
    private void buildTempServices(String[] javaDependencies){

        //first get all javaDependency package names
        Map<String, List<String>> dependencyPackages = new HashMap<String, List<String>>();
        if (javaDependencies != null) {
            for (String javaDependency : javaDependencies) {
                String sPackName = javaDependency.replaceAll("-", "");
                Launcher sLauncher = new Launcher();
                sLauncher.getEnvironment().setAutoImports(true);
                sLauncher.addInputResource(path + "/" + javaDependency + "/src/main/java");
                sLauncher.run();
                List<String> packages = sLauncher.getModel().getAllPackages().stream().map(p -> p.getQualifiedName()).collect(Collectors.toList());
                packages.remove("");
                dependencyPackages.put(sPackName, packages) ;
                sLauncher.prettyprint();
            }
        }

        for (String serviceName : serviceNames){
           

            String sPackName = serviceName.replaceAll("-", "");

            Launcher sLauncher = new Launcher();
            sLauncher.getEnvironment().setAutoImports(true);
            Factory sFactory = sLauncher.getFactory();
            sLauncher.addInputResource(path + "/" + serviceName + "/src/main/java");
            for (String javaDependency : javaDependencies) {
                sLauncher.addInputResource(path + "/" + javaDependency + "/src/main/java");
            }
            sLauncher.run();

            CtModel sModel = sLauncher.getModel();

            CtRootPackage sRootPack = (CtRootPackage)sModel.getRootPackage();
            Set<CtPackage> sBasePacks = sRootPack.getPackages();

            //remove the dependency packages now that they have been used to resolve type references properly
            for (CtPackage pack : sBasePacks) {
                for (List<String> depPacks : dependencyPackages.values()) { //the stuff we want to remove
                    if (depPacks.contains(pack.getQualifiedName())) {
                        pack.delete();
                    }
                }
            }
            
            sBasePacks = sRootPack.getPackages();

            List<String> oldPackages = sModel.getAllPackages().stream().map(pack -> pack.getQualifiedName()).collect(Collectors.toList());
            oldPackages.remove("");

            CtPackage sModPack = sFactory.createPackage().setSimpleName("modules");
            sRootPack.addPackage(sModPack);

            CtPackage sServPack = sFactory.createPackage().setSimpleName(sPackName);
            sModPack.addPackage(sServPack);

            

            Collection<CompilationUnit> units = sFactory.CompilationUnit().getMap().values();
            for (CompilationUnit unit : units) {
                ModelList<CtImport> imports = unit.getImports();
                for (CtImport importVar : imports) {
                    CtReference r = importVar.getReference();
                    if (r instanceof CtTypeReference) {
                        CtTypeReference tr = (CtTypeReference)r;

                        if (tr.getPackage() == null) {
                            //do nothing
                        }
                        else if (oldPackages.contains(tr.getPackage().getQualifiedName())) { //fix references to itself
                            String newQualifiedPack = "modules." + sPackName + "." + tr.getPackage().getQualifiedName();
                            tr.setPackage(sLauncher.getFactory().Package().createReference(newQualifiedPack));
                        } 
                        else if (javaDependencies != null) { //fix references to the java dependencies
                            for (Map.Entry<String, List<String>> entry : dependencyPackages.entrySet()) {
                                if (entry.getValue().contains(tr.getPackage().getQualifiedName())) {
                                    String newQualifiedPack = "modules." + entry.getKey() + "." + tr.getPackage().getQualifiedName();
                                    tr.setPackage(sLauncher.getFactory().Package().createReference(newQualifiedPack));
                                }
                            }
                        }
                    }
                }
                // unit.getImports().clear(); // Clear all imports, fixes some weird error in Spoon
            }
            

            //some references can be to other libraries included as another module such as a common library module

            //fix references to start with "modules.<packageName>"  
            for (CtPackage pack : sBasePacks){
                for (CtTypeReference<?> tr : pack.getElements(new TypeFilter<>(CtTypeReference.class))){
                    //check if the typeReference's package is the current service's or any of the javaDepencies'
                    // if so, adjust the typeReference's package accordingly

                    if (tr.getPackage() == null) {
                        //do nothing
                    }
                    else if (oldPackages.contains(tr.getPackage().getQualifiedName())) { //fix references to itself
                        String newQualifiedPack = "modules." + sPackName + "." + tr.getPackage().getQualifiedName();
                        tr.setPackage(sLauncher.getFactory().Package().createReference(newQualifiedPack));
                    } 
                    else if (javaDependencies != null) { //fix references to the java dependencies
                        for (Map.Entry<String, List<String>> entry : dependencyPackages.entrySet()) {
                            if (entry.getValue().contains(tr.getPackage().getQualifiedName())) {
                                String newQualifiedPack = "modules." + entry.getKey() + "." + tr.getPackage().getQualifiedName();
                                tr.setPackage(sLauncher.getFactory().Package().createReference(newQualifiedPack));
                            }
                        }
                    }
                }
                sRootPack.removePackage(pack);
                sServPack.addPackage(pack);
            }
            
            sLauncher.setSourceOutputDirectory(outfile + "-temp");
            sLauncher.prettyprint();
        }
    }

    //builds the java depencies as a module
    private void buildDependencies(String[] javaDependencies){
        if (javaDependencies == null) return;
        for (String javaDependency : javaDependencies) {
            String sPackName = javaDependency.replaceAll("-", "");
            Launcher sLauncher = new Launcher();
            sLauncher.getEnvironment().setAutoImports(true);
            sLauncher.addInputResource(path + "/" + javaDependency + "/src/main/java");
            sLauncher.run();
            
            Factory sFactory = sLauncher.getFactory();
            CtModel sModel = sLauncher.getModel();
            CtRootPackage sRootPack = (CtRootPackage)sModel.getRootPackage();
            Set<CtPackage> sBasePacks = sRootPack.getPackages();

            List<String> oldPackages = sModel.getAllPackages().stream().map(pack -> pack.getQualifiedName()).collect(Collectors.toList());
            oldPackages.remove("");

            CtPackage sModPack = sFactory.createPackage().setSimpleName("modules");
            sRootPack.addPackage(sModPack);

            CtPackage sServPack = sFactory.createPackage().setSimpleName(sPackName);
            sModPack.addPackage(sServPack);
            
            for (CtPackage pack : sBasePacks){
                for (CtTypeReference<?> tr : pack.getElements(new TypeFilter<>(CtTypeReference.class))){
                    if (tr.getPackage() == null) {
                        //do nothing
                    }
                    else if (oldPackages.contains(tr.getPackage().getQualifiedName())) { //fix references to itself
                        String newQualifiedPack = "modules." + sPackName + "." + tr.getPackage().getQualifiedName();
                        tr.setPackage(sLauncher.getFactory().Package().createReference(newQualifiedPack));
                    } 
                }
                sRootPack.removePackage(pack);
                sServPack.addPackage(pack);
            }
            
            sLauncher.setSourceOutputDirectory(outfile + "-temp");
            sLauncher.prettyprint();
        }
    }


    private CtTypeReference<?> removeInterfaces(CtTypeReference<?> ref){
        CtTypeReference<?> newRef = null;
        if (ref.getTopLevelType().isInterface()){
            if (ref.getTopLevelType().getActualClass().equals(java.util.List.class)){
                newRef = factory.Type().createReference(java.util.ArrayList.class);
            } 
            else if (ref.getTopLevelType().getActualClass().equals(java.util.Map.class)){
                newRef = factory.Type().createReference(java.util.HashMap.class);
            }
            else {
                System.err.println("Unkown interface type used in inter-module communication");
                System.err.println("Make this do serialization");
                return null;
            }
        }
        else {
            newRef = ref.getTopLevelType();
        }

        for (CtTypeReference<?> arg : ref.getActualTypeArguments()){
            newRef.addActualTypeArgument(removeInterfaces(arg));
        }
        
        return newRef;
    }

}
