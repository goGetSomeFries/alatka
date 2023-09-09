package com.alatka.framework.gateway.endpoint;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

/**
 * tcp 双向通信
 *
 * @author ybliu
 */

@Configuration
@ConditionalOnProperty(value = "alatka.upstream.socket.enabled", havingValue = "true")
public class TcpTwoWayEndpoint {

    @Bean("")
    public TcpInboundGateway tcpInboundGateway() throws Exception {
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setClientMode(false);
        gateway.setConnectionFactory(factoryBean().getObject());

        return gateway;
    }

    @Bean("")
    public TcpConnectionFactoryFactoryBean factoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType("server");

        return factoryBean;
    }
}
