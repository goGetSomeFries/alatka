package com.alatka.framework.temp;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        StackTraceElement[] stackTrace = new RuntimeException().getStackTrace();
        Arrays.stream(stackTrace).forEach(System.out::println);
    }
}
