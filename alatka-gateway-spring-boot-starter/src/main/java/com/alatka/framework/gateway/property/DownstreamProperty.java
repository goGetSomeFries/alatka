package com.alatka.framework.gateway.property;

public class DownstreamProperty extends GenericStreamProperty {

    private HttpClientProperty http;

    public HttpClientProperty getHttp() {
        return http;
    }

    public void setHttp(HttpClientProperty http) {
        this.http = http;
    }
}
