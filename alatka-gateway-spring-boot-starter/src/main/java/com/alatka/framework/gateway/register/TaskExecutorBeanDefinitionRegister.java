package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.TaskExecutorModel;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

public class TaskExecutorBeanDefinitionRegister extends BeanDefinitionRegister<TaskExecutorModel> {

    @Override
    protected BeanDefinition doRegister(TaskExecutorModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(ThreadPoolTaskExecutor.class, ThreadPoolTaskExecutor::new)
                .addPropertyValue("corePoolSize", param.getCorePoolSize())
                .addPropertyValue("maxPoolSize", param.getMaxPoolSize())
                .addPropertyValue("queueCapacity", param.getQueueCapacity())
                .addPropertyValue("keepAliveSeconds", param.getKeepAliveSeconds())
                .addPropertyValue("threadNamePrefix", param.getThreadNamePrefix());
        return builder.getBeanDefinition();
    }

    @Override
    protected String beanName() {
        return "taskExecutor";
    }
}
