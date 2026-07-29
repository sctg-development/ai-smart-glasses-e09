package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import org.apache.commons.compress.utils.BitInputStream;

/* JADX INFO: loaded from: classes7.dex */
class BitStream extends BitInputStream {
    public BitStream(InputStream inputStream) {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
    }

    public int nextBit() throws IOException {
        return (int) readBits(1);
    }

    public long nextBits(int i) throws IOException {
        if (i >= 0 && i <= 8) {
            return readBits(i);
        }
        throw new IOException("Trying to read " + i + " bits, at most 8 are allowed");
    }

    public int nextByte() throws IOException {
        return (int) readBits(8);
    }
}
