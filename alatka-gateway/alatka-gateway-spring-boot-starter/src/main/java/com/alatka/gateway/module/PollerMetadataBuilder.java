package com.alatka.gateway.module;

import com.alatka.gateway.property.PollerMetadataProperty;
import com.alatka.gateway.register.BeanDefinitionRegisterUtil;
import com.alatka.gateway.register.support.PollerMetadataBeanDefinitionRegister;

public class PollerMetadataBuilder implements DefinitionBuilder<PollerMetadataProperty> {

    public static DefinitionBuilder INSTANCE = new PollerMetadataBuilder();

    @Override
    public void build(PollerMetadataProperty property) {
        BeanDefinitionRegisterUtil
                .registerSupport(PollerMetadataBeanDefinitionRegister.class, property, property.getId(), true);
    }
}
