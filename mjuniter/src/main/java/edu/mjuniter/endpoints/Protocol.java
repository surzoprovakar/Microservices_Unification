package edu.mjuniter.endpoints;

public enum Protocol {
    HTTP,
    GRPC,
    TCP;

    public static Protocol valueOfIgnoreCase(String name) {
        return valueOf(name.toUpperCase());
    }
}