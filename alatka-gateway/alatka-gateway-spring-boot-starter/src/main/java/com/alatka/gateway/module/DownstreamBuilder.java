package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.model.ConsumerEndpointModel;

public abstract class DownstreamBuilder<T> implements ModuleBuilder {

    protected abstract String buildHandler(String prefix, T param, String outputChannel);

    protected abstract String buildPrefix(String routeId, String identity);

    public void build(String routeId, String identity, T param, String outputChannel, String inputChannel, String pollerMetadata, String taskScheduler) {
        String prefix = this.buildPrefix(routeId, identity);
        String handlerName = this.buildHandler(prefix, param, outputChannel);
        if (handlerName != null) {
            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            if (pollerMetadata != null) {
                model.setPollerMetadata(pollerMetadata);
            }
            if (taskScheduler != null) {
                model.setTaskScheduler(taskScheduler);
            }
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }
    }

}
