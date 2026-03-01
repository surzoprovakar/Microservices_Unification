package edu.mjuniter.endpoints;

public enum HttpMethod {
    GET,
    POST,
    PUT,
    DELETE,
    PATCH,
    NA; //Not Available

    public static HttpMethod valueOfIgnoreCase(String name) {
        return valueOf(name.toUpperCase());
    }
}
