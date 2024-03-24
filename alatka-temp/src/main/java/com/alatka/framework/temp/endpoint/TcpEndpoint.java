package com.alatka.framework.temp.endpoint;

import com.alibaba.druid.filter.config.ConfigTools;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.Transformer;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.ip.tcp.serializer.ByteArrayCrLfSerializer;
import org.springframework.integration.mapping.BytesMessageMapper;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@Configuration
public class TcpEndpoint {
    public static void main(String[] args) throws Exception {
        ConfigTools.main(new String[]{"efinoM_321"});
    }

    @Bean
    public TcpInboundGateway tcpInboundGateway() throws Exception {
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setClientMode(false);
        gateway.setConnectionFactory(factoryBean().getObject());
        gateway.setRequestChannelName("requestChannel");
        gateway.setReplyChannelName("replyChannel");
        return gateway;
    }

    @Bean
    public TcpConnectionFactoryFactoryBean factoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType("server");
        factoryBean.setPort(9999);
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

    @Bean
    public MessageChannel requestChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel replyChannel() {
        return new DirectChannel();
    }

    @Transformer(inputChannel = "requestChannel", outputChannel = "replyChannel")
    public byte[] transformer(byte[] payload) throws InterruptedException {
        System.out.println(new String(payload));
        Thread.sleep(100L);
        return "OK".getBytes(StandardCharsets.UTF_8);
    }

}
