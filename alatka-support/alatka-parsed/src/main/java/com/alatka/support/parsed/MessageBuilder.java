package com.alatka.support.parsed;

import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.util.LinkedHashMap;
import java.util.Map;

public class MessageBuilder {

    public static Map<String, Object> unpack(byte[] bytes, String key) {
        Map<String, Object> result = new LinkedHashMap<>();
        MessageDefinitionContext.getInstance().fieldDefinitions(key).stream();
        return null;
    }

    public static <T> T unpack(byte[] bytes, Class<T> clazz) {
        return null;
    }
}
