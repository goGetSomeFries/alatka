package com.alatka.framework.gateway.model;

public class GenericStreamModel {

    private String id;
    private SocketModel socket;
    private HttpModel http;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public SocketModel getSocket() {
        return socket;
    }

    public void setSocket(SocketModel socket) {
        this.socket = socket;
    }

    public HttpModel getHttp() {
        return http;
    }

    public void setHttp(HttpModel http) {
        this.http = http;
    }
}
