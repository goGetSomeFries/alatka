package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 8583 bitmap报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class BitmapFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        int length = bytes.length * 8;

        String tempBitmapStr = new BigInteger(1, bytes).toString(2);
        // 左补0
        String bitmapStr = IntStream.range(0, length - tempBitmapStr.length())
                .mapToObj(i -> "0")
                .collect(Collectors.joining("")).concat(tempBitmapStr);
        Map<Integer, Boolean> bitmap = new HashMap<>(length);
        IntStream.range(0, length).forEach(i -> bitmap.put(i + 1, bitmapStr.charAt(i) == '1'));
        return bitmap;
    }

    @Override
    protected String fromObject(Object value, FieldDefinition fieldDefinition) {
        Map<Integer, Boolean> bitmap = null;
        if (value != null) {
            bitmap = (Map<Integer, Boolean>) value;
        } else {
            List<FieldDefinition> list = MessageDefinitionContext.getInstance().fieldDefinitions(messageDefinition);
            // TODO
        }
        return bitmap.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry::getKey))
                .map(Map.Entry::getValue)
                .map(flag -> flag ? "1" : "0")
                .collect(Collectors.joining(""));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 60;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz().isAssignableFrom(Map.class)
                && MessageDefinition.TYPE_8583.equals(messageDefinition.getType())
                && definition.getDomainNo() == 1;
    }
}
