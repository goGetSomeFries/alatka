package com.alatka.gateway.config;

import com.alatka.gateway.GatewayConstant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.handler.LoggingHandler;
import org.springframework.integration.scheduling.PollerMetadata;
import org.springframework.messaging.MessageChannel;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author ybliu
 */
@Configuration
public class DefaultConfig {

    @Bean(GatewayConstant.DEFAULT_POLLER_METADATA)
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_POLLER_METADATA)
    public PollerMetadata pollerMetadata(
            @Value("${alatka.gateway.pollerMetadata.period}") long period,
            @Value("${alatka.gateway.pollerMetadata.maxPerPoll}") long maxPerPoll) {
        PollerMetadata pollerMetadata = new PollerMetadata();
        PeriodicTrigger trigger = new PeriodicTrigger(period);
        trigger.setFixedRate(true);
        pollerMetadata.setTrigger(trigger);
        pollerMetadata.setMaxMessagesPerPoll(maxPerPoll);
        pollerMetadata.setTaskExecutor(taskExecutor(null, null, null, null, null));
        return pollerMetadata;
    }

    @Bean(GatewayConstant.DEFAULT_TASK_EXECUTOR)
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_TASK_EXECUTOR)
    public ThreadPoolTaskExecutor taskExecutor(
            @Value("${alatka.gateway.taskExecutor.corePoolSize}") Integer corePoolSize,
            @Value("${alatka.gateway.taskExecutor.maxPoolSize}") Integer maxPoolSize,
            @Value("${alatka.gateway.taskExecutor.queueCapacity}") Integer queueCapacity,
            @Value("${alatka.gateway.taskExecutor.keepAliveSeconds}") Integer keepAliveSeconds,
            @Value("${alatka.gateway.taskExecutor.threadNamePrefix}") String threadNamePrefix) {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(corePoolSize);
        taskExecutor.setMaxPoolSize(maxPoolSize);
        taskExecutor.setQueueCapacity(queueCapacity);
        taskExecutor.setKeepAliveSeconds(keepAliveSeconds);
        taskExecutor.setThreadNamePrefix(threadNamePrefix);
        taskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return taskExecutor;
    }

    @Bean(GatewayConstant.DEFAULT_TASK_SCHEDULER)
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_TASK_SCHEDULER)
    public ThreadPoolTaskScheduler taskScheduler(
            @Value("${alatka.gateway.taskScheduler.corePoolSize}") int schedulerCorePoolSize,
            @Value("${alatka.gateway.taskScheduler.threadNamePrefix}") String schedulerThreadNamePrefix) {
        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
        taskScheduler.setPoolSize(schedulerCorePoolSize);
        taskScheduler.setThreadNamePrefix(schedulerThreadNamePrefix);
        taskScheduler.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
        return taskScheduler;
    }

    @Bean(GatewayConstant.DEFAULT_LOGGER_INFO_CHANNEL)
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_LOGGER_INFO_CHANNEL)
    public MessageChannel infoChannel() {
        return new DirectChannel();
    }

    @Bean(GatewayConstant.DEFAULT_LOGGER_INFO)
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_LOGGER_INFO)
    @ServiceActivator(inputChannel = GatewayConstant.DEFAULT_LOGGER_INFO_CHANNEL)
    public LoggingHandler infoLoggingHandler(
            @Value("${alatka.gateway.logger.info}") String expression) {
        LoggingHandler handler = new LoggingHandler(LoggingHandler.Level.INFO);
        handler.setLogExpressionString(expression);
        return handler;
    }
}
