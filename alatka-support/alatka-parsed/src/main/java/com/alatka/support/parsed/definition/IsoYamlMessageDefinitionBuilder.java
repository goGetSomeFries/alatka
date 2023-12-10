package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.holder.MessageHolder;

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
        if (definition.getIndex() == null) {
            definition.setIndex(definition.getDomainNo());
        }
        if (definition.getExistSubdomain()) {
            if (definition.getClazz() == null) {
                definition.setOriginClass(MessageHolder.class);
            }
            MessageDefinition condition = messageDefinition.copy();
            condition.setKind(MessageDefinition.Kind.subPayload);
            String domain = messageDefinition.getKind() == MessageDefinition.Kind.subPayload ?
                    messageDefinition.getDomain().concat("_F").concat(definition.getDomainNo().toString()) :
                    "F".concat(definition.getDomainNo().toString());
            condition.setDomain(domain);
            List<MessageDefinition> list = MessageDefinitionContext.getInstance().messageDefinitionByFuzzy(condition);
            Map<String, MessageDefinition> map =
                    list.stream().collect(Collectors.toMap(d ->
                            d.getUsage().isEmpty() ? IsoFieldDefinition.SUBFIELD_KEY_DEFAULT : d.getUsage(), Function.identity()));
            definition.setUsageMap(map);
        }
    }

    @Override
    protected Class<?> fieldDefinitionClass() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected MessageDefinition.Type type() {
        return MessageDefinition.Type.iso;
    }
}
