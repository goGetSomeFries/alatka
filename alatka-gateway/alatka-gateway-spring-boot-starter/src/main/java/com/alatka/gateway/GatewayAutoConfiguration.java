package com.alatka.gateway;

import com.alatka.gateway.config.BeanDefinitionRegisterConfig;
import com.alatka.gateway.config.DefaultConfig;
import com.alatka.gateway.property.GatewayProperty;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author ybliu
 */
@Configuration
@EnableConfigurationProperties(GatewayProperty.class)
@ImportAutoConfiguration({
        BeanDefinitionRegisterConfig.class,
        DefaultConfig.class})
public class GatewayAutoConfiguration {

}
