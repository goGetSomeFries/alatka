package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import com.alatka.framework.gateway.register.adapter.ChannelAdapterBeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpReceivingChannelAdapter;

public class TcpReceivingChannelAdapterBeanDefinitionRegister extends ChannelAdapterBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpReceivingChannelAdapter::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource())
                .addPropertyValue("outputChannelName", param.getRequestChannel());
        return builder;
    }

    @Override
    protected Class<TcpReceivingChannelAdapter> beanClass() {
        return TcpReceivingChannelAdapter.class;
    }
}
