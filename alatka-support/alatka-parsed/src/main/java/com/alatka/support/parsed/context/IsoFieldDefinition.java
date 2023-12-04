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

    private Integer maxLength;
    private Boolean existSubdomain = Boolean.FALSE;
    private Map<String, MessageDefinition> usageMap;
    private MessageDefinition.DomainType subdomainType;

    /**
     * {@link IsoFieldDefinition#getFixed()} = true：字段字节长度<br>
     * {@link IsoFieldDefinition#getFixed()} = false：数据元字节长度
     */
    @Override
    public Integer getLength() {
        return super.getLength();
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
                getDomainNo().toString(),
                getName(),
                getLength().toString())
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
        // TODO
        return Objects.equals(getDomainNo(), that.getDomainNo())
                && Objects.equals(getName(), that.getName())
                && Objects.equals(getClazz(), that.getClazz())
                && Objects.equals(getPattern(), that.getPattern())
                && Objects.equals(getFixed(), that.getFixed())
                && Objects.equals(getLength(), that.getLength())
                && Objects.equals(maxLength, that.maxLength)
                && Objects.equals(existSubdomain, that.existSubdomain)
                && Objects.equals(usageMap, that.usageMap)
                && Objects.equals(getStatus(), that.getStatus());

    }

    @Override
    public int hashCode() {
        // TODO
        return Objects.hash(getDomainNo(), maxLength, existSubdomain, usageMap, getLength(),
                getClazz(), getPattern(), getFixed(), getStatus(), getName());
    }
}
