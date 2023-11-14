package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * List类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class ListFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        AtomicInteger counter = new AtomicInteger(0);
        return IntStream.range(0, bytes.length / fieldDefinition.getLength())
                .mapToObj(i -> {
                    byte[] elementBytes =
                            Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(fieldDefinition.getLength()));
                    // TODO
                    return MessageBuilder.unpack(elementBytes, "");
                }).collect(Collectors.toList());
    }

    @Override
    protected String fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return "";
        }
        List<?> list = (List<?>) value;
        return list.stream()
                // TODO
                .map(instance -> MessageBuilder.pack(instance, ""))
                .map(bytes -> new String(bytes, messageDefinition.getCharset()))
                .collect(Collectors.joining(""));
    }

    @Override
    public int getOrder() {
        return StringFieldBuilder.ORDER + 30;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz().isAssignableFrom(List.class);
    }
}
