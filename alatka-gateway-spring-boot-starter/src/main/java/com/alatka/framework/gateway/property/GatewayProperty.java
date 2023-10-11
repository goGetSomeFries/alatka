package com.alatka.framework.gateway.property;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(GatewayProperty.PREFIX)
public class GatewayProperty {

    public static final String PREFIX = "alatka.gateway";

    private List<RouteProperty> routes;
    private DefinitionProperty definition;

    public List<RouteProperty> getRoutes() {
        return routes;
    }

    public void setRoutes(List<RouteProperty> routes) {
        this.routes = routes;
    }

    public DefinitionProperty getDefinition() {
        return definition;
    }

    public void setDefinition(DefinitionProperty definition) {
        this.definition = definition;
    }
}
