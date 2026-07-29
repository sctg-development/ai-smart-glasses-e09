package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class eq5 extends ar0 {
    public int c;
    public int d;

    public eq5() {
    }

    public int getNextUpdateBlockLen() {
        return this.d;
    }

    public int getNextUpdateBlockOffsetAddr() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(mj1.intToBigBytes(this.c));
        byteBufferAllocate.put(mj1.int2byte2(this.d));
        return byteBufferAllocate.array();
    }

    public eq5 setNextUpdateBlockLen(int i) {
        this.d = i;
        return this;
    }

    public eq5 setNextUpdateBlockOffsetAddr(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "FirmwareUpdateBlockParam{nextUpdateBlockOffsetAddr=" + this.c + ", nextUpdateBlockLen=" + this.d + '}';
    }

    public eq5(int i, int i2) {
        setNextUpdateBlockOffsetAddr(i).setNextUpdateBlockLen(i2);
    }
}
