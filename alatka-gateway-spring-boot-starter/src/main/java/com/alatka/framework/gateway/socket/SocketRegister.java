package com.alatka.framework.gateway.socket;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

public class SocketRegister {

    public static void register() {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpInboundGateway.class, TcpInboundGateway::new)
                .addPropertyValue("", null);
    }
}
