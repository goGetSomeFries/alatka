package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class AbstractFieldDefinitionBuilder implements FieldDefinitionBuilder {

    @Override
    public void build() {
        FieldDefinitionContext context = FieldDefinitionContext.getInstance();
        Map<String, List<FieldDefinition>> templates = this.getSources().stream()
                .filter(this::test)
                .collect(Collectors.toMap(this::generateIdentity, this::build));
        context.setTemplates(templates);
        Map<String, List<FieldDefinition>> map = this.getSources().stream()
                .filter(source -> !this.test(source))
                .collect(Collectors.toMap(this::generateIdentity, this::build));
    }

    protected abstract <S extends FieldDefinition, T> List<S> build(T source);

    protected abstract <T> String generateIdentity(T source);

    protected abstract <T> List<T> getSources();

    protected abstract <T> boolean test(T source);

}
