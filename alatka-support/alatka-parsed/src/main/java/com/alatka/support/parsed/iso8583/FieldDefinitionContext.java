package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;

public class FieldDefinitionContext {

    private Map<String, List<FieldDefinition>> templates;

    private Map<String, List<FieldDefinition>> tes;

    private FieldDefinitionContext() {
    }

    public static FieldDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    public void setTemplates(Map<String, List<FieldDefinition>> templates) {
        this.templates = templates;
    }

    private static class Inner {
        private static final FieldDefinitionContext INSTANCE = new FieldDefinitionContext();
    }
}
