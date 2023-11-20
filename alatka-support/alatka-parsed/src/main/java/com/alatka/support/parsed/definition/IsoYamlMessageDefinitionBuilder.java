package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

public class IsoYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public IsoYamlMessageDefinitionBuilder() {
        super("/");
    }

    public IsoYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected void postBuildFieldDefinition(MessageDefinition definition, FieldDefinition fieldDefinition) {
        // do nothing
    }

    @Override
    protected Class<IsoFieldDefinition> fieldDefinitionClass() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected String fileSuffix() {
        return ".8583.yml";
    }

}
