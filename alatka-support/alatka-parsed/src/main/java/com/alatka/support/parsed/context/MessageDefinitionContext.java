package com.alatka.support.parsed.context;

import com.alatka.support.parsed.annotation.MessageMeta;

import java.util.*;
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

    public Set<MessageDefinition> messageDefinitions() {
        return new HashSet<>(messageDefinitionMap.values());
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
        return messageDefinition(definition);
    }

    public MessageDefinition messageDefinition(MessageDefinition condition) {
        return messageDefinition(condition.identity());
    }

    public MessageDefinition messageDefinition(String key) {
        return messageDefinitionMap.get(key);
    }

    public List<MessageDefinition> messageDefinitionByFuzzy(MessageDefinition condition) {
        return messageDefinitionByFuzzy(condition.identity());
    }

    public List<MessageDefinition> messageDefinitionByFuzzy(String condition) {
        return messageDefinitionMap.entrySet().stream()
                .filter(entry -> entry.getKey().startsWith(condition))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    public void fieldDefinitions(MessageDefinition definition, List<FieldDefinition> list) {
        this.fieldDefinitionsMap.put(definition, list);
    }

    public List<FieldDefinition> fieldDefinitions(MessageDefinition definition) {
        return this.fieldDefinitionsMap.get(definition);
    }

    public List<FieldDefinition> fieldDefinitions(String key) {
        MessageDefinition definition = this.messageDefinition(key);
        return fieldDefinitionsMap.get(definition);
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
