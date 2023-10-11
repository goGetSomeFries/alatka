package com.alatka.framework.gateway.model;

import com.fasterxml.jackson.annotation.JsonIgnoreType;

@JsonIgnoreType
public class ChannelAdapterModel {

    private String requestChannel;
    private String responseChannel;
    private String source;

    public String getRequestChannel() {
        return requestChannel;
    }

    public void setRequestChannel(String requestChannel) {
        this.requestChannel = requestChannel;
    }

    public String getResponseChannel() {
        return responseChannel;
    }

    public void setResponseChannel(String responseChannel) {
        this.responseChannel = responseChannel;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
