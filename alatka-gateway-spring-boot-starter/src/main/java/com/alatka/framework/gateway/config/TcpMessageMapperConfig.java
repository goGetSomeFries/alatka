package com.alatka.framework.gateway.config;


import com.alatka.framework.gateway.support.PassThroughBytesMessageMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;

@Configuration
public class TcpMessageMapperConfig {

    @Bean
    public TcpMessageMapper passThroughTcpMessageMapper() {
        TcpMessageMapper mapper = new TcpMessageMapper();
        mapper.setBytesMessageMapper(new PassThroughBytesMessageMapper());
        return mapper;
    }

}
