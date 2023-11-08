package com.alatka.support.parsed.context;

import java.util.Objects;

public class IsoFieldDefinition extends FieldDefinition {

    private Integer domainNo;
    private Integer maxLength;
    private Boolean parsed;
    private Integer subDomainNo;
    private String tag;

    /**
     * {@link IsoFieldDefinition#getFixed()} = true：字段字节长度<br>
     * {@link IsoFieldDefinition#getFixed()} = false：数据元字节长度
     */
    @Override
    public Integer getLength() {
        return super.getLength();
    }

    /**
     * 域序号
     */
    public Integer getDomainNo() {
        return domainNo;
    }

    public void setDomainNo(Integer domainNo) {
        this.domainNo = domainNo;
    }

    /**
     * 最大长度<br>
     * {@link IsoFieldDefinition#getFixed()} = true：{@link IsoFieldDefinition#getLength()} = {@link IsoFieldDefinition#maxLength}<br>
     * {@link IsoFieldDefinition#getFixed()} = false：数据最大长度
     */
    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }

    /**
     * 是否解析
     */
    public Boolean getParsed() {
        return parsed;
    }

    public void setParsed(Boolean parsed) {
        this.parsed = parsed;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IsoFieldDefinition)) {
            return false;
        }
        IsoFieldDefinition that = (IsoFieldDefinition) o;
        return Objects.equals(domainNo, that.domainNo)
                && Objects.equals(maxLength, that.maxLength)
                && Objects.equals(subDomainNo, that.subDomainNo)
                && Objects.equals(tag, that.tag)
                && Objects.equals(getLength(), that.getLength())
                && Objects.equals(getClazz(), that.getClazz())
                && Objects.equals(getPattern(), that.getPattern())
                && Objects.equals(getFixed(), that.getFixed())
                && Objects.equals(getStatus(), that.getStatus())
                && Objects.equals(getName(), that.getName());

    }

    @Override
    public int hashCode() {
        return Objects.hash(domainNo, maxLength, subDomainNo, tag, getLength(),
                getClazz(), getPattern(), getFixed(), getStatus(), getName());
    }
}
