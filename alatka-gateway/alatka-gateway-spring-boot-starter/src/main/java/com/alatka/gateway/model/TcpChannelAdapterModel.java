package com.alatka.gateway.model;

public class TcpChannelAdapterModel extends ChannelAdapterModel {

    private Boolean clientMode;

    public Boolean getClientMode() {
        return clientMode;
    }

    public void setClientMode(Boolean clientMode) {
        this.clientMode = clientMode;
    }
}
