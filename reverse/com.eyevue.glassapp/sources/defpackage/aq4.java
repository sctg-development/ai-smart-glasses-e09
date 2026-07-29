package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class aq4 extends zp4.b {
    public final cq4 m;

    public aq4(final boolean bigEndian, final cq4 parser) throws IOException {
        this.a = bigEndian;
        this.m = parser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = parser.c(byteBufferAllocate, 16L);
        this.c = parser.f(byteBufferAllocate, 28L);
        this.d = parser.f(byteBufferAllocate, 32L);
        this.e = parser.c(byteBufferAllocate, 42L);
        this.f = parser.c(byteBufferAllocate, 44L);
        this.g = parser.c(byteBufferAllocate, 46L);
        this.h = parser.c(byteBufferAllocate, 48L);
        this.i = parser.c(byteBufferAllocate, 50L);
    }

    @Override // zp4.b
    public zp4.a getDynamicStructure(final long baseOffset, final int index) throws IOException {
        return new tl4(this.m, this, baseOffset, index);
    }

    @Override // zp4.b
    public zp4.c getProgramHeader(final long index) throws IOException {
        return new jwc(this.m, this, index);
    }

    @Override // zp4.b
    public zp4.d getSectionHeader(final int index) throws IOException {
        return new yae(this.m, this, index);
    }
}
