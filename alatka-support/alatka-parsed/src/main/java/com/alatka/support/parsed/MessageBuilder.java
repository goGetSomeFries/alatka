package com.alatka.support.parsed;

import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.field.FieldBuilder;
import com.alatka.support.parsed.field.FieldBuilderFactory;
import com.alatka.support.parsed.holder.MessageHolderUtil;
import com.alatka.support.parsed.util.BytesUtil;
import com.alatka.support.parsed.util.ClassUtil;

import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 报文打包/解包器
 *
 * @author ybliu
 */
public class MessageBuilder {

    public static <T> byte[] pack(T instance, Class<T> clazz) {
        return pack(instance, buildKey(clazz));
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
        return unpack(bytes, buildKey(clazz));
    }

    private static String buildKey(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(MessageMeta.class)) {
            throw new RuntimeException("class: '" + clazz + "' is not annotation by 'MessageMeta'");
        }
        MessageMeta annotation = clazz.getAnnotation(MessageMeta.class);
        return annotation.type().concat(":").concat(annotation.group()).concat(":").concat(annotation.code());
    }

    public static <T> T unpack(byte[] bytes, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition messageDefinition = context.messageDefinition(key);
        Object instance = ClassUtil.newInstance(messageDefinition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);
        String bitMapFlag = "";

        context.fieldDefinitions(key).stream()
                .filter(fieldDefinition -> filter(bitMapFlag, messageDefinition, fieldDefinition, instance))
                .forEach(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(messageDefinition, fieldDefinition);
                    fieldBuilder.deserialize(bytes, fieldDefinition, instance, counter);
                });
        return (T) instance;
    }

    private static boolean filter(String bitMapFlag,
                                  MessageDefinition messageDefinition,
                                  FieldDefinition fieldDefinition,
                                  Object instance) {
        if ("8583".equals(messageDefinition.getType()) && fieldDefinition.getDomainNo() > 1) {
            if (bitMapFlag.isEmpty()) {
                byte[] bitMap = MessageHolderUtil.getByDomainNo(instance, 1);
                // byte[] -> binary string
                String temp = new BigInteger(1, bitMap).toString(2);
                // 左补0
                bitMapFlag = IntStream.range(0, bitMap.length * 8 - temp.length()).mapToObj(i -> "0")
                        .collect(Collectors.joining("")).concat(temp);
            }
            return bitMapFlag.charAt(fieldDefinition.getDomainNo() - 1) == '1';
        }
        return true;
    }

}
