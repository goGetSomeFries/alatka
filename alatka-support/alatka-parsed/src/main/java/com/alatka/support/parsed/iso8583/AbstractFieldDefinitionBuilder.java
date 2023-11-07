package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class AbstractFieldDefinitionBuilder<T> implements FieldDefinitionBuilder {

    @Override
    public void build() {
        List<T> sources = this.getSources();
        Map<String, List<FieldDefinition>> groups = sources.stream()
                .filter(this::isGroup)
                .collect(Collectors.toMap(this::buildGroupKey, this::doBuild));

        Map<String, List<FieldDefinition>> messages = sources.stream()
                .filter(source -> !this.isGroup(source))
                .collect(Collectors.toMap(this::buildKey, source -> this.doBuild(source, groups)));

        FieldDefinitionContext context = FieldDefinitionContext.getInstance();
        context.setGroups(groups);
        context.setMessages(messages);
    }

    @Override
    public void refresh() {
        this.build();
    }

    private <S extends FieldDefinition> List<S> doBuild(T source, Map<String, List<S>> groups) {
        Map<S, S> map = groups.get(this.buildGroupKey(source))
                .stream().collect(Collectors.toMap(Function.identity(), Function.identity()));
        return this.doBuild(source).stream()
                .map(fieldDefinition -> map.getOrDefault(fieldDefinition, (S) fieldDefinition))
                .collect(Collectors.toList());
    }

    private String buildKey(T source) {
        Factors factors = this.buildFactors(source);
        return factors.type.concat(":").concat(factors.group).concat(":").concat(factors.code);
    }

    private String buildGroupKey(T source) {
        Factors factors = this.buildFactors(source);
        return factors.type.concat(":").concat(factors.group);
    }

    private boolean isGroup(T source) {
        Factors factors = this.buildFactors(source);
        return "group".equals(factors.code);
    }

    protected abstract Factors buildFactors(T source);

    protected abstract <S extends FieldDefinition> List<S> doBuild(T source);

    protected abstract List<T> getSources();

    protected class Factors {
        private String type;
        private String group;
        private String code;

        public Factors(String type, String group, String code) {
            this.group = group;
            this.code = code;
            this.type = type;
        }
    }
}
