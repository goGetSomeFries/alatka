package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.MessageDefinitionUtil;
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
import java.util.stream.Stream;

/**
 * yaml文件报文定义解析器
 *
 * @author ybliu
 * @see AbstractMessageDefinitionBuilder
 */
public abstract class YamlMessageDefinitionBuilder extends AbstractMessageDefinitionBuilder<Path> {

    private static final String YAML_ROOT_NAME = "alatka.parsed";

    private final String classpath;

    public YamlMessageDefinitionBuilder(String classpath) {
        this.classpath = classpath;
    }

    @Override
    protected <S extends FieldDefinition> List<S> buildFieldDefinitions(MessageDefinition definition, Path source) {
        Map<String, Object> yaml = YamlUtil.getMap(source.toFile(), YAML_ROOT_NAME, Object.class);
        Map<String, Object> message = (Map<String, Object>) yaml.get("message");
        MessageDefinition.Kind kind = definition.getKind();

        List<Map<String, Object>> list;
        if (kind == MessageDefinition.Kind.subPayload) {
            Map<String, Object> subPayload = (Map<String, Object>) message.get(kind.name());
            list = (List<Map<String, Object>>) subPayload.get(definition.getDomain());
        } else {
            list = (List<Map<String, Object>>) message.get(kind.name());
        }

        return list.stream()
                .map(map -> JsonUtil.mapToObject(map, fieldDefinitionClass()))
                .map(entity -> (S) entity)
                .peek(fieldDefinition -> this.postBuildFieldDefinition(definition, fieldDefinition))
                .collect(Collectors.toList());
    }

    @Override
    protected List<MessageDefinition> buildMessageDefinitions(Path source) {
        String[] array = source.getFileName().toString().split("\\.");
        Map<String, Object> yaml = YamlUtil.getMap(source.toFile(), YAML_ROOT_NAME, Object.class);

        return Arrays.stream(MessageDefinition.Kind.values())
                .filter(kind -> yaml.containsKey("message"))
                .filter(kind -> {
                    Map<String, Object> message = (Map<String, Object>) yaml.get("message");
                    return message.containsKey(kind.name());
                }).flatMap(kind -> {
                    if (kind == MessageDefinition.Kind.subPayload) {
                        Map<String, Object> message = (Map<String, Object>) yaml.get("message");
                        Map<String, Object> subPayload = (Map<String, Object>) message.get(kind.name());
                        return subPayload.keySet().stream().map(domain -> buildMessageDefinition(array, kind, domain, yaml));
                    }
                    return Stream.of(buildMessageDefinition(array, kind, null, yaml));
                }).peek(definition -> {
                    if (definition.getKind() == MessageDefinition.Kind.payload ||
                            definition.getKind() == MessageDefinition.Kind.request ||
                            definition.getKind() == MessageDefinition.Kind.response) {

                        MessageDefinition headerKey = new MessageDefinition();
                        headerKey.setType(definition.getType());
                        headerKey.setGroup(definition.getGroup());
                        headerKey.setCode(definition.getCode());
                        headerKey.setKind(MessageDefinition.Kind.header);
                        MessageDefinition header = MessageDefinitionContext.getInstance()
                                .messageDefinition(MessageDefinitionUtil.generateIdentity(headerKey));
                        definition.setHeader(header);
                    }
                }).collect(Collectors.toList());
    }

    private MessageDefinition buildMessageDefinition(String[] array,
                                                     MessageDefinition.Kind kind,
                                                     String domain,
                                                     Map<String, Object> yaml) {
        MessageDefinition definition = new MessageDefinition();
        definition.setType(MessageDefinition.Type.valueOf(array[2]));
        definition.setGroup(array[0]);
        definition.setCode(array[1]);
        definition.setKind(kind);
        definition.setDomain(domain);
        definition.setHolder(yaml.get("holder") == null ?
                MessageHolder.class : ClassUtil.forName(yaml.get("holder").toString()));
        definition.setCharset(yaml.get("charset") == null ? "GBK" : yaml.get("charset").toString());
        definition.setRemark(yaml.get("remark") == null ? null : yaml.get("remark").toString());
        return definition;

    }

    @Override
    protected List<Path> getSources() {
        return FileUtil.getClasspathFiles(this.classpath, "*" + this.fileSuffix());
    }

    /**
     * {@link FieldDefinition}后处理器
     *
     * @param definition      {@link MessageDefinition}
     * @param fieldDefinition {@link FieldDefinition}
     */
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
     * @return yaml配置文件后缀
     */
    protected abstract String fileSuffix();

}
