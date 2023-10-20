package com.alatka.gateway;

import com.alatka.gateway.config.BeanDefinitionRegisterConfig;
import com.alatka.gateway.config.SerializerConfig;
import com.alatka.gateway.config.TcpMessageMapperConfig;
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
        SerializerConfig.class,
        TcpMessageMapperConfig.class,
        BeanDefinitionRegisterConfig.class})
public class GatewayAutoConfiguration {

}
