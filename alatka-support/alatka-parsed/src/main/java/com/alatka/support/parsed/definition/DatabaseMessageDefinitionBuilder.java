package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.List;

/**
 * TODO
 */
public abstract class DatabaseMessageDefinitionBuilder extends AbstractMessageDefinitionBuilder<Object> {

    @Override
    protected MessageDefinition buildMessageDefinition(Object source) {
        return null;
    }

    @Override
    protected <S extends FieldDefinition> List<S> buildFieldDefinitions(Object source) {
        return null;
    }

    @Override
    protected List<Object> getSources() {
        return null;
    }
}
