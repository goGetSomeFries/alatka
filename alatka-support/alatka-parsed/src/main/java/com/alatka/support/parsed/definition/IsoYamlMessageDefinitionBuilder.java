package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 8583 yaml文件报文定义解析器
 *
 * @author ybliu
 * @see YamlMessageDefinitionBuilder
 * @see AbstractMessageDefinitionBuilder
 */
public class IsoYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public IsoYamlMessageDefinitionBuilder() {
        this("");
    }

    public IsoYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected void postBuildFieldDefinition(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        IsoFieldDefinition definition = (IsoFieldDefinition) fieldDefinition;
        if (definition.getFixed() && definition.getMaxLength() == null) {
            definition.setMaxLength(definition.getLength());
        }
        if (definition.getExistSubDomain()) {
            MessageDefinition condition = messageDefinition.copy();
            condition.setKind(MessageDefinition.Kind.subPayload);
            condition.setDomain("F" + definition.getDomainNo());
            List<MessageDefinition> list = MessageDefinitionContext.getInstance().messageDefinitionByFuzzy(condition);
            Map<String, MessageDefinition> map =
                    list.stream().collect(Collectors.toMap(d -> {
                        String domain = d.getDomain();
                        return domain.indexOf(".") == -1 ? "" : domain.substring(domain.indexOf("."));
                    }, Function.identity()));
            definition.setSubFieldMessageDefinitionMap(map);
        }
    }

    @Override
    protected Class<?> fieldDefinitionClass() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected String fileSuffix() {
        return ".iso.yml";
    }

}
