package com.alatka.support.parsed.context;

/**
 * 固定格式报文域定义类
 */
public class FixedFieldDefinition extends FieldDefinition {

    private Integer offset;
    private Integer listSize;

    /**
     * 偏移量
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    /**
     * 集合个数
     */
    public Integer getListSize() {
        return listSize;
    }

    public void setListSize(Integer listSize) {
        this.listSize = listSize;
    }
}