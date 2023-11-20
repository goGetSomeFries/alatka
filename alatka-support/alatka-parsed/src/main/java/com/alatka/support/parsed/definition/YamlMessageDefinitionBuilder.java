package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.util.ClassUtil;
import com.alatka.support.parsed.util.FileUtil;
import com.alatka.support.parsed.util.JsonUtil;
import com.alatka.support.parsed.util.YamlUtil;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * yaml文件报文定义解析器
 *
 * @author ybliu
 */
public abstract class YamlMessageDefinitionBuilder extends AbstractMessageDefinitionBuilder<Path> {

    private static final String YAML_ROOT_NAME = "alatka.parsed";

    private String classpath;

    public YamlMessageDefinitionBuilder(String classpath) {
        this.classpath = classpath;
    }

    @Override
    protected <S extends FieldDefinition> List<S> buildFieldDefinitions(MessageDefinition definition, Path source) {
        Map<String, Object> yaml = YamlUtil.getMap(source.toFile(), YAML_ROOT_NAME, Object.class);
        List<Map<String, Object>> payload = (List<Map<String, Object>>) yaml.get(definition.getKind().name());
        return payload.stream()
                .map(map -> JsonUtil.mapToObject(map, fieldDefinitionClass()))
                .map(entity -> (S) entity)
                .peek(fieldDefinition -> this.postBuildFieldDefinition(definition, fieldDefinition))
                .collect(Collectors.toList());
    }

    @Override
    protected List<MessageDefinition> buildMessageDefinitions(Path source) {
        String[] arr = source.getFileName().toString().split("\\.");
        Map<String, Object> yaml = YamlUtil.getMap(source.toFile(), YAML_ROOT_NAME, Object.class);
        return Arrays.stream(MessageDefinition.Kind.values())
                .filter(kind -> yaml.containsKey(kind.name()))
                .map(kind -> {
                    MessageDefinition definition = new MessageDefinition();
                    definition.setType(arr[2]);
                    definition.setGroup(arr[0]);
                    definition.setCode(arr[1]);
                    definition.setKind(kind);
                    definition.setHolder(yaml.get("holder") == null ?
                            MessageHolder.class : ClassUtil.forName(yaml.get("holder").toString()));
                    definition.setCharset(yaml.get("charset") == null ? "GBK" : yaml.get("charset").toString());
                    definition.setRemark(yaml.get("remark") == null ? null : yaml.get("remark").toString());
                    return definition;
                }).collect(Collectors.toList());
    }

    @Override
    protected List<Path> getSources() {
        return FileUtil.getClasspathFiles(this.classpath, "*" + this.fileSuffix());
    }

    protected abstract void postBuildFieldDefinition(MessageDefinition definition, FieldDefinition fieldDefinition);

    /**
     * get {@link FieldDefinition} type
     *
     * @param <S> {@link FieldDefinition}
     * @return {@link FieldDefinition} type
     */
    protected abstract <S extends FieldDefinition> Class<S> fieldDefinitionClass();

    /**
     * yaml配置文件后缀
     *
     * @return
     */
    protected abstract String fileSuffix();

}
