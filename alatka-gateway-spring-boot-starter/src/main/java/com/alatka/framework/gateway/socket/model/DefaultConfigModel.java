package com.alatka.framework.gateway.socket.model;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("alatka.gateway.default")
public class DefaultConfigModel {

    private Integer connectTimeout;
    private Integer readTimeout;
}
