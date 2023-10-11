package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import com.alatka.framework.gateway.register.handler.PassThroughBeanDefinitionRegister;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class HandlerProperty extends MessageHandlerModel {

    public static final HandlerProperty DEFAULT;

    private String name;

    static {
        // TODO
        DEFAULT = new HandlerProperty();
        DEFAULT.setName(PassThroughBeanDefinitionRegister.ALIAS_NAME);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
