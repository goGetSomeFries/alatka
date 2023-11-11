package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.util.concurrent.atomic.AtomicInteger;

public interface DomainParsed {

    byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter);
}
