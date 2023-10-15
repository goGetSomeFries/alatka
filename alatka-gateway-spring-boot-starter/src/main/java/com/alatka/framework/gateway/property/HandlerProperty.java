package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import com.alatka.framework.gateway.register.handler.PassThroughBeanDefinitionRegister;

public class HandlerProperty extends MessageHandlerModel {

    public static final HandlerProperty DEFAULT;

    static {
        HandlerProperty property = new HandlerProperty();
        property.setName(PassThroughBeanDefinitionRegister.ALIAS_NAME);
        DEFAULT = property;
    }

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
