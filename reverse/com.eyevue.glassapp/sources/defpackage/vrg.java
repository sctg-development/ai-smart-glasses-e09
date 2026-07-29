package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class vrg extends eo4 {
    public final float a;
    public final boolean b;

    public vrg(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    @Override // defpackage.eo4
    public void getEdgePath(float f, float f2, float f3, @kya zpe zpeVar) {
        if (!this.b) {
            float f4 = this.a;
            zpeVar.lineTo(f2 - (f4 * f3), 0.0f, f2, (-f4) * f3);
            zpeVar.lineTo(f2 + (this.a * f3), 0.0f, f, 0.0f);
        } else {
            zpeVar.lineTo(f2 - (this.a * f3), 0.0f);
            float f5 = this.a;
            zpeVar.lineTo(f2, f5 * f3, (f5 * f3) + f2, 0.0f);
            zpeVar.lineTo(f, 0.0f);
        }
    }
}
