package com.alatka.support.parsed.context;

import java.util.Objects;

/**
 * 8583报文域定义类
 */
public class IsoFieldDefinition extends FieldDefinition {

    private Integer maxLength;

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

    @Override
    public String toString() {
        return "IsoFieldDefinition{"
                + String.join(":", getDomainNo().toString(), getName(), getLength().toString())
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
                && Objects.equals(getStatus(), that.getStatus());

    }

    @Override
    public int hashCode() {
        // TODO
        return Objects.hash(getDomainNo(), maxLength, getLength(),
                getClazz(), getPattern(), getFixed(), getStatus(), getName());
    }
}
