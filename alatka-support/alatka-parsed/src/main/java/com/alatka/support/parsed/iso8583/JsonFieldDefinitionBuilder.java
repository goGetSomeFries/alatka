package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;

public class JsonFieldDefinitionBuilder extends AbstractFieldDefinitionBuilder {

    @Override
    protected <S extends FieldDefinition, T> List<S> build(T source) {
        return null;
    }

    @Override
    protected <T> String generateIdentity(T source) {
        return null;
    }

    @Override
    protected <T> List<T> getSources() {
        return null;
    }

    @Override
    protected <T> boolean test(T source) {
        return false;
    }
}
