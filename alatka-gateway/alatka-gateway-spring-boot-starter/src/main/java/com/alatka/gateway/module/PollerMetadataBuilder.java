package com.alatka.gateway.module;

import com.alatka.gateway.component.support.PollerMetadataBeanDefinitionRegister;
import com.alatka.gateway.property.PollerMetadataProperty;

public class PollerMetadataBuilder extends DefinitionBuilder<PollerMetadataProperty> {

    public static PollerMetadataBuilder INSTANCE = new PollerMetadataBuilder();

    @Override
    protected Class<PollerMetadataBeanDefinitionRegister> registerClass() {
        return PollerMetadataBeanDefinitionRegister.class;
    }

}
