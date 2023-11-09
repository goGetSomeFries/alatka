package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.IsoFieldDefinition;

public class IsoYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public IsoYamlMessageDefinitionBuilder() {
        super("/");
    }

    public IsoYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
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
