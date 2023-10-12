package com.alatka.framework.gateway.property;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import org.springframework.http.HttpMethod;
import org.springframework.util.ClassUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class HttpClientProperty extends MessageHandlerModel {

    private Boolean enabled = true;
    @NotBlank
    private String uri;
    @NotNull
    private HttpMethod httpMethod;
    @NotNull
    private Class<?> bodyType;

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public HttpMethod getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(HttpMethod httpMethod) {
        this.httpMethod = httpMethod;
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
