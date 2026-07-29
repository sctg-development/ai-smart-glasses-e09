package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bs5 extends vl4<bs5> {
    public final a G;

    public static final class a implements fe6 {
        public static final float d = -4.2f;
        public static final float e = 62.5f;
        public float b;
        public float a = -4.2f;
        public final vl4.p c = new vl4.p();

        public float a() {
            return this.a / (-4.2f);
        }

        public void b(float f) {
            this.a = f * (-4.2f);
        }

        public void c(float f) {
            this.b = f * 62.5f;
        }

        public vl4.p d(float f, float f2, long j) {
            float f3 = j;
            this.c.b = (float) (((double) f2) * Math.exp((f3 / 1000.0f) * this.a));
            vl4.p pVar = this.c;
            float f4 = this.a;
            pVar.a = (float) (((double) (f - (f2 / f4))) + (((double) (f2 / f4)) * Math.exp((f4 * f3) / 1000.0f)));
            vl4.p pVar2 = this.c;
            if (isAtEquilibrium(pVar2.a, pVar2.b)) {
                this.c.b = 0.0f;
            }
            return this.c;
        }

        @Override // defpackage.fe6
        public float getAcceleration(float f, float f2) {
            return f2 * this.a;
        }

        @Override // defpackage.fe6
        public boolean isAtEquilibrium(float f, float f2) {
            return Math.abs(f2) < this.b;
        }
    }

    public bs5(ut5 ut5Var) {
        super(ut5Var);
        a aVar = new a();
        this.G = aVar;
        aVar.c(b());
    }

    @Override // defpackage.vl4
    public float a(float f, float f2) {
        return this.G.getAcceleration(f, f2);
    }

    @Override // defpackage.vl4
    public boolean c(float f, float f2) {
        return f >= this.g || f <= this.h || this.G.isAtEquilibrium(f, f2);
    }

    @Override // defpackage.vl4
    public void e(float f) {
        this.G.c(f);
    }

    @Override // defpackage.vl4
    public boolean f(long j) {
        vl4.p pVarD = this.G.d(this.b, this.a, j);
        float f = pVarD.a;
        this.b = f;
        float f2 = pVarD.b;
        this.a = f2;
        float f3 = this.h;
        if (f < f3) {
            this.b = f3;
            return true;
        }
        float f4 = this.g;
        if (f <= f4) {
            return c(f, f2);
        }
        this.b = f4;
        return true;
    }

    public float getFriction() {
        return this.G.a();
    }

    public bs5 setFriction(@it5(from = 0.0d, fromInclusive = false) float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Friction must be positive");
        }
        this.G.b(f);
        return this;
    }

    @Override // defpackage.vl4
    public bs5 setMaxValue(float f) {
        super.setMaxValue(f);
        return this;
    }

    @Override // defpackage.vl4
    public bs5 setMinValue(float f) {
        super.setMinValue(f);
        return this;
    }

    @Override // defpackage.vl4
    public bs5 setStartVelocity(float f) {
        super.setStartVelocity(f);
        return this;
    }

    public <K> bs5(K k, ht5<K> ht5Var) {
        super(k, ht5Var);
        a aVar = new a();
        this.G = aVar;
        aVar.c(b());
    }
}
