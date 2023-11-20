package com.alatka.support.parsed.context;

/**
 * 固定格式报文域定义类
 *
 * @author ybliu
 */
public class FixedFieldDefinition extends FieldDefinition {

    private Integer offset;
    private String pageSizeName;
    private MessageDefinition pageMessageDefinition;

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
     * 分页记录数字段名称
     */
    public String getPageSizeName() {
        return pageSizeName;
    }

    public void setPageSizeName(String pageSizeName) {
        this.pageSizeName = pageSizeName;
    }

    /**
     * 分页集合
     */
    public MessageDefinition getPageMessageDefinition() {
        return pageMessageDefinition;
    }

    public void setPageMessageDefinition(MessageDefinition pageMessageDefinition) {
        this.pageMessageDefinition = pageMessageDefinition;
    }
}