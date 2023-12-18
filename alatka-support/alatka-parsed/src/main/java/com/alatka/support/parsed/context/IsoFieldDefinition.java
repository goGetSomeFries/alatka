package com.alatka.support.parsed.context;

import java.util.Objects;

/**
 * 8583报文域定义类
 *
 * @author ybliu
 */
public class IsoFieldDefinition extends FieldDefinition {

    /**
     * TODO
     */
    private String aliasName;
    /**
     * 最大长度<br>
     * {@link IsoFieldDefinition#getFixed()} = true：{@link IsoFieldDefinition#getLength()} = {@link IsoFieldDefinition#maxLength}<br>
     * {@link IsoFieldDefinition#getFixed()} = false：数据最大长度
     */
    private Integer maxLength;

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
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
                && Objects.equals(getExistSubdomain(), that.getExistSubdomain())
                && Objects.equals(getMessageDefinitionMap(), that.getMessageDefinitionMap())
                && Objects.equals(getStatus(), that.getStatus());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDomainNo(), maxLength, getExistSubdomain(), getMessageDefinitionMap(),
                getLength(), getClazz(), getPattern(), getFixed(), getStatus(), getName(),
                getPageMessageDefinition(), getPageSizeName());
    }
}
