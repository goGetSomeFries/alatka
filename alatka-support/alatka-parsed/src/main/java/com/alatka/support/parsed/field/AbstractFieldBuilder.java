package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.domain.DomainParsedFactory;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * {@link FieldBuilder} 抽象类，实现序列化/反序列化方法，定义各个类型转换抽象方法
 *
 * @author ybliu
 * @see FieldBuilder
 */
public abstract class AbstractFieldBuilder implements FieldBuilder {

    protected MessageDefinition messageDefinition;

    /**
     * java类型数据转换字节数组（字符串）
     *
     * @param value           java类型数据
     * @param fieldDefinition {@link FieldDefinition}
     * @return 转换后字符串
     */
    protected abstract String fromObject(Object value, FieldDefinition fieldDefinition);

    /**
     * 报文域字节数组转换java类型对象
     *
     * @param bytes           报文域字节数组
     * @param fieldDefinition {@link FieldDefinition}
     * @return 转化后java类型对象
     */
    protected abstract Object toObject(byte[] bytes, FieldDefinition fieldDefinition);

    @Override
    public byte[] serialize(Object instance, FieldDefinition fieldDefinition) {
        // 1.获取instance属性值
        Object value = this.getValue(instance, fieldDefinition);
        // 2.属性值转换为字节数组
        byte[] bytes = this.fromObject(value, fieldDefinition).getBytes(messageDefinition.getCharset());
        // 3.字节数组包装成定义格式报文域
        return DomainParsedFactory.getInstance(instance, this.messageDefinition, fieldDefinition)
                .pack(bytes, fieldDefinition);
    }

    @Override
    public void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter) {
        // 1.解析报文域字节数组
        byte[] valueBytes = DomainParsedFactory.getInstance(instance, this.messageDefinition, fieldDefinition)
                .unpack(bytes, fieldDefinition, counter);
        // TODO bcd
        // 2.报文域类型转换
        Object value = this.toObject(valueBytes, fieldDefinition);
        // 3.属性赋值
        this.setValue(instance, fieldDefinition, value);
    }

    @Override
    public int getOrder() {
        return 0;
    }

    @Override
    public void setMessageDefinition(MessageDefinition messageDefinition) {
        this.messageDefinition = messageDefinition;
    }

    /**
     * 根据{@link FieldDefinition}，获取数据对象属性值
     *
     * @param instance   取值对象
     * @param definition {@link FieldDefinition}
     * @return 值
     */
    private Object getValue(Object instance, FieldDefinition definition) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByName(definition.getName());
        }
        return ClassUtil.getFieldValue(instance, definition.getName());
    }

    /**
     * 根据{@link FieldDefinition}，赋值数据对象对应属性
     *
     * @param instance   被赋值对象
     * @param definition {@link FieldDefinition}
     * @param value      值
     */
    private void setValue(Object instance, FieldDefinition definition, Object value) {
        if (instance instanceof MessageHolder) {
            ((MessageHolder) instance).put(definition, value);
        } else {
            ClassUtil.setFieldValue(instance, definition.getName(), value);
        }
    }
}
