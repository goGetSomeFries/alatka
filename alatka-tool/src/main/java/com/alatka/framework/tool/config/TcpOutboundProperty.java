package com.alatka.framework.tool.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = TcpOutboundProperty.PREFIX)
@ConditionalOnProperty(prefix = TcpOutboundProperty.PREFIX, name = "enabled", havingValue = "true")
public class TcpOutboundProperty {

    public static final String PREFIX = "alatka.tool.tcp-outbound";

    private boolean enabled;

    private boolean simplex;
    private boolean clientMode;

    private boolean singleUse;
    private String host;
    private int port;
    private int connectionTimeout;
    private int soTimeout;

    private TaskExecutorProperty taskExecutor;

    private PollerMetadataProperty pollerMetadata;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isSimplex() {
        return simplex;
    }

    public void setSimplex(boolean simplex) {
        this.simplex = simplex;
    }

    public boolean isClientMode() {
        return clientMode;
    }

    public void setClientMode(boolean clientMode) {
        this.clientMode = clientMode;
    }

    public boolean isSingleUse() {
        return singleUse;
    }

    public void setSingleUse(boolean singleUse) {
        this.singleUse = singleUse;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public int getConnectionTimeout() {
        return connectionTimeout;
    }

    public void setConnectionTimeout(int connectionTimeout) {
        this.connectionTimeout = connectionTimeout;
    }

    public int getSoTimeout() {
        return soTimeout;
    }

    public void setSoTimeout(int soTimeout) {
        this.soTimeout = soTimeout;
    }

    public TaskExecutorProperty getTaskExecutor() {
        return taskExecutor;
    }

    public void setTaskExecutor(TaskExecutorProperty taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    public PollerMetadataProperty getPollerMetadata() {
        return pollerMetadata;
    }

    public void setPollerMetadata(PollerMetadataProperty pollerMetadata) {
        this.pollerMetadata = pollerMetadata;
    }
}
