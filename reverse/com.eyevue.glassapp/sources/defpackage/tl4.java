package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class tl4 extends zp4.a {
    public tl4(final cq4 parser, final zp4.b header, long baseOffset, final int index) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(header.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j = baseOffset + ((long) (index * 8));
        this.a = parser.f(byteBufferAllocate, j);
        this.b = parser.f(byteBufferAllocate, j + 4);
    }
}
