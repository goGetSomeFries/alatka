package com.alatka.framework.gateway.property;

public class GenericStreamProperty {

    private String id;
    private SocketProperty socket;
    private HttpProperty http;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public SocketProperty getSocket() {
        return socket;
    }

    public void setSocket(SocketProperty socket) {
        this.socket = socket;
    }

    public HttpProperty getHttp() {
        return http;
    }

    public void setHttp(HttpProperty http) {
        this.http = http;
    }
}
