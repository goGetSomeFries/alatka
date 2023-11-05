package com.alatka.gateway;

import com.alatka.gateway.property.GatewayProperty;
import com.alatka.support.tool.YamlUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.util.stream.Stream;

/**
 * 构造gateway路由信息<br>
 * 参数优先级：application.yml > gateway.yml > gateway-config.yml
 *
 * @author ybliu
 */
public class GatewayRouteEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    private static final String CONFIG_FILE_NAME_PREFIX = "gateway";
    private static final String[] CONFIG_FILE_NAME_SUFFIX = {".yml", ".yaml"};

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Resource resource = this.getConfigResource(environment);
        YamlPropertySourceLoader loader = new YamlPropertySourceLoader();
        try {
            PropertySource<?> propertySource = loader.load(resource.getFilename(), resource).get(0);
            environment.getPropertySources().addLast(propertySource);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load gateway route properties from " + resource, e);
        }

        GatewayProperty gatewayProperty = this.buildGatewayProperty(resource);
        GatewayPropertyHolder.setProperty(gatewayProperty);
    }

    /**
     * classpath路径下寻找网关流程配置文件<br>
     * 文件优先级：gateway-${profile}.yml > gateway-${profile}.yaml > gateway.yml > gateway.yaml
     *
     * @param environment {@link ConfigurableEnvironment}
     * @return 网关流程配置文件名称
     */
    private ClassPathResource getConfigResource(ConfigurableEnvironment environment) {
        return Stream
                .concat(Stream.of(environment.getActiveProfiles()), Stream.of(""))
                .flatMap(profile -> Stream.of(CONFIG_FILE_NAME_SUFFIX).map(
                        suffix -> CONFIG_FILE_NAME_PREFIX.concat("".equals(profile) ? "" : "-" + profile).concat(suffix)))
                .map(ClassPathResource::new)
                .filter(ClassPathResource::exists)
                .findFirst()
                .orElseThrow(() -> new FileSystemNotFoundException(CONFIG_FILE_NAME_PREFIX + "配置文件未找到"));
    }

    /**
     * 解析网关yml配置文件为对应实体对象
     *
     * @param resource 配置文件{@link Resource}
     * @return 网关yml配置文件对应实体对象
     */
    private GatewayProperty buildGatewayProperty(Resource resource) {
        try {
            return YamlUtil.getObject(resource.getFile(), GatewayProperty.PREFIX, GatewayProperty.class);
        } catch (IOException e) {
            throw new RuntimeException("解析gateway配置文件出错", e);
        }
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE - 1;
    }
}
