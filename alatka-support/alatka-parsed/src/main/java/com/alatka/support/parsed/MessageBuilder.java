package com.alatka.support.parsed;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.field.FieldBuilder;
import com.alatka.support.parsed.field.FieldBuilderFactory;
import com.alatka.support.parsed.holder.MessageHolderUtil;
import com.alatka.support.parsed.util.BytesUtil;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 报文打包/解包器
 *
 * @author ybliu
 */
public class MessageBuilder {

    public static <T> byte[] pack(T instance, Class<T> clazz) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        return pack(instance, context.messageDefinition(clazz));
    }

    public static byte[] pack(Object instance, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition definition = context.messageDefinition(key);
        return pack(instance, definition);
    }

    public static <T> byte[] pack(T instance, MessageDefinition definition) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        List<FieldDefinition> fieldDefinitions = context.fieldDefinitions(definition);

        return fieldDefinitions.stream()
                .map(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(instance, definition, fieldDefinition);
                    return fieldBuilder.serialize(instance, fieldDefinition);
                }).reduce(new byte[0], BytesUtil::concat);
    }

    public static <T> T unpack(byte[] bytes, Class<T> clazz) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        return unpack(bytes, context.messageDefinition(clazz));
    }

    public static <T> T unpack(byte[] bytes, String key) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition definition = context.messageDefinition(key);
        return unpack(bytes, definition);
    }

    public static <T> T unpack(byte[] bytes, MessageDefinition definition) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        // TODO header payload request response subPayload... holder
        Object instance = ClassUtil.newInstance(definition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);

        Map<Integer, Boolean> bitmap = new HashMap<>(0);
        List<FieldDefinition> fieldDefinitions = context.fieldDefinitions(definition);
        fieldDefinitions.stream()
                .filter(fieldDefinition -> filter(bitmap, definition, fieldDefinition, instance))
                .forEach(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(instance, definition, fieldDefinition);
                    fieldBuilder.deserialize(bytes, fieldDefinition, instance, counter);
                });
        return (T) instance;
    }

    public static <T> T unpackTVL(byte[] bytes, MessageDefinition definition) {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        Map<String, IsoFieldDefinition> tagMap = context.fieldDefinitions(definition).stream()
                .map(s -> (IsoFieldDefinition) s)
                .collect(Collectors.toMap(IsoFieldDefinition::getTag, Function.identity()));

        Object instance = ClassUtil.newInstance(definition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);
        List<IsoFieldDefinition> fieldDefinitions = rebuildFieldDefinitions(bytes, tagMap);
        fieldDefinitions.forEach(fieldDefinition -> {
            FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(instance, definition, fieldDefinition);
            fieldBuilder.deserialize(bytes, fieldDefinition, instance, counter);
        });
        return (T) instance;
    }

    private static List<IsoFieldDefinition> rebuildFieldDefinitions(byte[] bytes, Map<String, IsoFieldDefinition> tagMap) {
        List<String> list = new ArrayList<>();
        AtomicInteger counter = new AtomicInteger(0);
        while (counter.get() < bytes.length) {
            int tagLength = (bytes[counter.get()] & 0xF) == 0xF ? 2 : 1;
            byte[] tagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(tagLength));
            String tag = Integer.toHexString(Integer.parseInt(BytesUtil.toString(tagBytes), 2));
            list.add(tag);

            byte[] flagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.get() + 1);
            int lenLength = (flagBytes[0] & 128) == 0 ? 1 : (flagBytes[0] & 127) + 1;

            int valueLength = BytesUtil.toInt(Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(lenLength)));
            counter.addAndGet(valueLength);
        }

        return list.stream().filter(tagMap::containsKey).map(tagMap::get).collect(Collectors.toList());
    }

    private static boolean filter(Map<Integer, Boolean> bitmap,
                                  MessageDefinition messageDefinition,
                                  FieldDefinition fieldDefinition,
                                  Object instance) {
        if (MessageDefinition.Type.iso == messageDefinition.getType()
                && MessageDefinition.Kind.payload == messageDefinition.getKind()
                && fieldDefinition.getDomainNo() > 1) {
            if (bitmap.isEmpty()) {
                bitmap = MessageHolderUtil.getByDomainNo(messageDefinition, instance, 1);
            }
            return bitmap.get(fieldDefinition.getDomainNo());
        }
        return true;
    }

}
