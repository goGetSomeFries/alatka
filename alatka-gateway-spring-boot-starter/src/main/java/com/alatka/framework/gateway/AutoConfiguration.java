package com.alatka.framework.gateway;

import com.alatka.framework.gateway.config.SerializerConfig;
import com.alatka.framework.gateway.model.GatewayModel;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(GatewayModel.class)
@ImportAutoConfiguration(SerializerConfig.class)
public class AutoConfiguration {
}
