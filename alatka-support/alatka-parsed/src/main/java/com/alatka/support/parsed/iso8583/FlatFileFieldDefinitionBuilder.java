package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FieldDefinition;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FlatFileFieldDefinitionBuilder extends AbstractFieldDefinitionBuilder {

    private List<Path> paths;
    private Charset charset = StandardCharsets.UTF_8;

    @Override
    public List<FieldDefinition> build() {
        this.paths.forEach(path -> {
            try {
                Files.readAllLines(path, charset);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        return null;
    }
}
