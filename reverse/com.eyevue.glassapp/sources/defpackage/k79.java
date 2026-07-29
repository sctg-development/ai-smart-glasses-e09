package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class k79 {
    public static final int f = 16;
    public int a;
    public int b;
    public int c;
    public long[] d;
    public int e;

    public k79() {
        this(16);
    }

    private void doubleArraySize() {
        long[] jArr = this.d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i = this.a;
        int i2 = length2 - i;
        System.arraycopy(jArr, i, jArr2, 0, i2);
        System.arraycopy(this.d, 0, jArr2, i2, i);
        this.a = 0;
        this.b = this.c - 1;
        this.d = jArr2;
        this.e = jArr2.length - 1;
    }

    @mkh
    public int a() {
        return this.d.length;
    }

    public void add(long j) {
        if (this.c == this.d.length) {
            doubleArraySize();
        }
        int i = (this.b + 1) & this.e;
        this.b = i;
        this.d[i] = j;
        this.c++;
    }

    public void clear() {
        this.a = 0;
        this.b = -1;
        this.c = 0;
    }

    public long element() {
        if (this.c != 0) {
            return this.d[this.a];
        }
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        return this.c == 0;
    }

    public long remove() {
        int i = this.c;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.d;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = this.e & (i2 + 1);
        this.c = i - 1;
        return j;
    }

    public int size() {
        return this.c;
    }

    public k79(int i) {
        r80.checkArgument(i >= 0 && i <= 1073741824);
        i = i == 0 ? 1 : i;
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.a = 0;
        this.b = -1;
        this.c = 0;
        long[] jArr = new long[i];
        this.d = jArr;
        this.e = jArr.length - 1;
    }
}
