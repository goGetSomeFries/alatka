package com.alatka.support.parsed.context;

import java.util.Map;
import java.util.Objects;

/**
 * 8583报文域定义类
 *
 * @author ybliu
 */
public class IsoFieldDefinition extends FieldDefinition {

    public static final String SUBFIELD_KEY_DEFAULT = "default";

    /**
     * 最大长度<br>
     * {@link IsoFieldDefinition#getFixed()} = true：{@link IsoFieldDefinition#getLength()} = {@link IsoFieldDefinition#maxLength}<br>
     * {@link IsoFieldDefinition#getFixed()} = false：数据最大长度
     */
    private Integer maxLength;
    /**
     * 是否是子域
     */
    private Boolean existSubdomain = Boolean.FALSE;
    /**
     * 使用标识映射{@link MessageDefinition}
     */
    private Map<String, MessageDefinition> usageMap;
    /**
     * 子域类型
     * {@link com.alatka.support.parsed.context.MessageDefinition.DomainType}
     */
    private MessageDefinition.DomainType subdomainType;

    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }

    public Boolean getExistSubdomain() {
        return existSubdomain;
    }

    public void setExistSubdomain(Boolean existSubdomain) {
        this.existSubdomain = existSubdomain;
    }

    public Map<String, MessageDefinition> getUsageMap() {
        return usageMap;
    }

    public void setUsageMap(Map<String, MessageDefinition> usageMap) {
        this.usageMap = usageMap;
    }

    public MessageDefinition.DomainType getSubdomainType() {
        return subdomainType;
    }

    public void setSubdomainType(MessageDefinition.DomainType subdomainType) {
        this.subdomainType = subdomainType;
    }

    @Override
    public String toString() {
        return "IsoFieldDefinition{" + String.join(":",
                "F" + getDomainNo(),
                getName(),
                getLength().toString(),
                getRemark())
                + "}";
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
        return Objects.equals(getDomainNo(), that.getDomainNo())
                && Objects.equals(getName(), that.getName())
                && Objects.equals(getClazz(), that.getClazz())
                && Objects.equals(getPattern(), that.getPattern())
                && Objects.equals(getFixed(), that.getFixed())
                && Objects.equals(getLength(), that.getLength())
                && Objects.equals(getPageMessageDefinition(), that.getPageMessageDefinition())
                && Objects.equals(getPageSizeName(), that.getPageSizeName())
                && Objects.equals(maxLength, that.maxLength)
                && Objects.equals(existSubdomain, that.existSubdomain)
                && Objects.equals(usageMap, that.usageMap)
                && Objects.equals(getStatus(), that.getStatus());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDomainNo(), maxLength, existSubdomain, usageMap, getLength(), getClazz(),
                getPattern(), getFixed(), getStatus(), getName(), getPageMessageDefinition(), getPageSizeName());
    }
}
