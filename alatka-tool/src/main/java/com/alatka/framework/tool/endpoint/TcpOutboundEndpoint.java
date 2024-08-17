package com.alatka.framework.tool.endpoint;

import com.alatka.framework.tool.config.PollerMetadataProperty;
import com.alatka.framework.tool.config.TaskExecutorProperty;
import com.alatka.framework.tool.config.TcpOutboundProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.InboundChannelAdapter;
import org.springframework.integration.annotation.Poller;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;
import org.springframework.integration.ip.tcp.TcpSendingMessageHandler;
import org.springframework.integration.ip.tcp.connection.AbstractClientConnectionFactory;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.ip.tcp.serializer.ByteArrayCrLfSerializer;
import org.springframework.integration.mapping.BytesMessageMapper;
import org.springframework.integration.scheduling.PollerMetadata;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.util.Map;

@Configuration
@ConditionalOnProperty(prefix = TcpOutboundProperty.PREFIX, name = "enabled", havingValue = "true")
public class TcpOutboundEndpoint {

    @Autowired
    private TcpOutboundProperty tcpOutboundProperty;

    @InboundChannelAdapter(channel = "tcpOutboundRequestChannel", poller = @Poller("tcpOutboundPollerMetadata"))
    public Object productMessage() {
        return "testing";
    }

    @Bean
    public MessageChannel tcpOutboundRequestChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel tcpOutboundReplyChannel() {
        return new DirectChannel();
    }


    @ConditionalOnProperty(prefix = TcpOutboundProperty.PREFIX, name = "simplex", havingValue = "false")
    @Bean
    @ServiceActivator(inputChannel = "tcpOutboundRequestChannel")
    public TcpOutboundGateway tcpOutboundGateway() throws Exception {
        TcpOutboundGateway gateway = new TcpOutboundGateway();
        gateway.setConnectionFactory((AbstractClientConnectionFactory) tcpOutboundFactoryBean().getObject());
        gateway.setOutputChannel(tcpOutboundReplyChannel());
        return gateway;
    }

    @ConditionalOnProperty(prefix = TcpOutboundProperty.PREFIX, name = "simplex", havingValue = "true")
    @Bean
    @ServiceActivator(inputChannel = "tcpOutboundRequestChannel")
    public TcpSendingMessageHandler tcpSendingMessageHandler() throws Exception {
        TcpSendingMessageHandler handler = new TcpSendingMessageHandler();
        handler.setConnectionFactory(tcpOutboundFactoryBean().getObject());
        handler.setClientMode(tcpOutboundProperty.isClientMode());
        return handler;
    }

    @Bean
    public TcpConnectionFactoryFactoryBean tcpOutboundFactoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType(tcpOutboundProperty.isClientMode() ? "client" : "server");
        factoryBean.setHost(tcpOutboundProperty.getHost());
        factoryBean.setPort(tcpOutboundProperty.getPort());
        factoryBean.setConnectTimeout(tcpOutboundProperty.getConnectionTimeout() / 1000);
        factoryBean.setSoTimeout(tcpOutboundProperty.getSoTimeout());
        factoryBean.setSingleUse(tcpOutboundProperty.isSingleUse());
        factoryBean.setTaskExecutor(this.tcpOutboundTaskExecutor());
        factoryBean.setDeserializer(new ByteArrayCrLfSerializer());
        factoryBean.setSerializer(new ByteArrayCrLfSerializer());

        TcpMessageMapper mapper = new TcpMessageMapper();
/*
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
*/
        factoryBean.setMapper(mapper);
        return factoryBean;
    }

    @Bean
    public PollerMetadata tcpOutboundPollerMetadata() {
        PollerMetadataProperty property = this.tcpOutboundProperty.getPollerMetadata();
        PollerMetadata pollerMetadata = new PollerMetadata();
        pollerMetadata.setTaskExecutor(this.tcpOutboundTaskExecutor());
        pollerMetadata.setMaxMessagesPerPoll(property.getMaxMessagesPerPoll());

        PeriodicTrigger trigger = new PeriodicTrigger(property.getTrigger().getPeriod());
        trigger.setFixedRate(property.getTrigger().isFixedRate());
        trigger.setInitialDelay(property.getTrigger().getInitialDelay());
        pollerMetadata.setTrigger(trigger);
        return pollerMetadata;
    }

    @Bean
    public ThreadPoolTaskExecutor tcpOutboundTaskExecutor() {
        TaskExecutorProperty property = this.tcpOutboundProperty.getTaskExecutor();

        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(property.getCorePoolSize());
        taskExecutor.setMaxPoolSize(property.getMaxPoolSize());
        taskExecutor.setQueueCapacity(property.getQueueCapacity());
        taskExecutor.setKeepAliveSeconds(property.getKeepAliveSeconds());
        taskExecutor.setThreadNamePrefix(property.getThreadNamePrefix());
        return taskExecutor;
    }
}
