package com.alatka.framework.gateway.property;

import javax.validation.Valid;

public class UpstreamProperty extends GenericStreamProperty {

    @Valid
    private HttpServerProperty http;

    public HttpServerProperty getHttp() {
        return http;
    }

    public void setHttp(HttpServerProperty http) {
        this.http = http;
    }
}
