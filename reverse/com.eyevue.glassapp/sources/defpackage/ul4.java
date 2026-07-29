package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class ul4 extends zp4.a {
    public ul4(final cq4 parser, final zp4.b header, long baseOffset, final int index) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(header.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j = baseOffset + ((long) (index * 16));
        this.a = parser.d(byteBufferAllocate, j);
        this.b = parser.d(byteBufferAllocate, j + 8);
    }
}
