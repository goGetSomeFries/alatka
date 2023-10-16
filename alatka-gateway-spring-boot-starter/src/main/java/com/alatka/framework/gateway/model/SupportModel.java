package com.alatka.framework.gateway.model;

import javax.validation.constraints.NotBlank;

public class SupportModel {

    @NotBlank
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

}
