package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.handler.adapter.TcpOutboundGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.gateway.model.TcpMessageHandlerModel;
import com.alatka.gateway.property.SocketProperty;

public class TcpOutboundGatewayBuilder extends DownstreamBuilder<SocketProperty> {

    public static TcpOutboundGatewayBuilder INSTANCE = new TcpOutboundGatewayBuilder();

    @Override
    public String buildHandler(String prefix, SocketProperty socket, String outputChannel) {
        if (socket != null && socket.getEnabled()) {
            socket.setServer(false);
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, false);

            TcpMessageHandlerModel messageHandlerModel = new TcpMessageHandlerModel();
            messageHandlerModel.setClientMode(true);
            messageHandlerModel.setOutputChannel(outputChannel);
            messageHandlerModel.setSource(sourceName);
            return BeanDefinitionRegisterUtil.registerMessageHandler(
                    TcpOutboundGatewayBeanDefinitionRegister.class, messageHandlerModel, prefix);
        }
        return null;
    }

    @Override
    protected String buildPrefix(String routeId, String identity) {
        return this.generatePrefix(routeId, identity, "socket");
    }
}
