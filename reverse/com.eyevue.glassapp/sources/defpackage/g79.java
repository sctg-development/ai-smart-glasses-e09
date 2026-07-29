package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class g79 {
    public static final int c = 32;
    public int a;
    public long[] b;

    public g79() {
        this(32);
    }

    public void add(long j) {
        int i = this.a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        jArr2[i2] = j;
    }

    public void addAll(long[] jArr) {
        int length = this.a + jArr.length;
        long[] jArr2 = this.b;
        if (length > jArr2.length) {
            this.b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.b, this.a, jArr.length);
        this.a = length;
    }

    public long get(int i) {
        if (i >= 0 && i < this.a) {
            return this.b[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.a);
    }

    public int size() {
        return this.a;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.b, this.a);
    }

    public g79(int i) {
        this.b = new long[i];
    }
}
