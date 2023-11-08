package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.FieldDefinition;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ybliu
 */
public abstract class AbstractFieldDefinitionBuilder<T> implements FieldDefinitionBuilder {

    @Override
    public void build() {
        List<T> sources = this.getSources();
        Map<String, List<FieldDefinition>> groups = sources.stream()
                .filter(this::isTemplate)
                .collect(Collectors.toMap(this::buildGroupKey, this::doBuild));

        Map<String, List<FieldDefinition>> messages = sources.stream()
                .filter(source -> !this.isTemplate(source))
                .collect(Collectors.toMap(this::buildKey, source -> this.doBuild(source, groups)));

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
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

    private boolean isTemplate(T source) {
        Factors factors = this.buildFactors(source);
        return "template".equals(factors.code);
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
