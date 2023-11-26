package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.MonthDay;

/**
 * {@link MonthDay}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 * @see TimeFieldBuilder
 */
public class MonthDayFieldBuilder extends TimeFieldBuilder<MonthDay> {

    @Override
    protected MonthDay toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = new String(bytes);
        return MonthDay.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    protected MonthDay toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = BytesUtil.fromBCD(bytes);
        return MonthDay.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 84;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == MonthDay.class;
    }
}
