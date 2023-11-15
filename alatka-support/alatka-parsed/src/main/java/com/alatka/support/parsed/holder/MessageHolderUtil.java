package com.alatka.support.parsed.holder;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.util.ClassUtil;

public class MessageHolderUtil {

    public static <T> T getByName(Object instance, String name) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByName(name);
        }
        return (T) ClassUtil.getFieldValue(instance, name);
    }

    public static <T> T getByDomainNo(Object instance, Integer domainNo) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByDomainNo(domainNo);
        }
        // TODO
        String fieldName = MessageDefinitionContext.getInstance().fieldDefinitions("")
                .stream()
                .filter(definition -> definition.getDomainNo().equals(domainNo))
                .map(FieldDefinition::getName)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(""));
        return (T) ClassUtil.getFieldValue(instance, fieldName);
    }
}
