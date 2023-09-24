package com.alatka.framework.gateway.register;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.mapping.BytesMessageMapper;

public class TcpMessageMapperBeanDefinitionRegister extends BeanDefinitionRegister<BytesMessageMapper> {
    @Override
    protected BeanDefinition doRegister(BytesMessageMapper param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpMessageMapper.class, TcpMessageMapper::new)
                .addPropertyValue("bytesMessageMapper", param);
        return builder.getBeanDefinition();
    }

    @Override
    protected String beanName() {
        return "tcpMessageMapper";
    }
}
