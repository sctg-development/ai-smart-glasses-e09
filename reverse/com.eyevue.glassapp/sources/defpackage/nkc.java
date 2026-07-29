package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nkc {
    public static final int c = 8;
    public int a;

    @dza
    public long[] b = new long[2];

    public final boolean add(long j) {
        if (contains(j)) {
            return false;
        }
        set(this.a, j);
        return true;
    }

    /* JADX INFO: renamed from: add-0FcD4WY, reason: not valid java name */
    public final boolean m3424add0FcD4WY(long j) {
        return add(j);
    }

    public final void clear() {
        this.a = 0;
    }

    public final boolean contains(long j) {
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.b[i2] == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-0FcD4WY, reason: not valid java name */
    public final boolean m3425contains0FcD4WY(long j) {
        return contains(j);
    }

    /* JADX INFO: renamed from: get-_I2yYro, reason: not valid java name */
    public final long m3426get_I2yYro(int i) {
        return mkc.m3286constructorimpl(this.b[i]);
    }

    public final int getLastIndex() {
        return getSize() - 1;
    }

    public final int getSize() {
        return this.a;
    }

    public final boolean isEmpty() {
        return this.a == 0;
    }

    public final boolean remove(long j) {
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (j == m3426get_I2yYro(i2)) {
                removeAt(i2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: remove-0FcD4WY, reason: not valid java name */
    public final boolean m3427remove0FcD4WY(long j) {
        return remove(j);
    }

    public final boolean removeAt(int i) {
        int i2 = this.a;
        if (i >= i2) {
            return false;
        }
        int i3 = i2 - 1;
        while (i < i3) {
            long[] jArr = this.b;
            int i4 = i + 1;
            jArr[i] = jArr[i4];
            i = i4;
        }
        this.a--;
        return true;
    }

    public final void set(int i, long j) {
        long[] jArr = this.b;
        if (i >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
        }
        this.b[i] = j;
        if (i >= this.a) {
            this.a = i + 1;
        }
    }

    /* JADX INFO: renamed from: set-DmW0f2w, reason: not valid java name */
    public final void m3428setDmW0f2w(int i, long j) {
        set(i, j);
    }
}
