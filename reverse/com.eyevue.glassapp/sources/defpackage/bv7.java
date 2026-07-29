package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bv7 {
    public static final int c = 8;

    @dza
    public int[] a = new int[10];
    public int b;

    public final void clear() {
        this.b = 0;
    }

    public final int getSize() {
        return this.b;
    }

    public final int indexOf(int i) {
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] == i) {
                return i3;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.b == 0;
    }

    public final boolean isNotEmpty() {
        return this.b != 0;
    }

    public final int peek() {
        return this.a[this.b - 1];
    }

    public final int peek2() {
        return this.a[this.b - 2];
    }

    public final int peekOr(int i) {
        return this.b > 0 ? peek() : i;
    }

    public final int pop() {
        int[] iArr = this.a;
        int i = this.b - 1;
        this.b = i;
        return iArr[i];
    }

    public final void push(int i) {
        int i2 = this.b;
        int[] iArr = this.a;
        if (i2 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
        }
        int[] iArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        iArr2[i3] = i;
    }

    public final int peek(int i) {
        return this.a[i];
    }
}
