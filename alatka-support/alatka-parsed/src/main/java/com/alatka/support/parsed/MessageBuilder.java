package com.alatka.support.parsed;

import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.field.FieldBuilder;
import com.alatka.support.parsed.field.FieldBuilderFactory;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.util.BytesUtil;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * 报文打包/解包器
 *
 * @author ybliu
 */
public class MessageBuilder {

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

    public static Object unpack(byte[] bytes, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition messageDefinition = context.messageDefinition(key);
        AtomicInteger counter = new AtomicInteger(0);
        Object messageHolder = ClassUtil.newInstance(messageDefinition.getHolder());

        context.fieldDefinitions(key).forEach(fieldDefinition -> {
            FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(messageDefinition, fieldDefinition);
            fieldBuilder.deserialize(bytes, fieldDefinition, messageHolder, counter);
        });
        return messageHolder;
    }

    public static <T> T unpack(byte[] bytes, Class<T> clazz) {
        return null;
    }

}
