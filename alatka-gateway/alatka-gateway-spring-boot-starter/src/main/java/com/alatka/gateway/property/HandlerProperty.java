package com.alatka.gateway.property;

import com.alatka.gateway.component.handler.PassThroughBeanDefinitionRegister;
import com.alatka.gateway.model.MessageHandlerModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.validation.constraints.NotBlank;
import java.util.Map;

public class HandlerProperty extends MessageHandlerModel {

    public static final HandlerProperty DEFAULT;

    static {
        HandlerProperty property = new HandlerProperty();
        property.setName(PassThroughBeanDefinitionRegister.ALIAS_NAME);
        property.setType(Type.DEFAULT);
        DEFAULT = property;
    }

    public enum Type {
        DEFAULT, BYPASS
    }

    @NotBlank
    private String name;
    @JsonIgnore
    private Type type;
    private Map<String, String> params;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
