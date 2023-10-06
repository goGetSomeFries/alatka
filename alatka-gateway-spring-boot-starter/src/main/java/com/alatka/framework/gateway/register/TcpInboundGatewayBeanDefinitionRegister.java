package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

public class TcpInboundGatewayBeanDefinitionRegister extends ChannelAdapterBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpInboundGateway.class, TcpInboundGateway::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource())
                .addPropertyValue("requestChannelName", param.getRequestChannel())
                .addPropertyValue("replyChannelName", param.getResponseChannel());
        return builder;
    }

    @Override
    protected String beanName() {
        return "tcpInboundGateway";
    }
}
