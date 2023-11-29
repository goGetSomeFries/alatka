package com.alatka.support.parsed.template;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Map;

@MessageMeta(
        type = MessageDefinition.Type.iso,
        group = "cups",
        code = "template",
        header = CupsHeader.class,
        kind = MessageDefinition.Kind.payload,
        remark = "银联8583报文体")
public class CupsPayload {

    @IsoFieldMeta(index = 0, domainNo = 0, fixed = true, length = 4, remark = "报文类型")
    private String messageType;

    @IsoFieldMeta(index = 0, domainNo = 1, fixed = true, length = 16, remark = "位图", domainType = FieldDefinition.DomainType.BINARY)
    private Map<Integer, Boolean> bitmap;

    @IsoFieldMeta(index = 0, domainNo = 48, fixed = false, length = 3, maxLength = 512, remark = "附加数据－私有")
    private byte[] addtnlDataPrivate;
}
