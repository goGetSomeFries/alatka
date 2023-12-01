package com.alatka.support.parsed.context;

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

    private Map<String, MessageDefinition> messageDefinitionMap = new HashMap<>();

    private Map<MessageDefinition, List<FieldDefinition>> fieldDefinitionsMap = new HashMap<>();

    private MessageDefinitionContext() {
    }

    public void messageDefinition(String key, MessageDefinition definition) {
        this.messageDefinitionMap.put(key, definition);
    }

    public MessageDefinition messageDefinition(String key) {
        return messageDefinitionMap.get(key);
    }

    public List<MessageDefinition> messageDefinitionByFuzzy(MessageDefinition condition) {
        String key = MessageDefinitionUtil.generateIdentity(condition);
        return messageDefinitionByFuzzy(key);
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
        MessageDefinition definition = MessageDefinitionUtil.parsingIdentity(key);
        return fieldDefinitionsMap.get(definition);
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
