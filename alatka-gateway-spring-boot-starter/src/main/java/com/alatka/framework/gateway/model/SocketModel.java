package com.alatka.framework.gateway.model;

public class SocketModel {

    private String id;
    private Boolean enabled;
    private Type type;
    private Integer port;
    private Boolean usingNio;
    private Integer connectTimeout;
    private Integer readTimeout;
    private String serializer;
    private String deserializer;
    private String bytesMessageMapper;

    public static enum Type {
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

    public Boolean getUsingNio() {
        return usingNio;
    }

    public void setUsingNio(Boolean usingNio) {
        this.usingNio = usingNio;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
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

    public String getBytesMessageMapper() {
        return bytesMessageMapper;
    }

    public void setBytesMessageMapper(String bytesMessageMapper) {
        this.bytesMessageMapper = bytesMessageMapper;
    }
}
