package com.alatka.framework.gateway.config;

import com.alatka.framework.gateway.register.support.TaskExecutorBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ybliu
 */
@Configuration
public class BeanDefinitionRegisterConfig {

    @Bean
    public TaskExecutorBeanDefinitionRegister taskExecutorBeanDefinitionRegister() {
        return new TaskExecutorBeanDefinitionRegister();
    }

    @Bean
    public TcpConnectionFactoryFactoryBeanBeanDefinitionRegister tcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        return new TcpConnectionFactoryFactoryBeanBeanDefinitionRegister();
    }
}
