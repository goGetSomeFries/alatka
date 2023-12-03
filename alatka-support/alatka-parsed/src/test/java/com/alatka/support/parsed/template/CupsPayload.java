package com.alatka.support.parsed.template;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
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
    @IsoFieldMeta(index = 1, domainNo = 1, fixed = true, length = 16, remark = "位图", domainType = FieldDefinition.DomainType.BINARY)
    private Map<Integer, Boolean> bitmap;
    @IsoFieldMeta(index = 2, domainNo = 2, fixed = false, length = 2, maxLength = 19, remark = "主账号")
    private String primaryAcctNum;
    @IsoFieldMeta(index = 3, domainNo = 3, fixed = true, length = 6, remark = "交易处理码")
    private String processingCode;
    @IsoFieldMeta(index = 4, domainNo = 4, fixed = true, length = 12, remark = "交易金额")
    private Long amtTrans;
    @IsoFieldMeta(index = 5, domainNo = 5, fixed = true, length = 12, remark = "清算金额")
    private Long amtSettlmt;
    @IsoFieldMeta(index = 6, domainNo = 6, fixed = true, length = 12, remark = "持卡人扣账金额")
    private Long amtCdhldrBil;
    @IsoFieldMeta(index = 7, domainNo = 7, fixed = true, length = 10, remark = "交易传输时间", pattern = "MMddhhmmss")
    private LocalDateTime transmsnDateTime;
    @IsoFieldMeta(index = 8, domainNo = 9, fixed = true, length = 8, remark = "清算汇率")
    private Integer convRateSettlmt;
    @IsoFieldMeta(index = 9, domainNo = 10, fixed = true, length = 8, remark = "持卡人扣账汇率")
    private Integer convRateCdhldrBil;
    @IsoFieldMeta(index = 10, domainNo = 11, fixed = true, length = 6, remark = "系统跟踪号")
    private Integer sysTraceAuditNum;
    @IsoFieldMeta(index = 11, domainNo = 12, fixed = true, length = 6, remark = "受卡方所在地时间", pattern = "hhmmss")
    private LocalTime timeLocalTrans;
    @IsoFieldMeta(index = 12, domainNo = 13, fixed = true, length = 4, remark = "受卡方所在地日期", pattern = "MMdd")
    private MonthDay dateLocalTrans;


    @IsoFieldMeta(index = 0, domainNo = 48, fixed = false, length = 3, maxLength = 512, remark = "附加数据－私有")
    private byte[] addtnlDataPrivate;
}
