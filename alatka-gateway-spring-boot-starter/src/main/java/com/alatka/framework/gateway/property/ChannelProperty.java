package com.alatka.framework.gateway.property;

public class ChannelProperty {

    private String name;

    public static final ChannelProperty DEFAULT;

    static {
        // TODO
        DEFAULT = new ChannelProperty();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
