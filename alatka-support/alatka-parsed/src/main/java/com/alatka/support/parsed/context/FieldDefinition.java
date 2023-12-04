package com.alatka.support.parsed.context;

import com.alatka.support.parsed.util.ClassUtil;

/**
 * 报文域定义类
 *
 * @author ybliu
 */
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
    private DomainType domainType;
    private FieldType fieldType;

    public enum DomainType {
        ASCII, BCD, BINARY, NONE
    }

    public enum FieldType {
        STRING(" ", FieldType.DIRECTION_R, null),
        NUMBER("0", FieldType.DIRECTION_L, null),
        NONE(null, null, null);

        public static final String DIRECTION_R = "R";
        public static final String DIRECTION_L = "L";

        private final String fillChar;
        private final String direction;
        private final String specialChar;

        FieldType(String fillChar, String direction, String specialChar) {
            this.fillChar = fillChar;
            this.direction = direction;
            this.specialChar = specialChar;
        }

        public String getFillChar() {
            return fillChar;
        }

        public String getDirection() {
            return direction;
        }

        public String getSpecialChar() {
            return specialChar;
        }
    }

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
     * 域序号/8583子域tag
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
        this.clazz = ClassUtil.forName(clazz);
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
     * 字段域解析类型
     */
    public DomainType getDomainType() {
        return domainType;
    }

    public void setDomainType(DomainType domainType) {
        this.domainType = domainType;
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

    /**
     * 字段类型
     *
     * @see FieldType
     */
    public FieldType getFieldType() {
        return fieldType;
    }

    public void setFieldType(FieldType fieldType) {
        this.fieldType = fieldType;
    }
}
