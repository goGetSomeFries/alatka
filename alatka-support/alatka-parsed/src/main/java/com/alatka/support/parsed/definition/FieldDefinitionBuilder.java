package com.alatka.support.parsed.definition;

public interface FieldDefinitionBuilder {

    /**
     * 构建
     */
    void build();

    /**
     * 动态刷新配置
     */
    void refresh();
}
