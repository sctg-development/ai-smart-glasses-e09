package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@f55
public final class t40 {

    @dza
    public static final b c = new b(null);
    public static final int d = 8;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 4;
    public static final int i = 5;
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public static final int o = 5;

    @dza
    public final a[][] a;
    public final boolean b = true;

    @ddf(parameters = 0)
    public static final class a {

        @dza
        public static final C0682a s = new C0682a(null);
        public static final int t = 8;

        @k1b
        public static float[] u = null;
        public static final float v = 0.001f;
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;
        public float g;
        public float h;
        public float i;

        @dza
        public final float[] j;
        public final float k;
        public final float l;
        public final float m;
        public final float n;
        public final float o;
        public final float p;
        public final boolean q;
        public final boolean r;

        /* JADX INFO: renamed from: t40$a$a, reason: collision with other inner class name */
        public static final class C0682a {
            public /* synthetic */ C0682a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final float[] getOurPercent() {
                if (a.u != null) {
                    float[] fArr = a.u;
                    t08.checkNotNull(fArr);
                    return fArr;
                }
                a.u = new float[91];
                float[] fArr2 = a.u;
                t08.checkNotNull(fArr2);
                return fArr2;
            }

            private C0682a() {
            }
        }

        public a(int i, float f, float f2, float f3, float f4, float f5, float f6) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            boolean z = true;
            boolean z2 = i == 1 || (i == 4 ? f8 > 0.0f : !(i != 5 || f8 >= 0.0f));
            this.q = z2;
            float f9 = 1 / (f2 - f);
            this.k = f9;
            boolean z3 = 3 == i;
            if (z3 || Math.abs(f7) < 0.001f || Math.abs(f8) < 0.001f) {
                float fHypot = (float) Math.hypot(f8, f7);
                this.g = fHypot;
                this.p = fHypot * f9;
                this.n = f7 / (f2 - f);
                this.o = f8 / (f2 - f);
                this.j = new float[101];
                this.l = Float.NaN;
                this.m = Float.NaN;
            } else {
                this.j = new float[101];
                this.l = f7 * (z2 ? -1 : 1);
                this.m = f8 * (z2 ? 1 : -1);
                this.n = z2 ? f5 : f3;
                this.o = z2 ? f4 : f6;
                buildTable(f3, f4, f5, f6);
                this.p = this.g * f9;
                z = z3;
            }
            this.r = z;
        }

        private final void buildTable(float f, float f2, float f3, float f4) {
            float f5 = f3 - f;
            float f6 = f2 - f4;
            int length = s.getOurPercent().length;
            float fHypot = 0.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            int i = 0;
            while (i < length) {
                C0682a c0682a = s;
                double radians = (float) Math.toRadians((((double) i) * 90.0d) / ((double) (c0682a.getOurPercent().length - 1)));
                float fSin = ((float) Math.sin(radians)) * f5;
                float fCos = ((float) Math.cos(radians)) * f6;
                if (i > 0) {
                    fHypot += (float) Math.hypot(fSin - f7, fCos - f8);
                    c0682a.getOurPercent()[i] = fHypot;
                }
                i++;
                f8 = fCos;
                f7 = fSin;
            }
            this.g = fHypot;
            int length2 = s.getOurPercent().length;
            for (int i2 = 0; i2 < length2; i2++) {
                float[] ourPercent = s.getOurPercent();
                ourPercent[i2] = ourPercent[i2] / fHypot;
            }
            int length3 = this.j.length;
            for (int i3 = 0; i3 < length3; i3++) {
                float length4 = i3 / (this.j.length - 1);
                C0682a c0682a2 = s;
                int iBinarySearch$default = q70.binarySearch$default(c0682a2.getOurPercent(), length4, 0, 0, 6, (Object) null);
                if (iBinarySearch$default >= 0) {
                    this.j[i3] = iBinarySearch$default / (c0682a2.getOurPercent().length - 1);
                } else if (iBinarySearch$default == -1) {
                    this.j[i3] = 0.0f;
                } else {
                    int i4 = -iBinarySearch$default;
                    int i5 = i4 - 2;
                    this.j[i3] = (i5 + ((length4 - c0682a2.getOurPercent()[i5]) / (c0682a2.getOurPercent()[i4 - 1] - c0682a2.getOurPercent()[i5]))) / (c0682a2.getOurPercent().length - 1);
                }
            }
        }

