package com.alatka.support.parsed.message;

import com.alatka.support.parsed.context.FieldDefinition;

/**
 * 固定格式报文打包/解包器
 *
 * @author ybliu
 */
public class FixedMessageBuilder extends MessageBuilder {

    protected FixedMessageBuilder() {
    }

    @Override
    protected boolean filter(FieldDefinition fieldDefinition) {
        return true;
    }

    @Override
    protected void postProcess(FieldDefinition fieldDefinition, Object instance, Object value) {
        // do nothing
    }

}
