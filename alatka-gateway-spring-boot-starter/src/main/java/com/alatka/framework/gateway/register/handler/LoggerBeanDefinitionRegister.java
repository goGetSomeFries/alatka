package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.property.HandlerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.integration.expression.ExpressionUtils;
import org.springframework.integration.expression.FunctionExpression;
import org.springframework.messaging.Message;

import java.util.Map;
import java.util.function.Function;

public class LoggerBeanDefinitionRegister extends ServiceActivatorBeanDefinitionRegister<HandlerProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "logger";

    private EvaluationContext evaluationContext = ExpressionUtils.createStandardEvaluationContext();

    private ExpressionParser expressionParser = new SpelExpressionParser();

    private Expression expression;

    private Level level;

    private static final String KEY_EXPRESSION = "expression";
    private static final String KEY_LEVEL = "level";

    public enum Level {
        ERROR, WARN, INFO, DEBUG, TRACE
    }

    @Override
    protected Message<?> processMessage(Message<?> message, HandlerProperty param) {
        String output = String.valueOf(expression.getValue(evaluationContext, message));
        switch (this.level) {
            case ERROR:
                logger.error(output);
                break;
            case WARN:
                logger.warn(output);
                break;
            case INFO:
                logger.info(output);
                break;
            case DEBUG:
                logger.debug(output);
                break;
            case TRACE:
                logger.trace(output);
                break;
            default:
                throw new IllegalStateException("Level '" + this.level + "' is not supported");
        }
        return message;
    }

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, HandlerProperty param) {
        super.postRegister(builder, param);
        Map<String, String> params = param.getParams();
        if (params != null && params.containsKey(KEY_EXPRESSION)) {
            expression = expressionParser.parseExpression(params.get(KEY_EXPRESSION));
        } else {
            expression = new FunctionExpression<Message<?>>(Function.identity());
        }

        if (params != null && params.containsKey(KEY_LEVEL)) {
            level = Level.valueOf(params.get(KEY_LEVEL).toUpperCase());
        } else {
            level = Level.INFO;
        }

    }
}
