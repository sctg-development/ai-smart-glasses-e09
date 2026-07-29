package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class ntd extends u03 {
    public float a;

    public ntd() {
        this.a = -1.0f;
    }

    @Override // defpackage.u03
    public void getCornerPath(@kya zpe zpeVar, float f, float f2, float f3) {
        zpeVar.reset(0.0f, f3 * f2, 180.0f, 180.0f - f);
        float f4 = f3 * 2.0f * f2;
        zpeVar.addArc(0.0f, 0.0f, f4, f4, 180.0f, f);
    }

    @Deprecated
    public ntd(float f) {
        this.a = f;
    }
}
