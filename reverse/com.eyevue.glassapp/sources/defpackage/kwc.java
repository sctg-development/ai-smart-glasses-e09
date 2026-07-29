package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class kwc extends zp4.c {
    public kwc(final cq4 parser, final zp4.b header, final long index) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(header.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j = header.c + (index * ((long) header.e));
        this.a = parser.f(byteBufferAllocate, j);
        this.b = parser.d(byteBufferAllocate, 8 + j);
        this.c = parser.d(byteBufferAllocate, 16 + j);
        this.d = parser.d(byteBufferAllocate, j + 40);
    }
}
