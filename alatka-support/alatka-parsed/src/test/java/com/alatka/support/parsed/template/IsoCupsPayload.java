package com.alatka.support.parsed.template;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.util.Map;

@MessageMeta(
        type = MessageDefinition.Type.iso,
        group = "cups",
        code = "test",
        header = IsoCupsHeader.class,
        kind = MessageDefinition.Kind.payload,
        remark = "银联8583报文体")
public class IsoCupsPayload {

    @IsoFieldMeta(domainNo = 0, fixed = true, length = 4, remark = "报文类型")
    private String messageType;
    @IsoFieldMeta(domainNo = 1, fixed = true, length = 16, remark = "位图", parseType = FieldDefinition.ParseType.BINARY)
    private Map<Integer, Boolean> bitmap;
    @IsoFieldMeta(domainNo = 2, fixed = false, length = 2, maxLength = 19, remark = "主账号")
    private String primaryAcctNum;
    @IsoFieldMeta(domainNo = 3, fixed = true, length = 6, remark = "交易处理码")
    private String processingCode;
    @IsoFieldMeta(domainNo = 4, fixed = true, length = 12, remark = "交易金额")
    private BigDecimal amtTrans;
    @IsoFieldMeta(domainNo = 5, fixed = true, length = 12, remark = "清算金额")
    private BigDecimal amtSettlmt;
    @IsoFieldMeta(domainNo = 6, fixed = true, length = 12, remark = "持卡人扣账金额")
    private BigDecimal amtCdhldrBil;
    @IsoFieldMeta(domainNo = 7, fixed = true, length = 10, remark = "交易传输时间", pattern = "MMddHHmmss")
    private LocalDateTime transmsnDateTime;
    @IsoFieldMeta(domainNo = 9, fixed = true, length = 8, remark = "清算汇率")
    private Integer convRateSettlmt;
    @IsoFieldMeta(domainNo = 10, fixed = true, length = 8, remark = "持卡人扣账汇率")
    private Integer convRateCdhldrBil;
    @IsoFieldMeta(domainNo = 11, fixed = true, length = 6, remark = "系统跟踪号")
    private Integer sysTraceAuditNum;
    @IsoFieldMeta(domainNo = 12, fixed = true, length = 6, remark = "受卡方所在地时间", pattern = "HHmmss")
    private LocalTime timeLocalTrans;
    @IsoFieldMeta(domainNo = 13, fixed = true, length = 4, remark = "受卡方所在地日期", pattern = "MMdd")
    private MonthDay dateLocalTrans;

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public Map<Integer, Boolean> getBitmap() {
        return bitmap;
    }

    public void setBitmap(Map<Integer, Boolean> bitmap) {
        this.bitmap = bitmap;
    }

    public String getPrimaryAcctNum() {
        return primaryAcctNum;
    }

    public void setPrimaryAcctNum(String primaryAcctNum) {
        this.primaryAcctNum = primaryAcctNum;
    }

    public String getProcessingCode() {
        return processingCode;
    }

    public void setProcessingCode(String processingCode) {
        this.processingCode = processingCode;
    }

    public BigDecimal getAmtTrans() {
        return amtTrans;
    }

    public void setAmtTrans(BigDecimal amtTrans) {
        this.amtTrans = amtTrans;
    }

    public BigDecimal getAmtSettlmt() {
        return amtSettlmt;
    }

    public void setAmtSettlmt(BigDecimal amtSettlmt) {
        this.amtSettlmt = amtSettlmt;
    }

    public BigDecimal getAmtCdhldrBil() {
        return amtCdhldrBil;
    }

    public void setAmtCdhldrBil(BigDecimal amtCdhldrBil) {
        this.amtCdhldrBil = amtCdhldrBil;
    }

    public LocalDateTime getTransmsnDateTime() {
        return transmsnDateTime;
    }

    public void setTransmsnDateTime(LocalDateTime transmsnDateTime) {
        this.transmsnDateTime = transmsnDateTime;
    }

    public Integer getConvRateSettlmt() {
        return convRateSettlmt;
    }

    public void setConvRateSettlmt(Integer convRateSettlmt) {
        this.convRateSettlmt = convRateSettlmt;
    }

    public Integer getConvRateCdhldrBil() {
        return convRateCdhldrBil;
    }

    public void setConvRateCdhldrBil(Integer convRateCdhldrBil) {
        this.convRateCdhldrBil = convRateCdhldrBil;
    }

    public Integer getSysTraceAuditNum() {
        return sysTraceAuditNum;
    }

    public void setSysTraceAuditNum(Integer sysTraceAuditNum) {
        this.sysTraceAuditNum = sysTraceAuditNum;
    }

    public LocalTime getTimeLocalTrans() {
        return timeLocalTrans;
    }

    public void setTimeLocalTrans(LocalTime timeLocalTrans) {
        this.timeLocalTrans = timeLocalTrans;
    }

    public MonthDay getDateLocalTrans() {
        return dateLocalTrans;
    }

    public void setDateLocalTrans(MonthDay dateLocalTrans) {
        this.dateLocalTrans = dateLocalTrans;
    }
}
