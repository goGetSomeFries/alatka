package com.alatka.support.parsed.definition;

public class FixedFieldDefinition extends FieldDefinition {

    private Integer offset;

    /**
     * 偏移量
     */
    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }
}