package edu.mjuniter.endpoints;

public abstract class Endpoint {
    //all of the values needed to identify an endpoint
    protected Protocol protocol;
    protected String uri;
    protected HttpMethod httpMethod;

    //helpful but might remove
    private boolean internal = false;

    //could use these instead of the uri
    // private String hostname;
    // private String port;
    // private String path;

    //constructor for an http endpoint
    public Endpoint(Protocol protocol, String uri, HttpMethod httpMethod){
        this.protocol = protocol;
        this.uri = uri;
        this.httpMethod = httpMethod;
    }

    //constructor for a non http endpoint
    public Endpoint(Protocol protocol, String uri){
        this.protocol = protocol;
        this.uri = uri;
        this.httpMethod = HttpMethod.NA;
    }

    //basic print for testing
    public String toString(){
        return ("Endpoint: " + protocol.name() + " " + uri + " " + httpMethod.name());
    }

    // Getter for internal flag
    public boolean isInternal() {
        return internal;
    }

    // Setter for internal flag
    public void setInternal(boolean internal) {
        this.internal = internal;
    }

    // Getter for protocol
    public Protocol getProtocol() {
        return protocol;
    }

    // Setter for protocol
    public void setProtocol(Protocol protocol) {
        this.protocol = protocol;
    }

    // Getter for URI
    public String getUri() {
        return uri;
    }

    // Setter for URI
    public void setUri(String uri) {
        this.uri = uri;
    }

    // Getter for http method
    public HttpMethod getHttpMethod() {
        return httpMethod;
    }

    // Setter for http method
    public void setHttpMethod(HttpMethod httpMethod) {
        this.httpMethod = httpMethod;
    }
}
