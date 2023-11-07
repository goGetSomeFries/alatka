package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;

public class FieldDefinitionContext {

    private Map<String, List<FieldDefinition>> groups;

    private Map<String, List<FieldDefinition>> messages;

    private FieldDefinitionContext() {
    }

    public static FieldDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    public void setGroups(Map<String, List<FieldDefinition>> groups) {
        this.groups = groups;
    }

    public void setMessages(Map<String, List<FieldDefinition>> messages) {
        this.messages = messages;
    }

    private static class Inner {
        private static final FieldDefinitionContext INSTANCE = new FieldDefinitionContext();
    }
}
