package com.alatka.framework.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties("alatka.gateway")
public class TcpTwoWayModel {

    private List<RouteDefinition> routes;

    public List<RouteDefinition> getRoutes() {
        return routes;
    }

    public void setRoutes(List<RouteDefinition> routes) {
        this.routes = routes;
    }

    public static class RouteDefinition {

        private String id;
        private Upstream upstream;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Upstream getUpstream() {
            return upstream;
        }

        public void setUpstream(Upstream upstream) {
            this.upstream = upstream;
        }
    }

    public static class Upstream {

    }

}
