package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class vd3 extends u03 {
    public float a;

    public vd3() {
        this.a = -1.0f;
    }

    @Override // defpackage.u03
    public void getCornerPath(@kya zpe zpeVar, float f, float f2, float f3) {
        zpeVar.reset(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = f3;
        double d2 = f2;
        zpeVar.lineTo((float) (Math.sin(Math.toRadians(f)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d2));
    }

    @Deprecated
    public vd3(float f) {
        this.a = f;
    }
}
