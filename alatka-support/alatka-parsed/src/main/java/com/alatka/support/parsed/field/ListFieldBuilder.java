package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.message.MessageBuilder;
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
public class ListFieldBuilder extends AbstractFieldBuilder<List<?>> {

    @Override
    protected List<?> toObjectWithNone(byte[] bytes, FieldDefinition fieldDefinition) {
        AtomicInteger counter = new AtomicInteger(0);
        return IntStream.range(0, bytes.length / fieldDefinition.getLength())
                .mapToObj(i -> {
                    byte[] elementBytes =
                            Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(fieldDefinition.getLength()));
                    MessageDefinition definition = fieldDefinition.getPageMessageDefinition();
                    return MessageBuilder.init(definition).unpack(elementBytes);
                }).collect(Collectors.toList());
    }

    @Override
    protected byte[] fromObjectToNone(List<?> value, FieldDefinition fieldDefinition) {
        return value.stream()
                .map(instance -> {
                    MessageDefinition definition = fieldDefinition.getPageMessageDefinition();
                    return MessageBuilder.init(definition).pack(instance);
                }).reduce(new byte[0], BytesUtil::concat);
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 40;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return List.class.isAssignableFrom(definition.getClazz());
    }
}
