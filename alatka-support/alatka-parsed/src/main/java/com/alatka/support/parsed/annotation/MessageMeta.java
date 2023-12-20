package com.alatka.support.parsed.annotation;

import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.MessageHolder;

import java.lang.annotation.*;

/**
 * 报文解析定义模板
 *
 * @author ybliu
 * @see FixedFieldMeta
 * @see IsoFieldMeta
 * @see MessageDefinition
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface MessageMeta {

    /**
     * 8583/fixed
     * {@link MessageDefinition#setType(MessageDefinition.Type)}
     */
    MessageDefinition.Type type();

    /**
     * 8583: visa/jcb/master/cups...<br>
     * fixed: 0305...
     * {@link MessageDefinition#setGroup(String)}
     */
    String group();

    /**
     * 报文标识
     * {@link MessageDefinition#setCode(String)}
     */
    String code();

    /**
     * {@link MessageDefinition#setDomain(String)}
     */
    String domain() default "";

    /**
     * {@link MessageDefinition#setUsage(String)}
     */
    String usage() default "";

    /**
     * {@link MessageDefinition.Kind}
     */
    MessageDefinition.Kind kind() default MessageDefinition.Kind.none;

    /**
     * {@link MessageDefinition.DomainType}
     */
    MessageDefinition.DomainType domainType() default MessageDefinition.DomainType.NONE;

    /**
     * 报文头解析模板
     * {@link MessageDefinition#setHeader(MessageDefinition)}
     */
    Class<?> header() default Class.class;

    /**
     * true: 使用 {@link MessageHolder} 对象，作为报文解析后的容器<br>
     * false: 使用注解定义类的对象，作为报文解析后的容器
     * {@link MessageDefinition#setHolder(Class)}
     */
    boolean customize() default false;

    /**
     * 字符集
     * {@link MessageDefinition#setCharset(String)}
     */
    String charset() default "GB18030";

    /**
     * 备注
     * {@link MessageDefinition#setRemark(String)}
     */
    String remark() default "";
}
