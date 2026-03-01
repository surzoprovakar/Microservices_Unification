package edu.mjuniter.endpoints;

import java.util.List;

import edu.mjuniter.repositories.NeoRepository;
import spoon.reflect.declaration.CtElement;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.code.CtExpression;

//Could have used a record but wanted the boolean flag to be mutable

public class ClientEndpoint extends Endpoint{

    private CtElement originalMethod; //the original method that the service calls to interact with the server
    private ServerEndpoint serverEndpoint; //reference to the serverEndpoint this client is remote calling
    private List<CtExpression<?>> argumentExpressions; //store the argument expressions from the orginal method

    // Constructor for http endpoint
    public ClientEndpoint(String serviceName, String uri, HttpMethod httpMethod, CtElement originalMethod) {
        super(Protocol.HTTP, uri, httpMethod);
        this.originalMethod = originalMethod;

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addClientEndpoint(uri, serviceName);
    }

    // Constructor for http endpoint with argument expressions
    public ClientEndpoint(String serviceName, String uri, HttpMethod httpMethod, CtElement originalMethod, List<CtExpression<?>> argumentExpressions) {
        super(Protocol.HTTP, uri, httpMethod);
        this.originalMethod = originalMethod;
        this.argumentExpressions = argumentExpressions;

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addClientEndpoint(uri, serviceName);
    }

    // Constructor for non http endpoint
    public ClientEndpoint(String serviceName, Protocol protocol, String uri, CtElement originalMethod) {
        super(protocol, uri);
        this.originalMethod = originalMethod;

        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.addClientEndpoint(uri, serviceName);
    }

    public boolean directMatches(ServerEndpoint serverEndpoint){
        ClientEndpoint clientEndpoint = this;
        
        //some uris may have leading {pathVariable}'s which often means they are used to identify the service. 
        //  These leading {pathVariable}'s are rarely actual path variables so it should be fine to remove them in most cases.
        String clientUri = clientEndpoint.uri.replaceAll("^(\\{pathVariable\\}/)+", "");
        String serverUri = serverEndpoint.uri.replaceAll("^(\\{pathVariable\\}/)+", "");

        // Split the URIs into segments
        String[] clientSegments = clientUri.split("/");
        String[] serverSegments = serverUri.split("/");

        if (!(clientSegments.length == serverSegments.length)) return false;

        for (int i = 0; i < clientSegments.length; i++) {
            if (!clientSegments[i].equals(serverSegments[i])) {
                return false;
            }
        }

        //we know the URIs match, now check the rest
        return clientEndpoint.protocol==serverEndpoint.protocol && clientEndpoint.httpMethod==serverEndpoint.httpMethod;
    }

    public boolean looseMatches(ServerEndpoint serverEndpoint){
        ClientEndpoint clientEndpoint = this;
        
        //some uris may have leading {pathVariable}'s which often means they are used to identify the service. 
        //  These leading {pathVariable}'s are rarely actual path variables so it should be fine to remove them in most cases.
        String clientUri = clientEndpoint.uri.replaceAll("^(\\{pathVariable\\}/)+", "");
        String serverUri = serverEndpoint.uri.replaceAll("^(\\{pathVariable\\}/)+", "");

        // Split the URIs into segments
        String[] clientSegments = clientUri.split("/");
        String[] serverSegments = serverUri.split("/");

        //all segments must match or the serverSegment must a pathVariable
        if (!(clientSegments.length == serverSegments.length))  return false;

        for (int i = 0; i < clientSegments.length; i++) {
            if ( ! (clientSegments[i].equals(serverSegments[i]) || serverSegments[i].equals("{pathVariable}")) ) {
                return false;
            }
        }

        //we know the URIs match, now check the rest
        return clientEndpoint.protocol==serverEndpoint.protocol && clientEndpoint.httpMethod==serverEndpoint.httpMethod;
    }

    // Getter for method
    public CtElement getOriginalMethod() {
        return originalMethod;
    }

    // Setter for method
    public void setOriginalMethod(CtMethod<?> method) {
        this.originalMethod = method;
    }

    // Getter for api method
    public ServerEndpoint getServerEndpoint() {
        return serverEndpoint;
    }

    // Setter for api method
    public void setServerEndpoint(ServerEndpoint serverEndpoint) {
        this.serverEndpoint = serverEndpoint;
    }

    // Getter for argument expressions
    public List<CtExpression<?>> getArgumentExpressions() {
        return argumentExpressions;
    }
}
