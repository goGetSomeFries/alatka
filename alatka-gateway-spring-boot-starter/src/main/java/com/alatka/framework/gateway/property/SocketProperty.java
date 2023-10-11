package com.alatka.framework.gateway.property;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class SocketProperty {

    private String id;
    private Boolean enabled = true;
    @NotNull
    private SocketType socketType;
    @NotNull
    @JsonIgnore
    private Boolean server;
    private String host;
    @Min(0)
    @Max(65535)
    private Integer port;
    private Boolean usingNio = false;
    private Boolean usingDirectBuffers = false;
    private Boolean singleUse = false;
    // socket参数
    private Integer backlog = 5;
    private Boolean soKeepAlive = false;
    private Integer soLinger = -1;
    private Integer soReceiveBufferSize;
    private Integer soSendBufferSize;
    private Boolean soTcpNoDelay = false;
    private Integer connectTimeout = 60000;
    private Integer readTimeout = -1;

    @NotEmpty
    private String serializer;
    @NotEmpty
    private String deserializer;
    @NotEmpty
    private String tcpMessageMapper;

    private String taskExecutor;

    public static enum SocketType {
        ONE_WAY, TWO_WAY
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public SocketType getSocketType() {
        return socketType;
    }

    public void setSocketType(SocketType socketType) {
        this.socketType = socketType;
    }

    public Boolean getServer() {
        return server;
    }

    public void setServer(Boolean server) {
        this.server = server;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Boolean getUsingNio() {
        return usingNio;
    }

    public void setUsingNio(Boolean usingNio) {
        this.usingNio = usingNio;
    }

    public Boolean getUsingDirectBuffers() {
        return usingDirectBuffers;
    }

    public void setUsingDirectBuffers(Boolean usingDirectBuffers) {
        this.usingDirectBuffers = usingDirectBuffers;
    }

    public Boolean getSingleUse() {
        return singleUse;
    }

    public void setSingleUse(Boolean singleUse) {
        this.singleUse = singleUse;
    }

    public Integer getBacklog() {
        return backlog;
    }

    public void setBacklog(Integer backlog) {
        this.backlog = backlog;
    }

    public Boolean getSoKeepAlive() {
        return soKeepAlive;
    }

    public void setSoKeepAlive(Boolean soKeepAlive) {
        this.soKeepAlive = soKeepAlive;
    }

    public Integer getSoLinger() {
        return soLinger;
    }

    public void setSoLinger(Integer soLinger) {
        this.soLinger = soLinger;
    }

    public Integer getSoReceiveBufferSize() {
        return soReceiveBufferSize;
    }

    public void setSoReceiveBufferSize(Integer soReceiveBufferSize) {
        this.soReceiveBufferSize = soReceiveBufferSize;
    }

    public Integer getSoSendBufferSize() {
        return soSendBufferSize;
    }

    public void setSoSendBufferSize(Integer soSendBufferSize) {
        this.soSendBufferSize = soSendBufferSize;
    }

    public Boolean getSoTcpNoDelay() {
        return soTcpNoDelay;
    }

    public void setSoTcpNoDelay(Boolean soTcpNoDelay) {
        this.soTcpNoDelay = soTcpNoDelay;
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

    public String getSerializer() {
        return serializer;
    }

    public void setSerializer(String serializer) {
        this.serializer = serializer;
    }

    public String getDeserializer() {
        return deserializer;
    }

    public void setDeserializer(String deserializer) {
        this.deserializer = deserializer;
    }

    public String getTcpMessageMapper() {
        return tcpMessageMapper;
    }

    public void setTcpMessageMapper(String tcpMessageMapper) {
        this.tcpMessageMapper = tcpMessageMapper;
    }

    public String getTaskExecutor() {
        return taskExecutor;
    }

    public void setTaskExecutor(String taskExecutor) {
        this.taskExecutor = taskExecutor;
    }
}
