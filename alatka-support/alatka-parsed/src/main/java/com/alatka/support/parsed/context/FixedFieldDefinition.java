package com.alatka.support.parsed.context;

import java.util.Objects;

/**
 * 固定格式报文域定义类
 *
 * @author ybliu
 */
public class FixedFieldDefinition extends FieldDefinition {

    /**
     * 分页记录数字段名称
     */
    private String pageSizeName;
    /**
     * 分页集合
     */
    private MessageDefinition pageMessageDefinition;

    public String getPageSizeName() {
        return pageSizeName;
    }

    public void setPageSizeName(String pageSizeName) {
        this.pageSizeName = pageSizeName;
    }

    public MessageDefinition getPageMessageDefinition() {
        return pageMessageDefinition;
    }

    public void setPageMessageDefinition(MessageDefinition pageMessageDefinition) {
        this.pageMessageDefinition = pageMessageDefinition;
    }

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
                && Objects.equals(pageSizeName, that.pageSizeName)
                && Objects.equals(pageMessageDefinition, that.pageMessageDefinition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDomainNo(), pageSizeName, pageMessageDefinition, getLength(),
                getClazz(), getPattern(), getFixed(), getStatus(), getName());
    }
}