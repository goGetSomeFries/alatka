package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.handler.adapter.TcpSendingMessageHandlerBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.model.TcpMessageHandlerModel;
import com.alatka.gateway.property.SocketProperty;

public class TcpSendingBuilder extends DownstreamBuilder<SocketProperty> {

    public static ChannelAdapterBuilder INSTANCE = new TcpSendingBuilder();

    @Override
    public void build(String routeId, SocketProperty socket, String outputChannel, String inputChannel) {
        if (socket != null && socket.getEnabled()) {
            socket.setServer(false);
            String prefix = this.generatePrefix(routeId, "downstream", "socketS");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, false);

            TcpMessageHandlerModel messageHandlerModel = new TcpMessageHandlerModel();
            messageHandlerModel.setClientMode(true);
            messageHandlerModel.setSource(sourceName);
            String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(
                    TcpSendingMessageHandlerBeanDefinitionRegister.class, messageHandlerModel, prefix);

            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }
    }
}
