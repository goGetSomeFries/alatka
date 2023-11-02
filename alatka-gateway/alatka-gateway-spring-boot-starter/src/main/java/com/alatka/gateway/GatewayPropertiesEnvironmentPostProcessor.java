package com.alatka.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;

/**
 * 构造gateway默认变量<br>
 * 文件路径：{@link GatewayPropertiesEnvironmentPostProcessor#GATEWAY_CONFIG_YML}
 *
 * @author ybliu
 */
public class GatewayPropertiesEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    private static final String GATEWAY_CONFIG_YML = "META-INF/gateway-config.yml";

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Resource resource = new ClassPathResource(GATEWAY_CONFIG_YML);
        if (resource.exists()) {
            YamlPropertySourceLoader loader = new YamlPropertySourceLoader();
            try {
                PropertySource<?> propertySource = loader.load(GATEWAY_CONFIG_YML, resource).get(0);
                environment.getPropertySources().addLast(propertySource);
            } catch (IOException e) {
                throw new IllegalStateException("Failed to load gateway properties from " + resource, e);
            }
        }

    }

    // TODO application.yml先后顺序
    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }
}
