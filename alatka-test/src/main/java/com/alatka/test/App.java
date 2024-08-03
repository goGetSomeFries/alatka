package com.alatka.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.integration.graph.Graph;
import org.springframework.integration.graph.IntegrationGraphServer;
import org.springframework.integration.http.config.EnableIntegrationGraphController;

/**
 * Hello world!
 */
@SpringBootApplication
//@EnableIntegrationGraphController
public class App {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(App.class, args);
//        IntegrationGraphServer graphServer = run.getBean(IntegrationGraphServer.class);
//        Graph graph = graphServer.getGraph();
//        System.out.println(JsonUtil.objectToJson(graph));
    }
}
