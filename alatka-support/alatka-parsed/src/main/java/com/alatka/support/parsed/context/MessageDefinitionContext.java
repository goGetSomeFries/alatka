package com.alatka.support.parsed.context;

import java.util.List;
import java.util.Map;

public class MessageDefinitionContext {

    private Map<String, List<FieldDefinition>> messages;

    private MessageDefinitionContext() {
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    public void setMessages(Map<String, List<FieldDefinition>> messages) {
        this.messages = messages;
    }

    public List<FieldDefinition> fieldDefinitions(String key) {
        return messages.get(key);
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
