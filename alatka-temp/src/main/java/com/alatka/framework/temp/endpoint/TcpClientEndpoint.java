package com.alatka.framework.temp.endpoint;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;
import org.springframework.integration.ip.tcp.connection.AbstractClientConnectionFactory;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.ip.tcp.serializer.ByteArrayCrLfSerializer;
import org.springframework.integration.mapping.BytesMessageMapper;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;

import java.util.Map;

@Configuration
public class TcpClientEndpoint {

    @Bean
    public MessageChannel tcpOutboundRequestChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel tcpOutboundReplyChannel() {
        return new DirectChannel();
    }


    @Bean
    @ServiceActivator(inputChannel = "tcpOutboundRequestChannel")
    public TcpOutboundGateway tcpOutboundGateway() throws Exception {
        TcpOutboundGateway gateway = new TcpOutboundGateway();
        gateway.setConnectionFactory((AbstractClientConnectionFactory) tcpOutboundFactoryBean().getObject());
        gateway.setOutputChannel(tcpOutboundReplyChannel());
        return gateway;
    }

    @Bean
    public TcpConnectionFactoryFactoryBean tcpOutboundFactoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType("client");
        factoryBean.setHost("localhost");
        factoryBean.setPort(19999);
        factoryBean.setConnectTimeout(2);
        factoryBean.setSoTimeout(20000);
        factoryBean.setSingleUse(true);
//        factoryBean.setTaskExecutor(null);
        factoryBean.setDeserializer(new ByteArrayCrLfSerializer());
        factoryBean.setSerializer(new ByteArrayCrLfSerializer());

        TcpMessageMapper mapper = new TcpMessageMapper();
        mapper.setBytesMessageMapper(new BytesMessageMapper() {
            @Override
            public Message<?> toMessage(byte[] bytes, Map<String, Object> headers) {
                return MessageBuilder.withPayload(bytes).build();
            }

            @Override
            public byte[] fromMessage(Message<?> message) {
                return (byte[]) message.getPayload();
            }
        });
        factoryBean.setMapper(mapper);
        return factoryBean;
    }
}
