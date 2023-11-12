package com.alatka.support.parsed.context;

import java.util.List;
import java.util.Map;

/**
 * 报文/报文域定义Context
 */
public class MessageDefinitionContext {

    private Map<String, MessageDefinition> messageDefinitionMap;

    private Map<String, List<FieldDefinition>> fieldDefinitionsMap;

    private MessageDefinitionContext() {
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    public void setMessageDefinitionMap(Map<String, MessageDefinition> messageDefinitionMap) {
        this.messageDefinitionMap = messageDefinitionMap;
    }

    public void setFieldDefinitionsMap(Map<String, List<FieldDefinition>> fieldDefinitionsMap) {
        this.fieldDefinitionsMap = fieldDefinitionsMap;
    }

    public MessageDefinition messageDefinition(String key) {
        return messageDefinitionMap.get(key);
    }

    public List<FieldDefinition> fieldDefinitions(String key) {
        return fieldDefinitionsMap.get(key);
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
