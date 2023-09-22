package com.alatka.framework.tool.parsed.context;

/**
 * 解析字段所需条件
 *
 * @author ybliu
 */
public class FieldMeta {

    /**
     * 字段类型
     */
    private FieldType fieldType;
    /**
     * 日期格式（若为日期类型）
     */
    private String datePattern;
    /**
     * 数据非空
     */
    private boolean required;
    /**
     * 是否抛出异常
     */
    private boolean thrown;
    /**
     * 是否变长域
     */
    private boolean unfixed;


    /**
     * 字段类型
     */
    public enum FieldType {
        STRING(Direction.R, " ", null),
        NUMBER(Direction.L, "0", "-"),
        DATE(Direction.R, "0", null),
        BOOLEAN(Direction.R, " ", null),
        LIST(null, null, null),
        NONE(null, null, null);

        public enum Direction {
            L, R;
        }

        /**
         * 填充方向
         */
        private Direction direction;
        /**
         * 填充字符
         */
        private String fillChar;
        /**
         * 特殊字符
         */
        private String specialChar;

        FieldType(Direction direction, String fillChar, String specialChar) {
            this.direction = direction;
            this.fillChar = fillChar;
            this.specialChar = specialChar;
        }
    }
}
