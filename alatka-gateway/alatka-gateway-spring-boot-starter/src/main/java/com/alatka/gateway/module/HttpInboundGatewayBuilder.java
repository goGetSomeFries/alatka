package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.adapter.HttpRequestHandlingMessagingGatewayBeanDefinitionRegister;
import com.alatka.gateway.property.HttpServerProperty;

public class HttpInboundGatewayBuilder extends UpstreamBuilder<HttpServerProperty> {

    public static HttpInboundGatewayBuilder INSTANCE = new HttpInboundGatewayBuilder();

    @Override
    public void build(String routeId, HttpServerProperty http, String outputChannel, String inputChannel) {
        if (http != null && http.getEnabled()) {
            // TODO 逻辑待完善
            String prefix = this.generatePrefix(routeId, "upstream", "http");
            http.setOutputChannel(outputChannel);
            http.setInputChannel(inputChannel);
            BeanDefinitionRegisterUtil.registerChannelAdapter(
                    HttpRequestHandlingMessagingGatewayBeanDefinitionRegister.class, http, prefix);
        }
    }
}
