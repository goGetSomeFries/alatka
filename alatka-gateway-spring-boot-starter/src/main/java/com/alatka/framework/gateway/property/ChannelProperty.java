package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.register.channel.DirectChannelBeanDefinitionRegister;
import org.springframework.util.ClassUtils;

import java.util.List;
import java.util.stream.Collectors;

public class ChannelProperty {

    public static final ChannelProperty DEFAULT;

    static {
        ChannelProperty property = new ChannelProperty();
        property.setName(DirectChannelBeanDefinitionRegister.ALIAS_NAME);
        DEFAULT = property;
    }

    private String name;
    private List<Class<?>> types;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Class<?>> getTypes() {
        return types;
    }

    public void setTypes(List<String> types) {
        this.types = types.stream().map(type -> {
            try {
                return ClassUtils.forName(type, this.getClass().getClassLoader());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList());
    }
}
