package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

/**
 * Long类型报文域解析器
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class LongFieldBuilder extends NumberFieldBuilder<Long> {

    @Override
    protected Object toNumberWithAscii(byte[] bytes) {
        // TODO 最大范围校验
        return Long.parseLong(new String(bytes));
    }

    @Override
    protected Object toNumberWithBinary(byte[] bytes) {
        String binaryStr = BytesUtil.toString(bytes);
        return Long.parseLong(binaryStr, 2);
    }

    @Override
    protected Object toNumberWithBcd(byte[] bytes) {
        return Long.parseLong(BytesUtil.fromBCD(bytes));
    }

    @Override
    protected byte[] fromNumberWithAscii(Long value) {
        return String.valueOf(value).getBytes();
    }

    @Override
    protected byte[] fromNumberWithBinary(Long value) {
        String str = Long.toBinaryString(value);
        return BytesUtil.toBytes(str);
    }

    @Override
    protected byte[] fromNumberWithBcd(Long value) {
        byte[] bytes = String.valueOf(value).getBytes();
        return BytesUtil.toBCD(bytes);
    }

    @Override
    protected Long convertType(Object value) {
        return (Long) value;
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 1;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == Long.class || definition.getClazz() == long.class;
    }
}
