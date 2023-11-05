package com.alatka.gateway;

import com.alatka.gateway.property.GatewayProperty;

/**
 * {@link GatewayProperty}容器
 */
public class GatewayPropertyHolder {

    private static GatewayProperty property;

    private GatewayPropertyHolder() {
    }

    public static GatewayProperty getProperty() {
        if (property == null) {
            throw new NullPointerException("GatewayProperty is null");
        }
        return property;
    }

    public static void setProperty(GatewayProperty property) {
        GatewayPropertyHolder.property = property;
    }
}
