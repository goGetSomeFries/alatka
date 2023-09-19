package com.alatka.framework.gateway.socket.model;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("alatka.gateway.upstream.socket")
public class TwoWayServerModel {

    private Boolean enabled;
    private Integer port;
    private Boolean nio = false;
    private Integer connectTimeout = 60000;
    private Integer readTimeout = -1;
    private Boolean keepAlive;

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Boolean getNio() {
        return nio;
    }

    public void setNio(Boolean nio) {
        this.nio = nio;
    }

    public Integer getConnectTimeout() {
        return connectTimeout;
    }

    public void setConnectTimeout(Integer connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public Integer getReadTimeout() {
        return readTimeout;
    }

    public void setReadTimeout(Integer readTimeout) {
        this.readTimeout = readTimeout;
    }

    public Boolean getKeepAlive() {
        return keepAlive;
    }

    public void setKeepAlive(Boolean keepAlive) {
        this.keepAlive = keepAlive;
    }
}
