package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.IsoFieldDefinition;

public class IsoFileFieldDefinitionBuilder extends FileFieldDefinitionBuilder {

    public IsoFileFieldDefinitionBuilder() {
        super("/");
    }

    public IsoFileFieldDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected Class<IsoFieldDefinition> type() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected String suffix() {
        return ".8583";
    }

}
