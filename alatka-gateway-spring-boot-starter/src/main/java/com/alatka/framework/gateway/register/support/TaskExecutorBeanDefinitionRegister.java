package com.alatka.framework.gateway.register.support;

import com.alatka.framework.gateway.property.TaskExecutorProperty;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 线程池BeanDefinition注册器
 *
 * @author ybliu
 */
public class TaskExecutorBeanDefinitionRegister extends BeanDefinitionRegister<TaskExecutorProperty> {

    public TaskExecutorBeanDefinitionRegister() {
        super();
    }

    public TaskExecutorBeanDefinitionRegister(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected BeanDefinitionBuilder doRegister(TaskExecutorProperty param) {
        return BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), ThreadPoolTaskExecutor::new)
                .addPropertyValue("corePoolSize", param.getCorePoolSize())
                .addPropertyValue("maxPoolSize", param.getMaxPoolSize())
                .addPropertyValue("queueCapacity", param.getQueueCapacity())
                .addPropertyValue("keepAliveSeconds", param.getKeepAliveSeconds())
                .addPropertyValue("threadNamePrefix", param.getThreadNamePrefix());
    }

    @Override
    protected Class<ThreadPoolTaskExecutor> beanClass() {
        return ThreadPoolTaskExecutor.class;
    }
}
