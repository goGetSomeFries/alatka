package com.alatka.support.parsed.context;

/**
 * 8583报文域定义类
 */
public class IsoSubFieldDefinition extends IsoFieldDefinition {

    private Integer subDomainNo;
    private String tag;

    /**
     * 子域序号
     */
    public Integer getSubDomainNo() {
        return subDomainNo;
    }

    public void setSubDomainNo(Integer subDomainNo) {
        this.subDomainNo = subDomainNo;
    }

    /**
     * 标签
     */
    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

}
