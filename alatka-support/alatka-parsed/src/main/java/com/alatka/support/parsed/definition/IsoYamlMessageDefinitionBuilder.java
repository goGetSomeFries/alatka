package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.IsoSubFieldDefinition;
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
        if (definition.getFixed() && definition.getMaxLength() == null) {
            definition.setMaxLength(definition.getLength());
        }
    }

    @Override
    protected Class<?> fieldDefinitionClass(MessageDefinition.Kind kind) {
        return kind == MessageDefinition.Kind.subPayload ? IsoSubFieldDefinition.class : IsoFieldDefinition.class;
    }

    @Override
    protected String fileSuffix() {
        return ".iso.yml";
    }

}
