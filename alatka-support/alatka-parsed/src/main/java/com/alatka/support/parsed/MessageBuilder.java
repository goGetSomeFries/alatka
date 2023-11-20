package com.alatka.support.parsed;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.MessageDefinitionUtil;
import com.alatka.support.parsed.field.FieldBuilder;
import com.alatka.support.parsed.field.FieldBuilderFactory;
import com.alatka.support.parsed.holder.MessageHolderUtil;
import com.alatka.support.parsed.util.BytesUtil;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 报文打包/解包器
 *
 * @author ybliu
 */
public class MessageBuilder {

    public static <T> byte[] pack(T instance, Class<T> clazz) {
        return pack(instance, MessageDefinitionUtil.generateIdentity(clazz));
    }

    public static <T> byte[] pack(T instance, MessageDefinition definition) {
        return pack(instance, MessageDefinitionUtil.generateIdentity(definition));
    }

    public static byte[] pack(Object instance, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition messageDefinition = context.messageDefinition(key);

        byte[] bytes = context.fieldDefinitions(key).stream()
                .map(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(messageDefinition, fieldDefinition);
                    return fieldBuilder.serialize(instance, fieldDefinition);
                }).reduce(new byte[0], (b1, b2) -> BytesUtil.concat(b1.length + b2.length, b1, b2));
        return bytes;
    }

    public static <T> T unpack(byte[] bytes, Class<?> clazz) {
        return unpack(bytes, MessageDefinitionUtil.generateIdentity(clazz));
    }

    public static <T> T unpack(byte[] bytes, MessageDefinition definition) {
        return unpack(bytes, MessageDefinitionUtil.generateIdentity(definition));
    }

    public static <T> T unpack(byte[] bytes, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition messageDefinition = context.messageDefinition(key);
        Object instance = ClassUtil.newInstance(messageDefinition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);

        Map<Integer, Boolean> bitmap = new HashMap<>(0);
        context.fieldDefinitions(messageDefinition).stream()
                .filter(fieldDefinition -> filter(bitmap, messageDefinition, fieldDefinition, instance))
                .forEach(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(messageDefinition, fieldDefinition);
                    fieldBuilder.deserialize(bytes, fieldDefinition, instance, counter);
                });
        return (T) instance;
    }

    private static boolean filter(Map<Integer, Boolean> bitmap,
                                  MessageDefinition messageDefinition,
                                  FieldDefinition fieldDefinition,
                                  Object instance) {
        if (MessageDefinition.TYPE_8583.equals(messageDefinition.getType()) && fieldDefinition.getDomainNo() > 1) {
            if (bitmap.isEmpty()) {
                bitmap = MessageHolderUtil.getByDomainNo(messageDefinition, instance, 1);
            }
            return bitmap.get(fieldDefinition.getDomainNo());
        }
        return true;
    }

}
