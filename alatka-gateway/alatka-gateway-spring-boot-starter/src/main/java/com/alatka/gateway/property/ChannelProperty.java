package com.alatka.gateway.property;

import com.alatka.gateway.component.channel.DirectChannelBeanDefinitionRegister;
import com.alatka.gateway.component.channel.PollableChannelBeanDefinitionRegister;
import com.alatka.gateway.component.channel.SubscribableChannelBeanDefinitionRegister;
import org.springframework.util.ClassUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChannelProperty {

    public static final ChannelProperty DEFAULT;

    static {
        ChannelProperty property = new ChannelProperty();
        property.setName(DirectChannelBeanDefinitionRegister.ALIAS_NAME);
        DEFAULT = property;
    }

    private String name;
    private Map<String, String> params = new HashMap<>(0);
    private List<Class<?>> classes;

    public enum ChannelType {
        POLLABLE(PollableChannelBeanDefinitionRegister.ALIAS_PREFIX),
        SUBSCRIBABLE(SubscribableChannelBeanDefinitionRegister.ALIAS_PREFIX);

        private final String aliasPrefix;

        ChannelType(String aliasPrefix) {
            this.aliasPrefix = aliasPrefix;
        }

    }

    public ChannelType type() {
        return Arrays.stream(ChannelType.values())
                .filter(type -> this.name.startsWith(type.aliasPrefix))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("name : " + name + " 无对应ChannelType实例"));
    }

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

    public List<Class<?>> getClasses() {
        return classes;
    }

    public void setClasses(List<String> classes) {
        this.classes = classes.stream().map(type -> {
            try {
                return ClassUtils.forName(type, this.getClass().getClassLoader());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList());
    }
}
