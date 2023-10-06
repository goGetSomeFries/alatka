package com.alatka.framework.gateway.register;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.mapping.BytesMessageMapper;

public class TcpMessageMapperBeanDefinitionRegister extends BeanDefinitionRegister<BytesMessageMapper> {

    public TcpMessageMapperBeanDefinitionRegister() {
        super();
    }

    public TcpMessageMapperBeanDefinitionRegister(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected BeanDefinitionBuilder doRegister(BytesMessageMapper param) {
        return BeanDefinitionBuilder
                .genericBeanDefinition(TcpMessageMapper.class, TcpMessageMapper::new)
                .addPropertyValue("bytesMessageMapper", param);
    }

    @Override
    protected String beanName() {
        return "tcpMessageMapper";
    }
}