        private final float lookup(float f) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            if (f >= 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.j;
            float length = f * (fArr.length - 1);
            int i = (int) length;
            float f2 = length - i;
            float f3 = fArr[i];
            return f3 + (f2 * (fArr[i + 1] - f3));
        }

        public final float calcDX() {
            float f = this.l * this.i;
            float fHypot = this.p / ((float) Math.hypot(f, (-this.m) * this.h));
            if (this.q) {
                f = -f;
            }
            return f * fHypot;
        }

        public final float calcDY() {
            float f = this.l * this.i;
            float f2 = (-this.m) * this.h;
            float fHypot = this.p / ((float) Math.hypot(f, f2));
            return this.q ? (-f2) * fHypot : f2 * fHypot;
        }

        public final float calcX() {
            return this.n + (this.l * this.h);
        }

        public final float calcY() {
            return this.o + (this.m * this.i);
        }

        public final float getLinearDX() {
            return this.n;
        }

        public final float getLinearDY() {
            return this.o;
        }

        public final float getLinearX(float f) {
            float f2 = (f - this.a) * this.k;
            float f3 = this.c;
            return f3 + (f2 * (this.e - f3));
        }

        public final float getLinearY(float f) {
            float f2 = (f - this.a) * this.k;
            float f3 = this.d;
            return f3 + (f2 * (this.f - f3));
        }

        public final float getTime1() {
            return this.a;
        }

        public final float getTime2() {
            return this.b;
        }

        public final boolean isLinear() {
            return this.r;
        }

        public final void setPoint(float f) {
            double dLookup = lookup((this.q ? this.b - f : f - this.a) * this.k) * 1.5707964f;
            this.h = (float) Math.sin(dLookup);
            this.i = (float) Math.cos(dLookup);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[PHI: r10
      0x0027: PHI (r10v1 int) = (r10v0 int), (r10v5 int), (r10v6 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public t40(@dza int[] iArr, @dza float[] fArr, @dza float[][] fArr2) {
        int length = fArr.length - 1;
        a[][] aVarArr = new a[length][];
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 == 0) {
                i3 = i6;
            } else if (i5 == 1) {
                i2 = 1;
                i3 = i2;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        i6 = 4;
                        if (i5 != 4) {
                            i6 = 5;
                            if (i5 == 5) {
                                i3 = i6;
                            }
                        } else {
                            i3 = i6;
                        }
                    } else {
                        if (i2 != 1) {
                            i2 = 1;
                        }
                        i3 = i2;
                    }
                }
                i2 = 2;
                i3 = i2;
            }
            float[] fArr3 = fArr2[i4];
            int length2 = (fArr3.length / 2) + (fArr3.length % 2);
            a[] aVarArr2 = new a[length2];
            for (int i7 = 0; i7 < length2; i7++) {
                int i8 = i7 * 2;
                float f2 = fArr[i4];
                int i9 = i4 + 1;
                float f3 = fArr[i9];
                float[] fArr4 = fArr2[i4];
                float f4 = fArr4[i8];
                int i10 = i8 + 1;
                float f5 = fArr4[i10];
                float[] fArr5 = fArr2[i9];
                aVarArr2[i7] = new a(i3, f2, f3, f4, f5, fArr5[i8], fArr5[i10]);
            }
            aVarArr[i4] = aVarArr2;
        }
        this.a = aVarArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r9 > r0[r0.length - 1][0].getTime2()) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getPos(float r9, @defpackage.dza float[] r10) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t40.getPos(float, float[]):void");
    }

    public final void getSlope(float f2, @dza float[] fArr) {
        if (f2 < this.a[0][0].getTime1()) {
            f2 = this.a[0][0].getTime1();
        } else {
            a[][] aVarArr = this.a;
            if (f2 > aVarArr[aVarArr.length - 1][0].getTime2()) {
                a[][] aVarArr2 = this.a;
                f2 = aVarArr2[aVarArr2.length - 1][0].getTime2();
            }
        }
        int length = this.a.length;
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < fArr.length) {
                if (f2 <= this.a[i2][i4].getTime2()) {
                    if (this.a[i2][i4].isLinear()) {
                        fArr[i3] = this.a[i2][i4].getLinearDX();
                        fArr[i3 + 1] = this.a[i2][i4].getLinearDY();
                    } else {
                        this.a[i2][i4].setPoint(f2);
                        fArr[i3] = this.a[i2][i4].calcDX();
                        fArr[i3 + 1] = this.a[i2][i4].calcDY();
                    }
                    z = true;
                }
                i3 += 2;
                i4++;
            }
            if (z) {
                return;
            }
        }
    }
}
