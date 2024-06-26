package com.alatka.test;

import java.util.concurrent.atomic.AtomicInteger;

public class MockMessage {

    private AtomicInteger counter = new AtomicInteger(0);

    public String test() {
        return "message" + counter.incrementAndGet();
    }
}
