package com.alatka;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class Config {

    @Bean
    public static Test1 test1() {
        return new Test1();
    }

    @Bean
    public Test2 test2() {
        return new Test2();
    }

    public static class Test1 {

    }

    public static class Test2 {

    }
}
