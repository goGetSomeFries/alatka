package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FixedFieldDefinition;

public class FixedFileFieldDefinitionBuilder extends FileFieldDefinitionBuilder {

    public FixedFileFieldDefinitionBuilder() {
        super("/");
    }

    public FixedFileFieldDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected Class<FixedFieldDefinition> type() {
        return FixedFieldDefinition.class;
    }

    @Override
    protected String suffix() {
        return ".fixed";
    }
}
