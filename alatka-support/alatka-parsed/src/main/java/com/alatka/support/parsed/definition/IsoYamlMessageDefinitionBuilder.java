package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

/**
 * 8583 yaml文件报文定义解析器
 *
 * @author ybliu
 * @see YamlMessageDefinitionBuilder
 * @see AbstractMessageDefinitionBuilder
 */
public class IsoYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public IsoYamlMessageDefinitionBuilder() {
        this("");
    }

    public IsoYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected void postBuildFieldDefinition(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        IsoFieldDefinition definition = (IsoFieldDefinition) fieldDefinition;
        if (definition.getLength() == null) {
            definition.setLength(Integer.MIN_VALUE);
        }
        if (definition.getFixed() && definition.getMaxLength() == null) {
            definition.setMaxLength(definition.getLength());
        }
    }

    @Override
    protected Class<?> fieldDefinitionClass() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected MessageDefinition.Type type() {
        return MessageDefinition.Type.iso;
    }
}
