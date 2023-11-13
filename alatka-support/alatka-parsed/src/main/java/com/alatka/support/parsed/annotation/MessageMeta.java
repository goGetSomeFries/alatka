package com.alatka.support.parsed.annotation;

import java.lang.annotation.*;

/**
 * 报文解析定义模板
 *
 * @author ybliu
 * @see FixedFieldMeta
 * @see IsoFieldMeta
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface MessageMeta {

    /**
     * 8583/fixed
     */
    String type();

    /**
     * 8583: visa/jcb/master/cups...<br>
     * fixed:
     */
    String group();

    /**
     * 报文标识
     */
    String code();

    /**
     * true: 使用 {@link com.alatka.support.parsed.MessageHolder} 对象，作为报文解析后的容器<br>
     * false: 使用注解定义类的对象，作为报文解析后的容器
     */
    boolean customize() default false;

    /**
     * 字符集
     */
    String charset() default "GBK";

    /**
     * 备注
     */
    String remark() default "";
}
