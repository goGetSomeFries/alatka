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
        header = IsoCupsHeader.class,
        kind = MessageDefinition.Kind.payload,
        remark = "银联8583报文体")
public class CupsPayload {

    @IsoFieldMeta(domainNo = 0, fixed = true, length = 4, remark = "报文类型")
    private String messageType;
    @IsoFieldMeta(domainNo = 1, fixed = true, length = 16, remark = "位图", parseType = FieldDefinition.ParseType.BINARY)
    private Map<Integer, Boolean> bitmap;
    @IsoFieldMeta(domainNo = 2, fixed = false, length = 2, maxLength = 19, remark = "主账号")
    private String primaryAcctNum;
    @IsoFieldMeta(domainNo = 3, fixed = true, length = 6, remark = "交易处理码")
    private String processingCode;
    @IsoFieldMeta(domainNo = 4, fixed = true, length = 12, remark = "交易金额")
    private Long amtTrans;
    @IsoFieldMeta(domainNo = 5, fixed = true, length = 12, remark = "清算金额")
    private Long amtSettlmt;
    @IsoFieldMeta(domainNo = 6, fixed = true, length = 12, remark = "持卡人扣账金额")
    private Long amtCdhldrBil;
    @IsoFieldMeta(domainNo = 7, fixed = true, length = 10, remark = "交易传输时间", pattern = "MMddhhmmss")
    private LocalDateTime transmsnDateTime;
    @IsoFieldMeta(domainNo = 9, fixed = true, length = 8, remark = "清算汇率")
    private Integer convRateSettlmt;
    @IsoFieldMeta(domainNo = 10, fixed = true, length = 8, remark = "持卡人扣账汇率")
    private Integer convRateCdhldrBil;
    @IsoFieldMeta(domainNo = 11, fixed = true, length = 6, remark = "系统跟踪号")
    private Integer sysTraceAuditNum;
    @IsoFieldMeta(domainNo = 12, fixed = true, length = 6, remark = "受卡方所在地时间", pattern = "hhmmss")
    private LocalTime timeLocalTrans;
    @IsoFieldMeta(domainNo = 13, fixed = true, length = 4, remark = "受卡方所在地日期", pattern = "MMdd")
    private MonthDay dateLocalTrans;
    @IsoFieldMeta(domainNo = 63, fixed = false, length = 3, maxLength = 512, existSubdomain = true, subdomainType = MessageDefinition.DomainType.ULV, remark = "金融网络数据")
    private byte[] finaclNetData;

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

    public Long getAmtTrans() {
        return amtTrans;
    }

    public void setAmtTrans(Long amtTrans) {
        this.amtTrans = amtTrans;
    }

    public Long getAmtSettlmt() {
        return amtSettlmt;
    }

    public void setAmtSettlmt(Long amtSettlmt) {
        this.amtSettlmt = amtSettlmt;
    }

    public Long getAmtCdhldrBil() {
        return amtCdhldrBil;
    }

    public void setAmtCdhldrBil(Long amtCdhldrBil) {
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

    public byte[] getFinaclNetData() {
        return finaclNetData;
    }

    public void setFinaclNetData(byte[] finaclNetData) {
        this.finaclNetData = finaclNetData;
    }
}
