package com.alatka.gateway.module;

import java.util.List;

public interface DefinitionBuilder<T> {

    default void build(List<T> list) {
        if (list != null) {
            list.forEach(this::build);
        }
    }

    void build(T param);
}
