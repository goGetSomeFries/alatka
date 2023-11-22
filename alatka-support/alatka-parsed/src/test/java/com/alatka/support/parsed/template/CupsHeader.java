package com.alatka.support.parsed.template;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

@MessageMeta(
        type = MessageDefinition.Type.iso,
        group = "cups",
        code = "test",
        kind = MessageDefinition.Kind.header,
        remark = "银联8583报文头")
public class CupsHeader {

    @IsoFieldMeta(index = 0, domainNo = 1, fixed = true, length = 1, remark = "头长度", domainType = FieldDefinition.DomainType.BINARY)
    private Integer headerLength;
    @IsoFieldMeta(index = 1, domainNo = 2, fixed = true, length = 1, remark = "头标识和版本号", domainType = FieldDefinition.DomainType.BINARY)
    private String version;
    @IsoFieldMeta(index = 2, domainNo = 3, fixed = true, length = 4, remark = "报文长度")
    private Integer messageLength;
    @IsoFieldMeta(index = 3, domainNo = 4, fixed = true, length = 11, remark = "目的ID")
    private String destinationId;
    @IsoFieldMeta(index = 4, domainNo = 5, fixed = true, length = 11, remark = "源ID")
    private String sourceId;
    @IsoFieldMeta(index = 5, domainNo = 6, fixed = true, length = 3, remark = "保留使用")
    private String reserved;
    @IsoFieldMeta(index = 6, domainNo = 7, fixed = true, length = 1, remark = "批次号", domainType = FieldDefinition.DomainType.BINARY)
    private String batchNum;
    @IsoFieldMeta(index = 7, domainNo = 8, fixed = true, length = 8, remark = "交易信息")
    private String transInfo;
    @IsoFieldMeta(index = 8, domainNo = 9, fixed = true, length = 1, remark = "用户信息", domainType = FieldDefinition.DomainType.BINARY)
    private String userInfo;
    @IsoFieldMeta(index = 9, domainNo = 10, fixed = true, length = 5, remark = "拒绝码")
    private String rejectCode;

    public Integer getHeaderLength() {
        return headerLength;
    }

    public void setHeaderLength(Integer headerLength) {
        this.headerLength = headerLength;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Integer getMessageLength() {
        return messageLength;
    }

    public void setMessageLength(Integer messageLength) {
        this.messageLength = messageLength;
    }

    public String getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(String destinationId) {
        this.destinationId = destinationId;
    }

    public String getSourceId() {
        return sourceId;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public String getReserved() {
        return reserved;
    }

    public void setReserved(String reserved) {
        this.reserved = reserved;
    }

    public String getBatchNum() {
        return batchNum;
    }

    public void setBatchNum(String batchNum) {
        this.batchNum = batchNum;
    }

    public String getTransInfo() {
        return transInfo;
    }

    public void setTransInfo(String transInfo) {
        this.transInfo = transInfo;
    }

    public String getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(String userInfo) {
        this.userInfo = userInfo;
    }

    public String getRejectCode() {
        return rejectCode;
    }

    public void setRejectCode(String rejectCode) {
        this.rejectCode = rejectCode;
    }
}
