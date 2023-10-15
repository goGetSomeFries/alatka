package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.model.ChannelAdapterModel;
import org.springframework.http.HttpMethod;
import org.springframework.util.ClassUtils;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

public class HttpServerProperty extends ChannelAdapterModel {

    private Boolean enabled = true;
    @NotEmpty
    private List<String> paths;
    @NotEmpty
    private List<HttpMethod> methods;
    @NotNull
    private Class<?> bodyType;

    public List<String> getPaths() {
        return paths;
    }

    public void setPaths(List<String> paths) {
        this.paths = paths;
    }

    public List<HttpMethod> getMethods() {
        return methods;
    }

    public void setMethods(List<HttpMethod> methods) {
        this.methods = methods;
    }

    public Class<?> getBodyType() {
        return bodyType;
    }

    public void setBodyType(String bodyType) throws ClassNotFoundException {
        this.bodyType = ClassUtils.forName(bodyType, this.getClass().getClassLoader());
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

}
