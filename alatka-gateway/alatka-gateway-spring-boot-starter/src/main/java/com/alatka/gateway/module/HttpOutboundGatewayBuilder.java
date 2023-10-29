package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.handler.adapter.HttpRequestExecutingMessageHandlerBeanDefinitionRegister;
import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.property.HttpClientProperty;

public class HttpOutboundGatewayBuilder extends DownstreamBuilder<HttpClientProperty> {

    public static HttpOutboundGatewayBuilder INSTANCE = new HttpOutboundGatewayBuilder();

    @Override
    public void build(String routeId, HttpClientProperty http, String outputChannel, String inputChannel) {
        if (http != null && http.getEnabled()) {
            http.setOutputChannel(outputChannel);
            String prefix = this.generatePrefix(routeId, "downstream", "http");
            String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(
                    HttpRequestExecutingMessageHandlerBeanDefinitionRegister.class, http, prefix);

            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }
    }
}
