package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.adapter.TcpInboundGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.gateway.model.TcpChannelAdapterModel;
import com.alatka.gateway.property.SocketProperty;

public class TcpInboundGatewayBuilder extends UpstreamBuilder<SocketProperty> {

    public static TcpInboundGatewayBuilder INSTANCE = new TcpInboundGatewayBuilder();

    @Override
    public void build(String routeId, SocketProperty socket, String outputChannel, String inputChannel) {
        if (socket != null && socket.getEnabled()) {
            socket.setServer(true);
            String prefix = this.generatePrefix(routeId, "upstream", "socket");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, true);

            TcpChannelAdapterModel model = new TcpChannelAdapterModel();
            model.setClientMode(false);
            model.setOutputChannel(outputChannel);
            model.setInputChannel(inputChannel);
            model.setSource(sourceName);
            BeanDefinitionRegisterUtil.registerChannelAdapter(
                    TcpInboundGatewayBeanDefinitionRegister.class, model, prefix);
        }
    }
}
