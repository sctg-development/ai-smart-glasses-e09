package defpackage;

import androidx.media3.common.a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ieh extends bk3 {
    public static final int g1 = 0;
    public static final int h1 = 1;
    public static final int i1 = 2;
    public static final int j1 = 3;
    public int C;
    public int F;

    @l1b
    public a H;

    @l1b
    public ByteBuffer[] L;

    @l1b
    public int[] M;
    public int N;
    public int Q;
    public int X;

    @l1b
    public ByteBuffer Y;
    public final bk3.a<ieh> Z;
    public long e;
    public int f;

    @l1b
    public ByteBuffer m;

    public ieh(bk3.a<ieh> aVar) {
        this.Z = aVar;
    }

    private static boolean isSafeToMultiply(int i, int i2) {
        return i >= 0 && i2 >= 0 && (i2 <= 0 || i < Integer.MAX_VALUE / i2);
    }

    public void init(long j, int i, @l1b ByteBuffer byteBuffer) {
        this.b = j;
        this.f = i;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            this.Y = null;
            return;
        }
        addFlag(268435456);
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.Y;
        if (byteBuffer2 == null || byteBuffer2.capacity() < iLimit) {
            this.Y = ByteBuffer.allocate(iLimit);
        } else {
            this.Y.clear();
        }
        this.Y.put(byteBuffer);
        this.Y.flip();
        byteBuffer.position(0);
    }

    public boolean initForOffsetFrames(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (this.L == null) {
            this.L = new ByteBuffer[3];
        }
        ByteBuffer byteBuffer = this.m;
        if (byteBuffer == null) {
            return false;
        }
        this.C = i2;
        this.F = i3;
        this.N = i6;
        ByteBuffer[] byteBufferArr = this.L;
        int i8 = i4 * i3;
        int i9 = (i3 >> 1) * i5;
        int i10 = i4 * i7;
        byteBuffer.position(i);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferArr[0] = byteBufferSlice;
        byteBufferSlice.limit(i8);
        byteBuffer.position(i10 + i);
        ByteBuffer byteBufferSlice2 = byteBuffer.slice();
        byteBufferArr[1] = byteBufferSlice2;
        byteBufferSlice2.limit(i9);
        byteBuffer.position(i10 + ((i7 >> 1) * i5) + i);
        ByteBuffer byteBufferSlice3 = byteBuffer.slice();
        byteBufferArr[2] = byteBufferSlice3;
        byteBufferSlice3.limit(i9);
        if (this.M == null) {
            this.M = new int[3];
        }
        int[] iArr = this.M;
        iArr[0] = i4;
        iArr[1] = i5;
        iArr[2] = i5;
        return true;
    }

    public void initForPrivateFrame(int i, int i2) {
        this.C = i;
        this.F = i2;
    }

    public boolean initForYuvFrame(int i, int i2, int i3, int i4, int i5) {
        this.C = i;
        this.F = i2;
        this.N = i5;
        this.Q = i3;
        this.X = i4;
        int i6 = (int) ((((long) i2) + 1) / 2);
        if (isSafeToMultiply(i3, i2) && isSafeToMultiply(i4, i6)) {
            int i7 = i2 * i3;
            int i8 = i6 * i4;
            int i9 = (i8 * 2) + i7;
            if (isSafeToMultiply(i8, 2) && i9 >= i7) {
                ByteBuffer byteBuffer = this.m;
                if (byteBuffer == null || byteBuffer.capacity() < i9) {
                    this.m = ByteBuffer.allocateDirect(i9);
                } else {
                    this.m.position(0);
                    this.m.limit(i9);
                }
                if (this.L == null) {
                    this.L = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.m;
                ByteBuffer[] byteBufferArr = this.L;
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferArr[0] = byteBufferSlice;
                byteBufferSlice.limit(i7);
                byteBuffer2.position(i7);
                ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
                byteBufferArr[1] = byteBufferSlice2;
                byteBufferSlice2.limit(i8);
                byteBuffer2.position(i7 + i8);
                ByteBuffer byteBufferSlice3 = byteBuffer2.slice();
                byteBufferArr[2] = byteBufferSlice3;
                byteBufferSlice3.limit(i8);
                if (this.M == null) {
                    this.M = new int[3];
                }
                int[] iArr = this.M;
                iArr[0] = i3;
                iArr[1] = i4;
                iArr[2] = i4;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bk3
    public void release() {
        this.Z.releaseOutputBuffer(this);
    }
}
