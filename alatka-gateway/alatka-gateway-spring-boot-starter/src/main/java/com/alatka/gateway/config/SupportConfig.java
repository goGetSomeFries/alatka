package com.alatka.gateway.config;

import com.alatka.gateway.GatewayConstant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.scheduling.PollerMetadata;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author ybliu
 */
@Configuration
public class SupportConfig {

    @Value("${alatka.gateway.pollerMetadata.period}")
    private long period;

    @Value("${alatka.gateway.pollerMetadata.maxPerPoll}")
    private long maxPerPoll;

    @Value("${alatka.gateway.taskExecutor.corePoolSize}")
    private int corePoolSize;

    @Value("${alatka.gateway.taskExecutor.maxPoolSize}")
    private int maxPoolSize;

    @Value("${alatka.gateway.taskExecutor.queueCapacity}")
    private int queueCapacity;

    @Value("${alatka.gateway.taskExecutor.keepAliveSeconds}")
    private int keepAliveSeconds;

    @Value("${alatka.gateway.taskExecutor.threadNamePrefix}")
    private String threadNamePrefix;

    @Value("${alatka.gateway.taskScheduler.corePoolSize}")
    private int schedulerCorePoolSize;

    @Value("${alatka.gateway.taskScheduler.threadNamePrefix}")
    private String schedulerThreadNamePrefix;

    @Bean
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_POLLER_METADATA)
    public PollerMetadata pollerMetadata() {
        PollerMetadata pollerMetadata = new PollerMetadata();
        PeriodicTrigger trigger = new PeriodicTrigger(period);
        trigger.setFixedRate(true);
        pollerMetadata.setTrigger(trigger);
        pollerMetadata.setMaxMessagesPerPoll(maxPerPoll);
        pollerMetadata.setTaskExecutor(defaultTaskExecutor());
        return pollerMetadata;
    }

    @Bean
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_TASK_EXECUTOR)
    public ThreadPoolTaskExecutor defaultTaskExecutor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(corePoolSize);
        taskExecutor.setMaxPoolSize(maxPoolSize);
        taskExecutor.setQueueCapacity(queueCapacity);
        taskExecutor.setKeepAliveSeconds(keepAliveSeconds);
        taskExecutor.setThreadNamePrefix(threadNamePrefix);
        taskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return taskExecutor;
    }

    @Bean
    @ConditionalOnMissingBean(name = GatewayConstant.DEFAULT_TASK_SCHEDULER)
    public ThreadPoolTaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
        taskScheduler.setPoolSize(schedulerCorePoolSize);
        taskScheduler.setThreadNamePrefix(schedulerThreadNamePrefix);
        taskScheduler.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
        return taskScheduler;
    }
}
