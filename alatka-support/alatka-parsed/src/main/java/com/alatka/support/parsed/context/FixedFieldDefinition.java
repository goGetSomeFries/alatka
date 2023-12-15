package com.alatka.support.parsed.context;

import java.util.Objects;

/**
 * 固定格式报文域定义类
 *
 * @author ybliu
 */
public class FixedFieldDefinition extends FieldDefinition {

    @Override
    public String toString() {
        return "FixedFieldDefinition{" + String.join(":",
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
        if (!(o instanceof FixedFieldDefinition)) {
            return false;
        }
        FixedFieldDefinition that = (FixedFieldDefinition) o;
        return Objects.equals(getDomainNo(), that.getDomainNo())
                && Objects.equals(getName(), that.getName())
                && Objects.equals(getClazz(), that.getClazz())
                && Objects.equals(getPattern(), that.getPattern())
                && Objects.equals(getFixed(), that.getFixed())
                && Objects.equals(getLength(), that.getLength())
                && Objects.equals(getStatus(), that.getStatus())
                && Objects.equals(getPageSizeName(), that.getPageSizeName())
                && Objects.equals(getPageMessageDefinition(), that.getPageMessageDefinition());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDomainNo(), getPageSizeName(), getPageMessageDefinition(), getLength(),
                getClazz(), getPattern(), getFixed(), getStatus(), getName());
    }
}