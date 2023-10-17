package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import com.alatka.framework.gateway.register.handler.PassThroughBeanDefinitionRegister;

import javax.validation.constraints.NotBlank;
import java.util.Map;

public class HandlerProperty extends MessageHandlerModel {

    public static final HandlerProperty DEFAULT;

    static {
        HandlerProperty property = new HandlerProperty();
        property.setName(PassThroughBeanDefinitionRegister.ALIAS_NAME);
        DEFAULT = property;
    }

    @NotBlank
    private String name;
    private Map<String, String> params;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
