package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.register.channel.DirectChannelBeanDefinitionRegister;

public class ChannelProperty {

    public static final ChannelProperty DEFAULT;

    static {
        ChannelProperty property = new ChannelProperty();
        property.setName(DirectChannelBeanDefinitionRegister.ALIAS_NAME);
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
