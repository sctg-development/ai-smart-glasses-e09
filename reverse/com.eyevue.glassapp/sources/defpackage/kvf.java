package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class kvf {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;
    public v7h e = v7h.getDefault();

    public class a implements Comparator<Integer> {
        public final /* synthetic */ ByteBuffer a;

        public a(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
        }

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return kvf.this.q(num, num2, this.a);
        }
    }

    public static boolean a(ByteBuffer byteBuffer, String str) {
        if (str.length() != 4) {
            throw new AssertionError("FlatBuffers: file identifier must be length 4");
        }
        for (int i = 0; i < 4; i++) {
            if (str.charAt(i) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i))) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i, ByteBuffer byteBuffer) {
        return i + byteBuffer.getInt(i);
    }

    public static int e(int i, int i2, ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - i2;
        return byteBuffer.getShort((i + iCapacity) - byteBuffer.getInt(iCapacity)) + iCapacity;
    }

    public static String h(int i, ByteBuffer byteBuffer, v7h v7hVar) {
        int i2 = i + byteBuffer.getInt(i);
        return v7hVar.decodeUtf8(byteBuffer, i2 + 4, byteBuffer.getInt(i2));
    }

    public static kvf j(kvf kvfVar, int i, ByteBuffer byteBuffer) {
        kvfVar.f(c(i, byteBuffer), byteBuffer);
        return kvfVar;
    }

    public static int o(int i, int i2, ByteBuffer byteBuffer) {
        int i3 = i + byteBuffer.getInt(i);
        int i4 = i2 + byteBuffer.getInt(i2);
        int i5 = byteBuffer.getInt(i3);
        int i6 = byteBuffer.getInt(i4);
        int i7 = i3 + 4;
        int i8 = i4 + 4;
        int iMin = Math.min(i5, i6);
        for (int i9 = 0; i9 < iMin; i9++) {
            int i10 = i9 + i7;
            int i11 = i9 + i8;
            if (byteBuffer.get(i10) != byteBuffer.get(i11)) {
                return byteBuffer.get(i10) - byteBuffer.get(i11);
            }
        }
        return i5 - i6;
    }

    public static int p(int i, byte[] bArr, ByteBuffer byteBuffer) {
        int i2 = i + byteBuffer.getInt(i);
        int i3 = byteBuffer.getInt(i2);
        int length = bArr.length;
        int i4 = i2 + 4;
        int iMin = Math.min(i3, length);
        for (int i5 = 0; i5 < iMin; i5++) {
            int i6 = i5 + i4;
            if (byteBuffer.get(i6) != bArr[i5]) {
                return byteBuffer.get(i6) - bArr[i5];
            }
        }
        return i3 - length;
    }

    public void __reset() {
        f(0, null);
    }

    public int b(int i) {
        return i + this.b.getInt(i);
    }

    public int d(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }

    public void f(int i, ByteBuffer byteBuffer) {
        this.b = byteBuffer;
        if (byteBuffer == null) {
            this.a = 0;
            this.c = 0;
            this.d = 0;
        } else {
            this.a = i;
            int i2 = i - byteBuffer.getInt(i);
            this.c = i2;
            this.d = this.b.getShort(i2);
        }
    }

    public String g(int i) {
        return h(i, this.b, this.e);
    }

    public ByteBuffer getByteBuffer() {
        return this.b;
    }

    public kvf i(kvf kvfVar, int i) {
        return j(kvfVar, i, this.b);
    }

    public int k(int i) {
        int i2 = i + this.a;
        return i2 + this.b.getInt(i2) + 4;
    }

    public ByteBuffer l(int i, int i2) {
        int iD = d(i);
        if (iD == 0) {
            return null;
        }
        ByteBuffer byteBufferOrder = this.b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int iK = k(iD);
        byteBufferOrder.position(iK);
        byteBufferOrder.limit(iK + (n(iD) * i2));
        return byteBufferOrder;
    }

    public ByteBuffer m(ByteBuffer byteBuffer, int i, int i2) {
        int iD = d(i);
        if (iD == 0) {
            return null;
        }
        int iK = k(iD);
        byteBuffer.rewind();
        byteBuffer.limit((n(iD) * i2) + iK);
        byteBuffer.position(iK);
        return byteBuffer;
    }

    public int n(int i) {
        int i2 = i + this.a;
        return this.b.getInt(i2 + this.b.getInt(i2));
    }

    public int q(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }

    public void r(int[] iArr, ByteBuffer byteBuffer) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        Arrays.sort(numArr, new a(byteBuffer));
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
    }
}
