package com.alatka.support.parsed.context;

import com.alatka.support.parsed.annotation.MessageMeta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 报文/报文域定义Context
 *
 * @author ybliu
 */
public class MessageDefinitionContext {

    private final Map<String, MessageDefinition> messageDefinitionMap = new HashMap<>();

    private final Map<MessageDefinition, List<FieldDefinition>> fieldDefinitionsMap = new HashMap<>();

    private MessageDefinitionContext() {
    }

    public void messageDefinition(String key, MessageDefinition definition) {
        this.messageDefinitionMap.put(key, definition);
    }

    public MessageDefinition messageDefinition(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(MessageMeta.class)) {
            throw new RuntimeException("class: '" + clazz + "' is not annotation by 'MessageMeta'");
        }
        MessageMeta annotation = clazz.getAnnotation(MessageMeta.class);
        MessageDefinition definition = new MessageDefinition();
        definition.setType(annotation.type());
        definition.setGroup(annotation.group());
        definition.setCode(annotation.code());
        definition.setKind(annotation.kind());
        definition.setDomain(annotation.domain());
        definition.setUsage(annotation.usage());
        return messageDefinition(definition);
    }

    public MessageDefinition messageDefinition(MessageDefinition condition) {
        return this.messageDefinition(condition.identity());
    }

    public MessageDefinition messageDefinition(String key) {
        return this.messageDefinitionMap.get(key);
    }

    public List<MessageDefinition> messageDefinitionByFuzzy(MessageDefinition condition) {
        return this.messageDefinitionByFuzzy(condition.identity());
    }

    public List<MessageDefinition> messageDefinitionByFuzzy(String condition) {
        return this.messageDefinitionMap.entrySet().stream()
                .filter(entry -> entry.getKey().startsWith(condition))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    public void fieldDefinitions(MessageDefinition definition, List<FieldDefinition> list) {
        this.fieldDefinitionsMap.put(definition, list);
    }

    public List<FieldDefinition> fieldDefinitions(String key) {
        MessageDefinition definition = this.messageDefinition(key);
        return this.fieldDefinitions(definition);
    }

    public List<FieldDefinition> fieldDefinitions(MessageDefinition definition) {
        return this.fieldDefinitionsMap.get(definition);
    }

    public FieldDefinition fieldDefinition(MessageDefinition messageDefinition, Integer domainNo) {
        return this.fieldDefinitions(messageDefinition).stream()
                .filter(definition -> domainNo.compareTo(definition.getDomainNo()) == 0)
                .findFirst().orElse(null);
    }

    public FieldDefinition fieldDefinition(MessageDefinition messageDefinition, String fieldName) {
        return this.fieldDefinitions(messageDefinition).stream()
                .filter(definition -> fieldName.equals(definition.getName()))
                .findFirst().orElse(null);
    }

    public FieldDefinition fieldDefinition(String key, Integer domainNo) {
        return this.fieldDefinitions(key).stream()
                .filter(definition -> domainNo.compareTo(definition.getDomainNo()) == 0)
                .findFirst().orElse(null);
    }

    public FieldDefinition fieldDefinition(String key, String fieldName) {
        return this.fieldDefinitions(key).stream()
                .filter(definition -> fieldName.equals(definition.getName()))
                .findFirst().orElse(null);
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
