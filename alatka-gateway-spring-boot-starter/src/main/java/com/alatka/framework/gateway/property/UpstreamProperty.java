package com.alatka.framework.gateway.property;

public class UpstreamProperty extends GenericStreamProperty {

    private HttpServerProperty http;

    public HttpServerProperty getHttp() {
        return http;
    }

    public void setHttp(HttpServerProperty http) {
        this.http = http;
    }
}
