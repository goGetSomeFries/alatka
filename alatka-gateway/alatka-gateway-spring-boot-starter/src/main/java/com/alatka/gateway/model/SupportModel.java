package com.alatka.gateway.model;

import javax.validation.constraints.NotBlank;

/**
 * @author ybliu
 */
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
