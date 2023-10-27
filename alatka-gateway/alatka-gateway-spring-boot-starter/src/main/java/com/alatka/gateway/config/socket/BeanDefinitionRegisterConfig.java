package com.alatka.gateway.config.socket;

import com.alatka.gateway.component.adapter.TcpInboundGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.adapter.TcpReceivingChannelAdapterBeanDefinitionRegister;
import com.alatka.gateway.component.handler.adapter.TcpOutboundGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.handler.adapter.TcpSendingMessageHandlerBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;
import org.springframework.integration.ip.tcp.TcpReceivingChannelAdapter;
import org.springframework.integration.ip.tcp.TcpSendingMessageHandler;

/**
 * @author ybliu
 */
@Configuration
public class BeanDefinitionRegisterConfig {

    // support
    @Bean
    @ConditionalOnClass(TcpConnectionFactoryFactoryBean.class)
    public static TcpConnectionFactoryFactoryBeanBeanDefinitionRegister tcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        return new TcpConnectionFactoryFactoryBeanBeanDefinitionRegister();
    }

    // =====================================
    // channel adapter
    @Bean
    @ConditionalOnClass(TcpOutboundGateway.class)
    public static TcpOutboundGatewayBeanDefinitionRegister tcpOutboundGatewayBeanDefinitionRegister() {
        return new TcpOutboundGatewayBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(TcpSendingMessageHandler.class)
    public static TcpSendingMessageHandlerBeanDefinitionRegister tcpSendingMessageHandlerBeanDefinitionRegister() {
        return new TcpSendingMessageHandlerBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(TcpInboundGateway.class)
    public static TcpInboundGatewayBeanDefinitionRegister tcpInboundGatewayBeanDefinitionRegister() {
        return new TcpInboundGatewayBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(TcpReceivingChannelAdapter.class)
    public static TcpReceivingChannelAdapterBeanDefinitionRegister tcpReceivingChannelAdapterBeanDefinitionRegister() {
        return new TcpReceivingChannelAdapterBeanDefinitionRegister();
    }
}
