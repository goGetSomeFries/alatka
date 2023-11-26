package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.YearMonth;

/**
 * {@link YearMonth}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 * @see TimeFieldBuilder
 */
public class YearMonthFieldBuilder extends TimeFieldBuilder<YearMonth> {

    @Override
    protected YearMonth toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = new String(bytes);
        return YearMonth.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    protected YearMonth toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = BytesUtil.fromBCD(bytes);
        return YearMonth.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 85;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == YearMonth.class;
    }
}
