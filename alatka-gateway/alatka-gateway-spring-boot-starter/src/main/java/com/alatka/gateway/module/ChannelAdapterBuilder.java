package com.alatka.gateway.module;

public interface ChannelAdapterBuilder<T> {

    void build(String routeId, T param, String outputChannel, String inputChannel);

    default String generatePrefix(String... params) {
        return String.join(".", params);
    }

}
