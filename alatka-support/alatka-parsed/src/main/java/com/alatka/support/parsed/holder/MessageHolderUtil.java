package com.alatka.support.parsed.holder;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.util.ClassUtil;

public class MessageHolderUtil {

    public static <T> T getByName(Object instance, String name) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByName(name);
        }
        return (T) ClassUtil.getFieldValue(instance, name);
    }

    public static <T> T getByDomainNo(MessageDefinition messageDefinition, Object instance, Integer domainNo) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByDomainNo(domainNo);
        }
        FieldDefinition definition = MessageDefinitionContext.getInstance().fieldDefinition(messageDefinition, domainNo);
        if (definition == null) {
            throw new IllegalArgumentException(messageDefinition + ", domainNo: " + domainNo);
        }
        return (T) ClassUtil.getFieldValue(instance, definition.getName());
    }
}
