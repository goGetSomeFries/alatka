package com.alatka.support.parsed.holder;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.util.HashMap;
import java.util.Map;

/**
 * TODO 内存开销
 *
 * @author ybliu
 */
public class MessageHolder {

    private Map<FieldDefinition, Object> valueMap = new HashMap<>();
    private Map<String, FieldDefinition> nameMap = new HashMap<>();
    private Map<Integer, FieldDefinition> domainNoMap = new HashMap<>();

    private String key;

    private MessageHolder() {
    }

    public static MessageHolder newInstance(String key) {
        MessageHolder messageHolder = new MessageHolder();
        messageHolder.key = key;
        return messageHolder;
    }

    public MessageHolder put(String name, Object value) {
        FieldDefinition definition = MessageDefinitionContext.getInstance().fieldDefinition(this.key, name);
        this.put(definition, value);
        return this;
    }

    public MessageHolder put(Integer domainNo, Object value) {
        FieldDefinition definition = MessageDefinitionContext.getInstance().fieldDefinition(this.key, domainNo);
        this.put(definition, value);
        return this;
    }

    public void put(FieldDefinition definition, Object value) {
        this.domainNoMap.put(definition.getDomainNo(), definition);
        this.nameMap.put(definition.getName(), definition);
        this.valueMap.put(definition, value);
    }

    public <T> T getByName(String name) {
        FieldDefinition definition = this.nameMap.get(name);
        return definition == null ? null : (T) this.valueMap.get(definition);
    }

    public <T> T getByDomainNo(Integer domainNo) {
        FieldDefinition definition = this.domainNoMap.get(domainNo);
        return definition == null ? null : (T) this.valueMap.get(definition);
    }

}
