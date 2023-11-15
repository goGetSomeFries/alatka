package com.alatka.support.parsed;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MessageBuilderTest {

    @Test
    public void test() {
        byte[] bytes = new byte[16];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = Byte.valueOf("3");
        }
        String s = new BigInteger(1, bytes).toString(2);
        String result = IntStream.range(0, bytes.length * 8 - s.length()).mapToObj(i -> "0").collect(Collectors.joining(""));

        System.out.println(result.split("").length);

    }
}
