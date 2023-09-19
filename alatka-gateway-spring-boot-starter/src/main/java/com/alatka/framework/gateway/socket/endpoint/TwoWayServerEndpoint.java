package com.alatka.framework.gateway.socket.endpoint;

import com.alatka.framework.gateway.socket.model.TwoWayServerModel;
import org.springframework.context.annotation.Bean;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;

//@Configuration
//@ConditionalOnProperty(value = "alatka.upstream.socket.enabled", havingValue = "true", matchIfMissing = false)
//@EnableConfigurationProperties({DefaultConfigModel.class, TwoWayServerModel.class})
public class TwoWayServerEndpoint {

    @Bean
    public TcpInboundGateway tcpInboundGateway(TcpConnectionFactoryFactoryBean factoryBean) throws Exception {
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setClientMode(false);
        gateway.setConnectionFactory(factoryBean.getObject());
        gateway.setRequestChannelName(null);
        gateway.setReplyChannelName(null);
        return gateway;
    }

    @Bean
    public TcpConnectionFactoryFactoryBean factoryBean(TwoWayServerModel model,
                                                       TcpMessageMapper mapper) {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType("server");
        factoryBean.setPort(model.getPort());
        factoryBean.setConnectTimeout(model.getConnectTimeout() / 1000);
        factoryBean.setSoTimeout(model.getReadTimeout());
        factoryBean.setUsingNio(model.getNio());
        factoryBean.setSoKeepAlive(model.getKeepAlive());
        factoryBean.setDeserializer(null);
        factoryBean.setSerializer(null);

        factoryBean.setMapper(mapper);

        return factoryBean;
    }

    @Bean
    public TcpMessageMapper tcpMessageMapper() {
        TcpMessageMapper mapper = new TcpMessageMapper();
        mapper.setBytesMessageMapper(null);
        return mapper;
    }

}
