package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.TaskExecutorModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

public class TaskExecutorBeanDefinitionRegister extends BeanDefinitionRegister<TaskExecutorModel> {

    public TaskExecutorBeanDefinitionRegister() {
        super();
    }

    public TaskExecutorBeanDefinitionRegister(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected BeanDefinitionBuilder doRegister(TaskExecutorModel param) {
        return BeanDefinitionBuilder
                .genericBeanDefinition(ThreadPoolTaskExecutor.class, ThreadPoolTaskExecutor::new)
                .addPropertyValue("corePoolSize", param.getCorePoolSize())
                .addPropertyValue("maxPoolSize", param.getMaxPoolSize())
                .addPropertyValue("queueCapacity", param.getQueueCapacity())
                .addPropertyValue("keepAliveSeconds", param.getKeepAliveSeconds())
                .addPropertyValue("threadNamePrefix", param.getThreadNamePrefix());
    }

    @Override
    protected String beanName() {
        return "taskExecutor";
    }
}
