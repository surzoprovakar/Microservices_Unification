package edu.mjuniter.endpoints;

import java.util.ArrayList;
import java.util.List;

import edu.mjuniter.Microservice;
import edu.mjuniter.repositories.NeoRepository;
import spoon.reflect.code.CtBlock;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtParameter;
import spoon.reflect.reference.CtTypeReference;

public class ServerEndpoint extends Endpoint{

    private List<CtParameter<?>> params; //input into the endpoint
    private CtBlock<?> body; //logic of the controller if any
    private CtTypeReference<?> returnType; //output of the endpoint
    private CtMethod<?> controllerMethod; //the method itself
    private Microservice service; //reference to the service this endpoint is within

    private CtMethod<?> apiMethod; //the new api method create by mjuniter
    private List<ClientEndpoint> clientEndpoints; //the clientEndpoints that call this serverEndpoint

    // Constructor for http endpoint
    public ServerEndpoint(String serviceName, String uri, HttpMethod httpMethod, List<CtParameter<?>> params, 
        CtBlock<?> body,  CtTypeReference<?> returnType, CtMethod<?> controllerMethod, Microservice service) {

        super(Protocol.HTTP, uri, httpMethod);

        this.params = params;
        this.body = body;
        this.returnType = returnType;
        this.controllerMethod = controllerMethod;
        this.service = service;
        clientEndpoints = new ArrayList<ClientEndpoint>();

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addServerEndpoint(uri, serviceName);
    }

    // Construct for non http endpoint
    public ServerEndpoint(String serviceName, Protocol protocol, String uri, List<CtParameter<?>> params, 
        CtBlock<?> body,  CtTypeReference<?> returnType, CtMethod<?> controllerMethod, Microservice service) {

        super(protocol, uri);

        this.params = params;
        this.body = body;
        this.returnType = returnType;
        this.controllerMethod = controllerMethod;
        this.service = service;
        clientEndpoints = new ArrayList<ClientEndpoint>();

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addServerEndpoint(uri, serviceName);
    }

    //converts the uri and httpMethodName into the api method name for the endpoint in camelcase
    public String getApiMethodName(){
        String apiMethName = httpMethod.name().toLowerCase();
        String[] segs = uri.replaceAll("[\\{\\}]", "").split("/");
        for (String seg : segs){
            if (seg.equals("")) continue;
            apiMethName += Character.toUpperCase(seg.charAt(0)) + seg.substring(1).toLowerCase().replace("-","");
        }
        return apiMethName;
    }

    // Getter for clientEndpoints
    public List<ClientEndpoint> getClientEndpoints() {
        return clientEndpoints;
    }

    // Getter for method
    public CtMethod<?> getApiMethod() {
        return apiMethod;
    }

    // Setter for method
    public void setApiMethod(CtMethod<?> apiMethod) {
        this.apiMethod = apiMethod;
    }

    // Getter for params
    public List<CtParameter<?>> getParams() {
        return params;
    }

    // Setter for params
    public void setParams(List<CtParameter<?>> params) {
        this.params = params;
    }

    // Getter for body
    public CtBlock<?> getBody() {
        return body;
    }

    // Setter for body
    public void setBody(CtBlock<?> body) {
        this.body = body;
    }

    // Getter for type
    public CtTypeReference<?> getReturnType() {
        return returnType;
    }

    // Setter for type
    public void setReturnType(CtTypeReference<?> returnType) {
        this.returnType = returnType;
    }

    // Getter for controller method
    public CtMethod<?> getControllerMethod() {
        return controllerMethod;
    }

    // Setter for controler method
    public void setControllerMethod(CtMethod<?> controllerMethod) {
        this.controllerMethod = controllerMethod;
    }

    // Getter for service
    public Microservice getService() {
        return service;
    }

    // Setter for service
    public void setService(Microservice service) {
        this.service = service;
    }
}
