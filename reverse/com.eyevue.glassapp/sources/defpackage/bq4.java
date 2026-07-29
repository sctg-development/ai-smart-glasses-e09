package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class bq4 extends zp4.b {
    public final cq4 m;

    public bq4(final boolean bigEndian, final cq4 parser) throws IOException {
        this.a = bigEndian;
        this.m = parser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = parser.c(byteBufferAllocate, 16L);
        this.c = parser.d(byteBufferAllocate, 32L);
        this.d = parser.d(byteBufferAllocate, 40L);
        this.e = parser.c(byteBufferAllocate, 54L);
        this.f = parser.c(byteBufferAllocate, 56L);
        this.g = parser.c(byteBufferAllocate, 58L);
        this.h = parser.c(byteBufferAllocate, 60L);
        this.i = parser.c(byteBufferAllocate, 62L);
    }

    @Override // zp4.b
    public zp4.a getDynamicStructure(final long baseOffset, final int index) throws IOException {
        return new ul4(this.m, this, baseOffset, index);
    }

    @Override // zp4.b
    public zp4.c getProgramHeader(final long index) throws IOException {
        return new kwc(this.m, this, index);
    }

    @Override // zp4.b
    public zp4.d getSectionHeader(final int index) throws IOException {
        return new zae(this.m, this, index);
    }
}
