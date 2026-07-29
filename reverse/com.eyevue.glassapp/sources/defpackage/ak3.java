package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ak3 extends le1 {
    public static final int H = 0;
    public static final int L = 1;
    public static final int M = 2;
    public final int C;
    public final int F;

    @l1b
    public androidx.media3.common.a b;
    public final x83 c;

    @l1b
    public ByteBuffer d;
    public boolean e;
    public long f;

    @l1b
    public ByteBuffer m;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b extends IllegalStateException {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            super("Buffer too small (" + i + " < " + i2 + wja.d);
            this.a = i;
            this.b = i2;
        }
    }

    static {
        o1a.registerModule("media3.decoder");
    }

    public ak3(int i) {
        this(i, 0);
    }

    private ByteBuffer createReplacementByteBuffer(int i) {
        int i2 = this.C;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.d;
        throw new b(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    public static ak3 newNoDataInstance() {
        return new ak3(0);
    }

    @Override // defpackage.le1
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.m;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.e = false;
    }

    @su4({"data"})
    public void ensureSpaceForWrite(int i) {
        int i2 = i + this.F;
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer == null) {
            this.d = createReplacementByteBuffer(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferCreateReplacementByteBuffer = createReplacementByteBuffer(i3);
        byteBufferCreateReplacementByteBuffer.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferCreateReplacementByteBuffer.put(byteBuffer);
        }
        this.d = byteBufferCreateReplacementByteBuffer;
    }

    public final void flip() {
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.m;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean isEncrypted() {
        return a(1073741824);
    }

    @su4({"supplementalData"})
    public void resetSupplementalData(int i) {
        ByteBuffer byteBuffer = this.m;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.m = ByteBuffer.allocate(i);
        } else {
            this.m.clear();
        }
    }

    public ak3(int i, int i2) {
        this.c = new x83();
        this.C = i;
        this.F = i2;
    }
}
