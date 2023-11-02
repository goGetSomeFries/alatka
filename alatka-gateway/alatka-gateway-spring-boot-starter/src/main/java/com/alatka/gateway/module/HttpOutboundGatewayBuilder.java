package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.handler.adapter.HttpRequestExecutingMessageHandlerBeanDefinitionRegister;
import com.alatka.gateway.property.HttpClientProperty;

public class HttpOutboundGatewayBuilder extends DownstreamBuilder<HttpClientProperty> {

    public static HttpOutboundGatewayBuilder INSTANCE = new HttpOutboundGatewayBuilder();

    @Override
    public String buildHandler(String prefix, HttpClientProperty http, String outputChannel) {
        if (http != null && http.getEnabled()) {
            http.setOutputChannel(outputChannel);
            return BeanDefinitionRegisterUtil.registerMessageHandler(
                    HttpRequestExecutingMessageHandlerBeanDefinitionRegister.class, http, prefix);

        }
        return null;
    }

    @Override
    protected String buildPrefix(String routeId, String identity) {
        return this.generatePrefix(routeId, identity, "http");
    }
}
