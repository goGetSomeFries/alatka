package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractFieldDefinitionBuilder implements FieldDefinitionBuilder {

    @Override
    public void build() {
        FieldDefinitionContext context = FieldDefinitionContext.getInstance();
        this.getSources().stream().collect(Collectors.toMap(this::generateIdentity, source -> this.build(source)));
    }

    protected abstract <S extends FieldDefinition, T> List<S> build(T source);

    protected abstract <T> String generateIdentity(T source);

    protected abstract <T> List<T> getSources();

}
