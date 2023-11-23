package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

/**
 * int类型报文域解析器
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class IntegerFieldBuilder extends NumberFieldBuilder<Integer> {

    @Override
    protected Object toNumberWithAscii(byte[] bytes) {
        // TODO 最大范围校验
        return Integer.parseInt(new String(bytes));
    }

    @Override
    protected Object toNumberWithBinary(byte[] bytes) {
        String binaryStr = BytesUtil.toString(bytes);
        return Integer.parseInt(binaryStr, 2);
    }

    @Override
    protected Object toNumberWithBcd(byte[] bytes) {
        return Integer.parseInt(BytesUtil.fromBCD(bytes));
    }

    @Override
    protected byte[] fromNumberWithAscii(Integer value) {
        return String.valueOf(value).getBytes();
    }

    @Override
    protected byte[] fromNumberWithBinary(Integer value) {
        String str = Integer.toBinaryString(value);
        return BytesUtil.toBytes(str);
    }

    @Override
    protected byte[] fromNumberWithBcd(Integer value) {
        byte[] bytes = String.valueOf(value).getBytes();
        return BytesUtil.toBCD(bytes);
    }

    @Override
    protected Integer convertType(Object value) {
        return (Integer) value;
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 2;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == Integer.class || definition.getClazz() == int.class;
    }
}
