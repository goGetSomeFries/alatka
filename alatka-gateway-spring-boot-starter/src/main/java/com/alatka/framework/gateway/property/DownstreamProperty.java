package com.alatka.framework.gateway.property;

import javax.validation.Valid;

public class DownstreamProperty extends GenericStreamProperty {

    @Valid
    private HttpClientProperty http;

    public HttpClientProperty getHttp() {
        return http;
    }

    public void setHttp(HttpClientProperty http) {
        this.http = http;
    }
}
