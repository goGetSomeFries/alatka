package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.handler.adapter.TcpOutboundGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.model.TcpMessageHandlerModel;
import com.alatka.gateway.property.SocketProperty;

public class TcpOutboundGatewayBuilder extends DownstreamBuilder<SocketProperty> {

    public static TcpOutboundGatewayBuilder INSTANCE = new TcpOutboundGatewayBuilder();

    @Override
    public void build(String routeId, SocketProperty socket, String outputChannel, String inputChannel) {
        if (socket != null && socket.getEnabled()) {
            socket.setServer(false);
            String prefix = this.generatePrefix(routeId, "downstream", "socket");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, false);

            TcpMessageHandlerModel messageHandlerModel = new TcpMessageHandlerModel();
            messageHandlerModel.setClientMode(true);
            messageHandlerModel.setOutputChannel(outputChannel);
            messageHandlerModel.setSource(sourceName);
            String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(
                    TcpOutboundGatewayBeanDefinitionRegister.class, messageHandlerModel, prefix);

            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }
    }
}
