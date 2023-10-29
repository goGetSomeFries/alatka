package com.alatka.gateway.module;

import com.alatka.gateway.component.BeanDefinitionRegister;
import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.model.SupportModel;

import java.util.List;

public abstract class DefinitionBuilder<T extends SupportModel> implements ModuleBuilder {

    public void build(List<T> list) {
        if (list != null) {
            list.forEach(this::build);
        }
    }

    public void build(T property) {
        BeanDefinitionRegisterUtil.registerSupport(this.registerClass(), property, property.getId(), true);
    }

    protected abstract <C extends BeanDefinitionRegister<T>> Class<C> registerClass();
}
