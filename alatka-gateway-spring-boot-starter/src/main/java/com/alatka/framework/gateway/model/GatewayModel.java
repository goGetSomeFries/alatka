package com.alatka.framework.gateway.model;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(GatewayModel.PREFIX)
public class GatewayModel {

    public static final String PREFIX = "alatka.gateway";

    private List<RouteModel> routes;
    private CommonModel common;

    public List<RouteModel> getRoutes() {
        return routes;
    }

    public void setRoutes(List<RouteModel> routes) {
        this.routes = routes;
    }

    public CommonModel getCommon() {
        return common;
    }

    public void setCommon(CommonModel common) {
        this.common = common;
    }
}
