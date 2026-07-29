package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class rr1 extends e77 {
    public float n0;
    public yef.b o0;

    public rr1(yef yefVar, yef.e eVar) {
        super(yefVar, eVar);
        this.n0 = 0.5f;
        this.o0 = yef.b.SPREAD;
    }

    public float getBias() {
        return this.n0;
    }

    public yef.b getStyle() {
        return yef.b.SPREAD;
    }

    public rr1 style(yef.b bVar) {
        this.o0 = bVar;
        return this;
    }

    @Override // defpackage.gu2
    public rr1 bias(float f) {
        this.n0 = f;
        return this;
    }
}
