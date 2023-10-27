package com.alatka.gateway.component.adapter;

import com.alatka.gateway.model.TcpChannelAdapterModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpReceivingChannelAdapter;

public class TcpReceivingChannelAdapterBeanDefinitionRegister extends ChannelAdapterBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpReceivingChannelAdapter::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource());
        return builder;
    }

    @Override
    protected Class<TcpReceivingChannelAdapter> beanClass() {
        return TcpReceivingChannelAdapter.class;
    }
}
