package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ev7 extends ss0 {
    public ev7 __assign(int i, ByteBuffer byteBuffer) {
        __reset(i, 4, byteBuffer);
        return this;
    }

    public int get(int i) {
        return this.bb.getInt(__element(i));
    }

    public long getAsUnsigned(int i) {
        return ((long) get(i)) & 4294967295L;
    }
}
