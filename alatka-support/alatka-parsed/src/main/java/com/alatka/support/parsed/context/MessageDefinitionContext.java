package com.alatka.support.parsed.context;

import java.util.List;
import java.util.Map;

/**
 * 报文/报文域定义Context
 *
 * @author ybliu
 */
public class MessageDefinitionContext {

    private Map<String, MessageDefinition> messageDefinitionMap;

    private Map<MessageDefinition, List<FieldDefinition>> fieldDefinitionsMap;

    private MessageDefinitionContext() {
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    public void setMessageDefinitionMap(Map<String, MessageDefinition> messageDefinitionMap) {
        this.messageDefinitionMap = messageDefinitionMap;
    }

    public void setFieldDefinitionsMap(Map<MessageDefinition, List<FieldDefinition>> fieldDefinitionsMap) {
        this.fieldDefinitionsMap = fieldDefinitionsMap;
    }

    public MessageDefinition messageDefinition(String key) {
        return messageDefinitionMap.get(key);
    }

    public List<FieldDefinition> fieldDefinitions(MessageDefinition definition) {
        return this.fieldDefinitionsMap.get(definition);
    }

    public List<FieldDefinition> fieldDefinitions(String key) {
        MessageDefinition definition = MessageDefinitionUtil.parsingIdentity(key);
        return fieldDefinitionsMap.get(definition);
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
