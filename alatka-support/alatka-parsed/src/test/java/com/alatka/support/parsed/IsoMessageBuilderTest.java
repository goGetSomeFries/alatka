package com.alatka.support.parsed;

import com.alatka.support.parsed.definition.IsoYamlMessageDefinitionBuilder;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.message.MessageBuilder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class IsoMessageBuilderTest {

    @BeforeAll
    public static void beforeAll() {
        new IsoYamlMessageDefinitionBuilder().build();
    }

    @Test
    public void test01() {
        String key = "iso:cups:test:header";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(1, 46);
        instance.put(2, "10000001");
        instance.put(3, 1024);
        instance.put(4, "wroieqruei");
        instance.put(5, "dajfkdlsja");
        instance.put(6, new byte[]{0, 0, 0});
        instance.put(7, "00000000");
        instance.put(8, "qazwsxed");
        instance.put(9, "00000000");
        instance.put(10, "00000");

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void test02() {
        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(2, "6225880155238798");
        instance.put(3, "000000");

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);

    }

}
