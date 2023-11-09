package com.alatka.support.parsed.context;

public class FieldDefinition {

    private Integer index;
    private Integer domainNo;
    private String name;
    private Class<?> clazz;
    private String pattern;
    private Boolean fixed;
    private Integer length;
    private String remark;
    private Integer status;

    /**
     * 字段索引
     */
    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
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
     * 字段名称
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * 字段java类型
     */
    public Class<?> getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        try {
            this.clazz = Class.forName(clazz);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void setOriginClass(Class<?> clazz) {
        this.clazz = clazz;
    }

    /**
     * 字段值格式
     */
    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    /**
     * 是否定长
     */
    public Boolean getFixed() {
        return fixed;
    }

    public void setFixed(Boolean fixed) {
        this.fixed = fixed;
    }

    /**
     * 长度
     */
    public Integer getLength() {
        return length;
    }

    public void setLength(Integer length) {
        this.length = length;
    }

    /**
     * 备注
     */
    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * 状态
     */
    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
