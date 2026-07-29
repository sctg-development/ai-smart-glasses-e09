package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ks {

    @dza
    public static final ks a = new ks();
    public static final int b = 100;

    @dza
    public static final float[] c;

    @dza
    public static final float[] d;
    public static final int e;

    @ddf(parameters = 1)
    public static final class a {
        public static final int c = 0;
        public final float a;
        public final float b;

        public a(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        public static /* synthetic */ a copy$default(a aVar, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = aVar.a;
            }
            if ((i & 2) != 0) {
                f2 = aVar.b;
            }
            return aVar.copy(f, f2);
        }

        public final float component1() {
            return this.a;
        }

        public final float component2() {
            return this.b;
        }

        @dza
        public final a copy(float f, float f2) {
            return new a(f, f2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.a, aVar.a) == 0 && Float.compare(this.b, aVar.b) == 0;
        }

        public final float getDistanceCoefficient() {
            return this.a;
        }

        public final float getVelocityCoefficient() {
            return this.b;
        }

        public int hashCode() {
            return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "FlingResult(distanceCoefficient=" + this.a + ", velocityCoefficient=" + this.b + ')';
        }
    }

    static {
        float[] fArr = new float[101];
        c = fArr;
        float[] fArr2 = new float[101];
        d = fArr2;
        wbf.computeSplineInfo(fArr, fArr2, 100);
        e = 8;
    }

    private ks() {
    }

    public final double deceleration(float f, float f2) {
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) f2));
    }

    @dza
    public final a flingPosition(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float fCoerceIn = y6d.coerceIn(f, 0.0f, 1.0f);
        float f4 = 100;
        int i = (int) (f4 * fCoerceIn);
        if (i < 100) {
            float f5 = i / f4;
            int i2 = i + 1;
            float f6 = i2 / f4;
            float[] fArr = c;
            float f7 = fArr[i];
            float f8 = (fArr[i2] - f7) / (f6 - f5);
            float f9 = ((fCoerceIn - f5) * f8) + f7;
            f2 = f8;
            f3 = f9;
        }
        return new a(f3, f2);
    }
}
