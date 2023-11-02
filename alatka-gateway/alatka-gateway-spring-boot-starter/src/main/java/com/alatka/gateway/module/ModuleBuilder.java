package com.alatka.gateway.module;

public interface ModuleBuilder {

    default String generatePrefix(String... params) {
        return String.join(".", params);
    }
}
