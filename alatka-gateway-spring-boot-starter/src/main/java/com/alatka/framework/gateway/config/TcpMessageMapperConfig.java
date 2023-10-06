package com.alatka.framework.gateway.config;


import com.alatka.framework.gateway.support.PassThroughBytesMessageMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;

@Configuration
@ConditionalOnBean(TcpConnectionFactoryFactoryBean.class)
public class TcpMessageMapperConfig {

    @Bean
    public TcpMessageMapper passThroughTcpMessageMapper() {
        TcpMessageMapper mapper = new TcpMessageMapper();
        mapper.setBytesMessageMapper(new PassThroughBytesMessageMapper());
        return mapper;
    }

}
