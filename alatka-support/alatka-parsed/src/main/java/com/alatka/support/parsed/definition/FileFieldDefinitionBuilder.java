package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.FileUtil;
import com.alatka.support.parsed.util.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public abstract class FileFieldDefinitionBuilder extends AbstractFieldDefinitionBuilder<Path> {

    private String classpath;

    public FileFieldDefinitionBuilder(String classpath) {
        this.classpath = classpath;
    }

    @Override
    protected <S extends FieldDefinition> List<S> doBuild(Path source) {
        try {
            byte[] bytes = Files.readAllBytes(source);
            return JsonUtil.buildList(bytes, type());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Factors buildFactors(Path source) {
        String[] arr = source.getFileName().toString().split("\\.");
        return new Factors(arr[2], arr[0], arr[1]);
    }

    @Override
    protected List<Path> getSources() {
        return FileUtil.getClasspathFiles(this.classpath, "*" + this.suffix());
    }

    protected abstract <S extends FieldDefinition> Class<S> type();

    protected abstract String suffix();

}
