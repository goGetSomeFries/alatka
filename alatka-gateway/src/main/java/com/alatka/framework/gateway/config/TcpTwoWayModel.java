package com.alatka.framework.gateway.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("alatka.tcp.two-way")
@ConditionalOnProperty(value = "alatka.tcp.two-way.enabled", havingValue = "true")
public class TcpTwoWayModel {
}
