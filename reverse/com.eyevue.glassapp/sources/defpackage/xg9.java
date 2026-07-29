package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class xg9 extends eo4 {
    public final float a;

    public xg9(float f) {
        this.a = f - 0.001f;
    }

    @Override // defpackage.eo4
    public boolean a() {
        return true;
    }

    @Override // defpackage.eo4
    public void getEdgePath(float f, float f2, float f3, @kya zpe zpeVar) {
        float fSqrt = (float) ((((double) this.a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.a, 2.0d) - Math.pow(fSqrt, 2.0d));
        zpeVar.reset(f2 - fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
        zpeVar.lineTo(f2, (float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a))));
        zpeVar.lineTo(f2 + fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
    }
}
