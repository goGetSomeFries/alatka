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
import java.util.concurrent.atomic.AtomicReference;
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

        AtomicReference<Map<Integer, Boolean>> bitmap = new AtomicReference<>(new HashMap<>(0));
        return fieldDefinitions.stream()
//                .filter(fieldDefinition -> filter(bitmap, definition, fieldDefinition, instance))
                .map(fieldDefinition -> {
                    FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(instance, definition, fieldDefinition);
                    byte[] bytes = fieldBuilder.serialize(instance, fieldDefinition);
                    return bytes;
                })
                .reduce(new byte[0], BytesUtil::concat);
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
        Object instance = ClassUtil.newInstance(definition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);

        AtomicReference<Map<Integer, Boolean>> bitmap = new AtomicReference<>(new HashMap<>(0));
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
        Map<Integer, IsoFieldDefinition> tagMap = context.fieldDefinitions(definition).stream()
                .map(s -> (IsoFieldDefinition) s)
                .collect(Collectors.toMap(IsoFieldDefinition::getDomainNo, Function.identity()));

        Object instance = ClassUtil.newInstance(definition.getHolder());
        AtomicInteger counter = new AtomicInteger(0);
        List<IsoFieldDefinition> fieldDefinitions = rebuildFieldDefinitions(bytes, tagMap);
        fieldDefinitions.forEach(fieldDefinition -> {
            FieldBuilder fieldBuilder = FieldBuilderFactory.getInstance(instance, definition, fieldDefinition);
            fieldBuilder.deserialize(bytes, fieldDefinition, instance, counter);
        });
        return (T) instance;
    }

    private static List<IsoFieldDefinition> rebuildFieldDefinitions(byte[] bytes, Map<Integer, IsoFieldDefinition> tagMap) {
        List<Integer> list = new ArrayList<>();
        AtomicInteger counter = new AtomicInteger(0);
        while (counter.get() < bytes.length) {
            int tagLength = (bytes[counter.get()] & 0x1F) == 0x1F ? 2 : 1;
            byte[] tagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(tagLength));
            int tag = BytesUtil.toInt(tagBytes);
            list.add(tag);

            byte flagByte = bytes[counter.get()];
            byte[] lenBytes = (flagByte & 128) == 0 ?
                    Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(1)) :
                    Arrays.copyOfRange(bytes, counter.addAndGet(1), counter.addAndGet(flagByte & 127));

            int valueLength = BytesUtil.toInt(lenBytes);
            counter.addAndGet(valueLength);
        }

        return list.stream().filter(tagMap::containsKey).map(tagMap::get).collect(Collectors.toList());
    }

    private static boolean filter(AtomicReference<Map<Integer, Boolean>> bitmap,
                                  MessageDefinition messageDefinition,
                                  FieldDefinition fieldDefinition,
                                  Object instance) {
        if (MessageDefinition.Type.iso == messageDefinition.getType()
                && MessageDefinition.Kind.payload == messageDefinition.getKind()
                && fieldDefinition.getDomainNo() > 1) {
            if (bitmap.get().isEmpty()) {
                bitmap.set(MessageHolderUtil.getByDomainNo(messageDefinition, instance, 1));
            }
            return bitmap.get().get(fieldDefinition.getDomainNo());
        }
        return true;
    }

    private static void setBitmap(AtomicReference<Map<Integer, Boolean>> bitmap,
                                  MessageDefinition messageDefinition,
                                  FieldDefinition fieldDefinition,
                                  byte[] bytes) {
        if (MessageDefinition.Type.iso == messageDefinition.getType()
                && MessageDefinition.Kind.payload == messageDefinition.getKind()
                && fieldDefinition.getDomainNo() == 1) {
            Map<Integer, Boolean> result = null;
            bitmap.set(result);
        }
    }

}
