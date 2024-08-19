package com.alatka.framework.tool.endpoint;

import com.alatka.framework.tool.config.PollerMetadataProperty;
import com.alatka.framework.tool.config.TaskExecutorProperty;
import com.alatka.framework.tool.config.TcpInboundProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.Transformer;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.channel.NullChannel;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.TcpReceivingChannelAdapter;
import org.springframework.integration.ip.tcp.connection.TcpMessageMapper;
import org.springframework.integration.ip.tcp.serializer.ByteArrayCrLfSerializer;
import org.springframework.integration.scheduling.PollerMetadata;
import org.springframework.messaging.MessageChannel;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.nio.charset.StandardCharsets;

@Configuration
@ConditionalOnProperty(prefix = TcpInboundProperty.PREFIX, name = "enabled", havingValue = "true")
public class TcpInboundEndpoint {

    @Autowired
    private TcpInboundProperty tcpInboundProperty;

    @Bean
    @ConditionalOnProperty(prefix = TcpInboundProperty.PREFIX, name = "simplex", havingValue = "false")
    public TcpInboundGateway tcpInboundGateway() throws Exception {
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setClientMode(tcpInboundProperty.isClientMode());
        gateway.setConnectionFactory(tcpInboundFactoryBean().getObject());
        gateway.setRequestChannel(this.tcpInboundRequestChannel());
        gateway.setReplyChannel(this.tcpInboundReplyChannel(null));
        return gateway;
    }

    @Bean
    @ConditionalOnProperty(prefix = TcpInboundProperty.PREFIX, name = "simplex", havingValue = "true")
    public TcpReceivingChannelAdapter tcpReceivingChannelAdapter() throws Exception {
        TcpReceivingChannelAdapter adapter = new TcpReceivingChannelAdapter();
        adapter.setConnectionFactory(tcpInboundFactoryBean().getObject());
        adapter.setClientMode(tcpInboundProperty.isClientMode());
        adapter.setOutputChannel(this.tcpInboundRequestChannel());
        return adapter;
    }

    @Bean
    public MessageChannel tcpInboundRequestChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel tcpInboundReplyChannel(@Value("${" + TcpInboundProperty.PREFIX + ".simplex}") Boolean simplex) {
        return simplex ? new NullChannel() : new DirectChannel();
    }

    @Transformer(inputChannel = "tcpInboundRequestChannel", outputChannel = "tcpInboundReplyChannel")
    public byte[] transformer(byte[] payload) throws InterruptedException {
        System.out.println(new String(payload));
        Thread.sleep(100L);
        return "OK".getBytes(StandardCharsets.UTF_8);
    }

    @Bean
    public TcpConnectionFactoryFactoryBean tcpInboundFactoryBean() {
        TcpConnectionFactoryFactoryBean factoryBean = new TcpConnectionFactoryFactoryBean();
        factoryBean.setType(tcpInboundProperty.isClientMode() ? "client" : "server");
//        factoryBean.setHost(tcpInboundProperty.getHost());
        factoryBean.setPort(tcpInboundProperty.getPort());
        factoryBean.setConnectTimeout(tcpInboundProperty.getConnectionTimeout() / 1000);
        factoryBean.setSoTimeout(tcpInboundProperty.getSoTimeout());
        factoryBean.setSingleUse(tcpInboundProperty.isSingleUse());
        factoryBean.setTaskExecutor(this.tcpInboundTaskExecutor());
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
    public PollerMetadata tcpInboundPollerMetadata() {
        PollerMetadataProperty property = this.tcpInboundProperty.getPollerMetadata();
        PollerMetadata pollerMetadata = new PollerMetadata();
        pollerMetadata.setTaskExecutor(this.tcpInboundTaskExecutor());
        pollerMetadata.setMaxMessagesPerPoll(property.getMaxMessagesPerPoll());

        PeriodicTrigger trigger = new PeriodicTrigger(property.getTrigger().getPeriod());
        trigger.setFixedRate(property.getTrigger().isFixedRate());
        trigger.setInitialDelay(property.getTrigger().getInitialDelay());
        pollerMetadata.setTrigger(trigger);
        return pollerMetadata;
    }

    @Bean
    public ThreadPoolTaskExecutor tcpInboundTaskExecutor() {
        TaskExecutorProperty property = this.tcpInboundProperty.getTaskExecutor();

        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(property.getCorePoolSize());
        taskExecutor.setMaxPoolSize(property.getMaxPoolSize());
        taskExecutor.setQueueCapacity(property.getQueueCapacity());
        taskExecutor.setKeepAliveSeconds(property.getKeepAliveSeconds());
        taskExecutor.setThreadNamePrefix(property.getThreadNamePrefix());
        return taskExecutor;
    }
}
