package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.adapter.TcpReceivingChannelAdapterBeanDefinitionRegister;
import com.alatka.gateway.component.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.gateway.model.TcpChannelAdapterModel;
import com.alatka.gateway.property.SocketProperty;

public class TcpReceivingBuilder extends UpstreamBuilder<SocketProperty> {

    public static ChannelAdapterBuilder INSTANCE = new TcpReceivingBuilder();

    @Override
    public void build(String routeId, SocketProperty socket, String outputChannel, String inputChannel) {
        if (socket != null && socket.getEnabled()) {
            socket.setServer(true);
            String prefix = this.generatePrefix(routeId, "upstream", "socketR");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, true);

            TcpChannelAdapterModel model = new TcpChannelAdapterModel();
            model.setClientMode(false);
            model.setOutputChannel(outputChannel);
            model.setSource(sourceName);
            BeanDefinitionRegisterUtil.registerChannelAdapter(
                    TcpReceivingChannelAdapterBeanDefinitionRegister.class, model, prefix);
        }
    }
}
