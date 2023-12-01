package com.alatka.support.parsed.template;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.MessageDefinition;

@MessageMeta(
        type = MessageDefinition.Type.iso,
        group = "cups",
        code = "test",
        kind = MessageDefinition.Kind.subPayload,
        domain = "F63.TK",
        remark = "银联8583 63域")
public class F63TK implements F63 {

    @IsoFieldMeta(index = 0, domainNo = 0, fixed = true, length = 4, remark = "报文类型")
    private String messageType;

}
