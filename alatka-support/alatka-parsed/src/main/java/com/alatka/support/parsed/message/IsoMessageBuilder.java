package com.alatka.support.parsed.message;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.field.BitmapFieldBuilder;
import com.alatka.support.parsed.holder.MessageHolderUtil;

import java.util.Map;

/**
 * 8583报文打包/解包器
 *
 * @author ybliu
 */
public class IsoMessageBuilder extends MessageBuilder {

    private Map<Integer, Boolean> bitmap;

    protected IsoMessageBuilder() {
    }

    @Override
    protected boolean filter(FieldDefinition fieldDefinition) {
        return MessageDefinition.Kind.payload == definition.getKind() && fieldDefinition.getDomainNo() > 1 ?
                this.bitmap.get(fieldDefinition.getDomainNo()) : true;
    }

    @Override
    protected void postProcess(FieldDefinition fieldDefinition, Object instance, Object value) {
        if (MessageDefinition.Kind.payload == definition.getKind() && fieldDefinition.getDomainNo() == 1) {
            if (value instanceof Map) {
                this.bitmap = MessageHolderUtil.getByDomainNo(definition, instance, 1);
            } else if (value instanceof byte[]) {
                this.bitmap = BitmapFieldBuilder.generate((byte[]) value);
            } else {
                throw new IllegalArgumentException("error type: " + value.getClass());
            }
        }
    }
}
