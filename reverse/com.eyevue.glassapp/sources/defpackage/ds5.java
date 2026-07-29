package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ds5 {
    public static final int d = 0;
    public final float a;

    @dza
    public final cz3 b;
    public final float c;

    @ddf(parameters = 1)
    public static final class a {
        public static final int d = 0;
        public final float a;
        public final float b;
        public final long c;

        public a(float f, float f2, long j) {
            this.a = f;
            this.b = f2;
            this.c = j;
        }

        public static /* synthetic */ a copy$default(a aVar, float f, float f2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                f = aVar.a;
            }
            if ((i & 2) != 0) {
                f2 = aVar.b;
            }
            if ((i & 4) != 0) {
                j = aVar.c;
            }
            return aVar.copy(f, f2, j);
        }

        public final float component1() {
            return this.a;
        }

        public final float component2() {
            return this.b;
        }

        public final long component3() {
            return this.c;
        }

        @dza
        public final a copy(float f, float f2, long j) {
            return new a(f, f2, j);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.a, aVar.a) == 0 && Float.compare(this.b, aVar.b) == 0 && this.c == aVar.c;
        }

        public final float getDistance() {
            return this.b;
        }

        public final long getDuration() {
            return this.c;
        }

        public final float getInitialVelocity() {
            return this.a;
        }

        public int hashCode() {
            return (((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + Long.hashCode(this.c);
        }

        public final float position(long j) {
            long j2 = this.c;
            return this.b * Math.signum(this.a) * ks.a.flingPosition(j2 > 0 ? j / j2 : 1.0f).getDistanceCoefficient();
        }

        @dza
        public String toString() {
            return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.b + ", duration=" + this.c + ')';
        }

        public final float velocity(long j) {
            long j2 = this.c;
            return (((ks.a.flingPosition(j2 > 0 ? j / j2 : 1.0f).getVelocityCoefficient() * Math.signum(this.a)) * this.b) / this.c) * 1000.0f;
        }
    }

    public ds5(float f, @dza cz3 cz3Var) {
        this.a = f;
        this.b = cz3Var;
        this.c = computeDeceleration(cz3Var);
    }

    private final float computeDeceleration(cz3 cz3Var) {
        return es5.computeDeceleration(0.84f, cz3Var.getDensity());
    }

    private final double getSplineDeceleration(float f) {
        return ks.a.deceleration(f, this.a * this.c);
    }

    public final float flingDistance(float f) {
        return (float) (((double) (this.a * this.c)) * Math.exp((((double) es5.c) / (((double) es5.c) - 1.0d)) * getSplineDeceleration(f)));
    }

    public final long flingDuration(float f) {
        return (long) (Math.exp(getSplineDeceleration(f) / (((double) es5.c) - 1.0d)) * 1000.0d);
    }

    @dza
    public final a flingInfo(float f) {
        double splineDeceleration = getSplineDeceleration(f);
        double d2 = ((double) es5.c) - 1.0d;
        return new a(f, (float) (((double) (this.a * this.c)) * Math.exp((((double) es5.c) / d2) * splineDeceleration)), (long) (Math.exp(splineDeceleration / d2) * 1000.0d));
    }

    @dza
    public final cz3 getDensity() {
        return this.b;
    }
}
