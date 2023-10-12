package com.alatka.framework.gateway.model;

public class TcpMessageHandlerModel extends MessageHandlerModel {

    private Boolean clientMode;

    private String source;

    public Boolean getClientMode() {
        return clientMode;
    }

    public void setClientMode(Boolean clientMode) {
        this.clientMode = clientMode;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
