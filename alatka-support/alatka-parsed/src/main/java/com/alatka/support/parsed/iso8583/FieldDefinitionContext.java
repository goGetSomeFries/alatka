package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FieldDefinitionContext {

    private Map<String, List<FieldDefinition>> group = new ConcurrentHashMap<>();

    private FieldDefinitionContext() {
    }

    public static FieldDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static FieldDefinitionContext INSTANCE = new FieldDefinitionContext();
    }
}
