package com.alatka.framework.gateway;

import com.alatka.framework.gateway.model.GatewayModel;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(GatewayModel.class)
public class AutoConfiguration {
}
