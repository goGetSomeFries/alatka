package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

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
                    return MessageBuilder.unpack(elementBytes, ((FixedFieldDefinition) fieldDefinition).getPageMessageDefinition());
                }).collect(Collectors.toList());
    }

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return new byte[0];
        }
        List<?> list = (List<?>) value;
        return list.stream()
                .map(instance -> MessageBuilder.pack(instance, ((FixedFieldDefinition) fieldDefinition).getPageMessageDefinition()))
                .reduce(new byte[0], (b1, b2) -> BytesUtil.concat(b1.length + b2.length, b1, b2));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 40;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return MessageDefinition.Type.fixed == messageDefinition.getType()
                && definition.getClazz().isAssignableFrom(List.class);
    }
}
