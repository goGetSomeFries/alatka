package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;
import com.alatka.support.parsed.util.FileUtil;

import java.nio.file.Path;
import java.util.List;

public class JsonFieldDefinitionBuilder extends AbstractFieldDefinitionBuilder<Path> {

    private static final String FILE_SUFFIX = ".8583";
    private static final String TEMPLATE_FILE_SUFFIX = ".template.8583";

    @Override
    protected <S extends FieldDefinition> List<S> build(Path source) {
        return null;
    }

    @Override
    protected String generateIdentity(Path source) {
        return null;
    }

    @Override
    protected List<Path> getSources() {
        return FileUtil.getClasspathFile("/", "*" + FILE_SUFFIX);
    }

    @Override
    protected boolean isTemplate(Path source) {
        return source.endsWith(TEMPLATE_FILE_SUFFIX);
    }
}
