package com.alatka.framework.gateway.config;

import com.alatka.framework.gateway.register.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanDefinitionRegisterConfig {

    @Bean
    public TcpConnectionFactoryFactoryBeanBeanDefinitionRegister tcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        return new TcpConnectionFactoryFactoryBeanBeanDefinitionRegister();
    }
}
