package com.alatka.framework.gateway.register.support;

import com.alatka.framework.gateway.property.PollerMetadataProperty;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.scheduling.PollerMetadata;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.support.PeriodicTrigger;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class PollerMetadataBeanDefinitionRegister extends BeanDefinitionRegister<PollerMetadataProperty> {

    private final Map<String, Function<PollerMetadataProperty, Trigger>> map = new HashMap<>();


    @Override
    protected BeanDefinitionBuilder doRegister(PollerMetadataProperty param) {
        return BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), PollerMetadata::new)
                .addPropertyReference("taskExecutor", param.getTaskExecutor())
                .addPropertyValue("maxMessagesPerPoll", param.getMaxMessagesPerPoll())
                .addPropertyValue("trigger", this.map.get(param.getTrigger()).apply(param));
    }

    @Override
    protected Class<PollerMetadata> beanClass() {
        return PollerMetadata.class;
    }

    @Override
    public void afterPropertiesSet() {
        super.afterPropertiesSet();
        map.put("periodic", param -> {
            PeriodicTrigger trigger = new PeriodicTrigger(param.getPeriod());
            trigger.setFixedRate(param.getFixedRate());
            trigger.setInitialDelay(param.getInitialDelay());
            return trigger;
        });
    }
}
