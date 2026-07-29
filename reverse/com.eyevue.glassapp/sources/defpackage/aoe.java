package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class aoe {
    public static final int e = 65536;
    public static final int f = 1;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 1;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public static final int o = 5;
    public static final int p = 5;
    public static final int q = 6;
    public static final int r = 6;
    public static final int s = 7;
    public static final int t = 8;
    public static final int u = 10;
    public static final int v = 10;
    public static final int w = 1;
    public int a;
    public int b;
    public int c;
    public final int[] d = new int[10];

    public void a() {
        this.c = 0;
        this.b = 0;
        this.a = 0;
        Arrays.fill(this.d, 0);
    }

    public int b(int i2) {
        int i3 = p(i2) ? 2 : 0;
        return r(i2) ? i3 | 1 : i3;
    }

    public int c(int i2) {
        return (this.a & 256) != 0 ? this.d[8] : i2;
    }

    public int d(int i2) {
        return (this.a & 32) != 0 ? this.d[5] : i2;
    }

    public int e(int i2) {
        return (this.a & 4) != 0 ? this.d[2] : i2;
    }

    public int f(int i2) {
        return (this.a & 64) != 0 ? this.d[6] : i2;
    }

    public boolean g(boolean z) {
        int i2;
        if ((this.a & 4) != 0) {
            i2 = this.d[2];
        } else {
            i2 = z ? 1 : 0;
        }
        return i2 == 1;
    }

    public int get(int i2) {
        return this.d[i2];
    }

    public int h() {
        if ((this.a & 2) != 0) {
            return this.d[1];
        }
        return -1;
    }

    public int i(int i2) {
        return (this.a & 128) != 0 ? this.d[7] : i2;
    }

    public boolean isSet(int i2) {
        return ((1 << i2) & this.a) != 0;
    }

    public int j(int i2) {
        return (this.a & 16) != 0 ? this.d[4] : i2;
    }

    public int k(int i2) {
        return (this.a & 32) != 0 ? this.d[5] : i2;
    }

    public int l(int i2) {
        return (this.a & 64) != 0 ? this.d[6] : i2;
    }

    public int m(int i2) {
        return (this.a & 8) != 0 ? this.d[3] : i2;
    }

    public int n(int i2) {
        return (this.a & 2) != 0 ? this.d[1] : i2;
    }

    public boolean o() {
        return (((this.a & 1024) != 0 ? this.d[10] : 0) & 1) != 0;
    }

    public boolean p(int i2) {
        return ((1 << i2) & this.c) != 0;
    }

    public void q(aoe aoeVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (aoeVar.isSet(i2)) {
                set(i2, aoeVar.b(i2), aoeVar.get(i2));
            }
        }
    }

    public boolean r(int i2) {
        return ((1 << i2) & this.b) != 0;
    }

    public int s() {
        return Integer.bitCount(this.a);
    }

    public aoe set(int i2, int i3, int i4) {
        int[] iArr = this.d;
        if (i2 >= iArr.length) {
            return this;
        }
        int i5 = 1 << i2;
        this.a |= i5;
        if ((i3 & 1) != 0) {
            this.b |= i5;
        } else {
            this.b &= ~i5;
        }
        if ((i3 & 2) != 0) {
            this.c |= i5;
        } else {
            this.c &= ~i5;
        }
        iArr[i2] = i4;
        return this;
    }
}
