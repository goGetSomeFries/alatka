package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class AbstractFieldDefinitionBuilder<T> implements FieldDefinitionBuilder {

    @Override
    public void build() {
        Map<String, List<FieldDefinition>> templates = this.getSources().stream()
                .filter(this::isTemplate)
                .collect(Collectors.toMap(this::generateIdentity, this::build));
        Map<String, List<FieldDefinition>> map = this.getSources().stream()
                .filter(source -> !this.isTemplate(source))
                .collect(Collectors.toMap(this::generateIdentity, source -> this.build(source, templates)));

        FieldDefinitionContext context = FieldDefinitionContext.getInstance();
        context.setTemplates(templates);
    }

    @Override
    public void refresh() {
        this.build();
    }

    private <S extends FieldDefinition> List<S> build(T source, Map<String, List<S>> templates) {
        Map<S, S> map = templates.get(this.generateIdentity(source))
                .stream().collect(Collectors.toMap(Function.identity(), Function.identity()));
        return this.build(source).stream()
                .map(fieldDefinition -> map.getOrDefault(fieldDefinition, (S) fieldDefinition))
                .collect(Collectors.toList());
    }

    protected abstract <S extends FieldDefinition> List<S> build(T source);

    protected abstract String generateIdentity(T source);

    protected abstract List<T> getSources();

    protected abstract boolean isTemplate(T source);

}
