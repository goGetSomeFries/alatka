package com.alatka.framework.gateway.property;

import javax.validation.Valid;

public class GenericStreamProperty {

    /**
     * 单工接收
     */
    @Valid
    private SocketProperty socketR;
    /**
     * 单工发送
     */
    @Valid
    private SocketProperty socketS;
    /**
     * 双工接收发送
     */
    @Valid
    private SocketProperty socket;


    public SocketProperty getSocket() {
        return socket;
    }

    public void setSocket(SocketProperty socket) {
        this.socket = socket;
    }

    public SocketProperty getSocketR() {
        return socketR;
    }

    public void setSocketR(SocketProperty socketR) {
        this.socketR = socketR;
    }

    public SocketProperty getSocketS() {
        return socketS;
    }

    public void setSocketS(SocketProperty socketS) {
        this.socketS = socketS;
    }
}
