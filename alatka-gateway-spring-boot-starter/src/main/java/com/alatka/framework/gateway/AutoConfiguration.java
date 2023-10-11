package com.alatka.framework.gateway;

import com.alatka.framework.gateway.config.BeanDefinitionRegisterConfig;
import com.alatka.framework.gateway.config.SerializerConfig;
import com.alatka.framework.gateway.property.GatewayProperty;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(GatewayProperty.class)
@ImportAutoConfiguration({
        SerializerConfig.class,
        BeanDefinitionRegisterConfig.class})
public class AutoConfiguration {
}
