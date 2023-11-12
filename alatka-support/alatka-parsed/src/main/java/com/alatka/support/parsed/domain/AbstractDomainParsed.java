package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public abstract class AbstractDomainParsed<T extends FieldDefinition> implements DomainParsed<T> {

    protected MessageDefinition messageDefinition;

    private static final String PADDING_SPACE = " ";

    private static final String PADDING_ZERO = "0";

    @Override
    public void setMessageDefinition(MessageDefinition messageDefinition) {
        this.messageDefinition = messageDefinition;
    }

    protected byte[] padding(byte[] bytes, int length, Class<?> clazz) {
        int paddingLength = length - bytes.length;
        if (paddingLength < 0) {
            throw new RuntimeException("");
        }
        if (paddingLength == 0) {
            return bytes;
        }
        boolean isNumber = this.isNumber(clazz);
        String padding = IntStream.range(0, paddingLength)
                .mapToObj(i -> isNumber ? PADDING_ZERO : PADDING_SPACE)
                .collect(Collectors.joining(""));
        if (isNumber) {
            return BytesUtil.concat(bytes.length + padding.getBytes().length, padding.getBytes(), bytes);
        } else {
            return BytesUtil.concat(bytes.length + padding.getBytes().length, bytes, padding.getBytes());
        }
    }

    private boolean isNumber(Class<?> clazz) {
        return clazz == byte.class || clazz == short.class || clazz == int.class || clazz == long.class
                || clazz == float.class || clazz == double.class || clazz.isAssignableFrom(Number.class);
    }
}
