package com.alatka.framework.gateway.socket.endpoint;

import com.alatka.framework.gateway.socket.model.TwoWayServerModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;

@Configuration
@ConditionalOnProperty(value = "alatka.upstream.socket.enabled", havingValue = "true", matchIfMissing = false)
@EnableConfigurationProperties(TwoWayServerModel.class)
public class TwoWayServerEndpoint {

    @Autowired
    private TwoWayServerModel model;

    @Bean
    public TcpInboundGateway tcpInboundGateway() throws Exception {
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setClientMode(false);
        gateway.setConnectionFactory(factoryBean().getObject());
        gateway.setRequestChannelName(null);
        gateway.setReplyChannelName(null);
        return gateway;
    }

    @Bean
    public TcpConnectionFactoryFactoryBean factoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType("server");
        factoryBean.setConnectTimeout(model.getConnectTimeout() / 1000);
        factoryBean.setSoTimeout(model.getReadTimeout());
        factoryBean.setUsingNio(model.getNio());
        factoryBean.setSoKeepAlive(model.getKeepAlive());
        factoryBean.setDeserializer(null);
        factoryBean.setSerializer(null);

        TcpMessageMapper mapper = new TcpMessageMapper();
        factoryBean.setMapper(mapper);

        return factoryBean;
    }
}
