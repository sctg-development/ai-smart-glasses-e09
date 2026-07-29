package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class f0i extends j6d implements Serializable {

    @dza
    public static final a F = new a(null);
    private static final long serialVersionUID = 0;
    public int C;
    public int c;
    public int d;
    public int e;
    public int f;
    public int m;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public f0i(int i, int i2, int i3, int i4, int i5, int i6) {
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.m = i5;
        this.C = i6;
        if ((i | i2 | i3 | i4 | i5) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i7 = 0; i7 < 64; i7++) {
            nextInt();
        }
    }

    @Override // defpackage.j6d
    public int nextBits(int i) {
        return l6d.takeUpperBits(nextInt(), i);
    }

    @Override // defpackage.j6d
    public int nextInt() {
        int i = this.c;
        int i2 = i ^ (i >>> 2);
        this.c = this.d;
        this.d = this.e;
        this.e = this.f;
        int i3 = this.m;
        this.f = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.m = i4;
        int i5 = this.C + 362437;
        this.C = i5;
        return i4 + i5;
    }

    public f0i(int i, int i2) {
        this(i, i2, 0, 0, ~i, (i << 10) ^ (i2 >>> 4));
    }
}
