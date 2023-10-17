package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.property.HandlerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.core.convert.converter.Converter;
import org.springframework.integration.transformer.MessageTransformingHandler;
import org.springframework.integration.transformer.PayloadTypeConvertingTransformer;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * @author ybliu
 */
public class TransformerBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<HandlerProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "transformer";

    private final Map<String, Function<Map<String, String>, Converter<?, ?>>> map = new HashMap<>();

    private static final String KEY_TYPE = "type";
    private static final String KEY_CHARSET = "charset";

    @Override
    protected BeanDefinitionBuilder doRegister(HandlerProperty param) {
        PayloadTypeConvertingTransformer transformer = new PayloadTypeConvertingTransformer<>();
        transformer.setConverter(this.map.get(param.getParams().get(KEY_TYPE)).apply(param.getParams()));

        return BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), () -> new MessageTransformingHandler(transformer))
                .addConstructorArgValue(transformer);
    }

    @Override
    protected Class<MessageTransformingHandler> beanClass() {
        return MessageTransformingHandler.class;
    }

    @Override
    public void afterPropertiesSet() {
        super.afterPropertiesSet();
        this.map.put("stringToBytes", params ->
                (String payload) -> payload.getBytes(Charset.forName(params.get(KEY_CHARSET))));
        this.map.put("bytesToString", params ->
                (byte[] payload) -> new String(payload, Charset.forName(params.get(KEY_CHARSET))));
    }
}
