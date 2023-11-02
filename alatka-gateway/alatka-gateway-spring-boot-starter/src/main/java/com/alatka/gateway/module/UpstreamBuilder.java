package com.alatka.gateway.module;

public abstract class UpstreamBuilder<T> implements ModuleBuilder {

    public abstract void build(String routeId, T param, String outputChannel, String inputChannel);

}
