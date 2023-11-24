package com.alatka.support.parsed.holder;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ybliu
 */
public class MessageHolder {

    private Map<FieldDefinition, Object> valueMap = new HashMap<>();
    private Map<String, FieldDefinition> nameMap = new HashMap<>();
    private Map<String, FieldDefinition> domainNoMap = new HashMap<>();


    public void put(FieldDefinition definition, Object value) {
        Integer domainNo = definition.getDomainNo();
        Integer subDomainNo = definition instanceof IsoFieldDefinition ? ((IsoFieldDefinition) definition).getSubDomainNo() : null;

        this.domainNoMap.put(domainNo.toString().concat(subDomainNo == null ? "" : ".".concat(subDomainNo.toString())), definition);
        this.nameMap.put(definition.getName(), definition);
        this.valueMap.put(definition, value);
    }

    public <T> T getByName(String name) {
        FieldDefinition definition = this.nameMap.get(name);
        if (definition == null) {
            return null;
        }
        return (T) this.valueMap.get(definition);
    }

    public <T> T getByDomainNo(Integer domainNo) {
        return this.getByDomainNo(domainNo, null);
    }

    public <T> T getByDomainNo(Integer domainNo, Integer subDomainNo) {
        FieldDefinition definition =
                this.domainNoMap.get(domainNo.toString().concat(subDomainNo == null ? "" : ".".concat(subDomainNo.toString())));
        if (definition == null) {
            return null;
        }
        return (T) this.valueMap.get(definition);
    }

}
