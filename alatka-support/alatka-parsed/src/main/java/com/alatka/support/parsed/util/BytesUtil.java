package com.alatka.support.parsed.util;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class BytesUtil {

    public static byte[] concat(int length, byte[]... bytesArray) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(length);
        Arrays.stream(bytesArray).forEach(byteBuffer::put);
        return byteBuffer.array();
    }
}
