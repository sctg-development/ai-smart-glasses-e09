package defpackage;

import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xtc<T> {
    public final int a;
    public int b;

    @dza
    public final T[] c;

    public xtc(int i) {
        this.a = i;
        this.c = (T[]) new Object[i];
    }

    private static /* synthetic */ void getSpreads$annotations() {
    }

    public final int a() {
        return this.b;
    }

    public final void addSpread(@dza T t) {
        t08.checkNotNullParameter(t, "spreadArgument");
        T[] tArr = this.c;
        int i = this.b;
        this.b = i + 1;
        tArr[i] = t;
    }

    public final void b(int i) {
        this.b = i;
    }

    public final int c() {
        int i = this.a - 1;
        int size = 0;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                T t = this.c[i2];
                size += t != null ? getSize(t) : 1;
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return size;
    }

    @dza
    public final T d(@dza T t, @dza T t2) {
        int i;
        t08.checkNotNullParameter(t, x.g);
        t08.checkNotNullParameter(t2, "result");
        int i2 = this.a - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = 0;
            int i5 = 0;
            i = 0;
            while (true) {
                T t3 = this.c[i4];
                if (t3 != null) {
                    if (i5 < i4) {
                        int i6 = i4 - i5;
                        System.arraycopy(t, i5, t2, i, i6);
                        i += i6;
                    }
                    int size = getSize(t3);
                    System.arraycopy(t3, 0, t2, i, size);
                    i += size;
                    i5 = i4 + 1;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
            i3 = i5;
        } else {
            i = 0;
        }
        int i7 = this.a;
        if (i3 < i7) {
            System.arraycopy(t, i3, t2, i, i7 - i3);
        }
        return t2;
    }

    public abstract int getSize(@dza T t);
}
