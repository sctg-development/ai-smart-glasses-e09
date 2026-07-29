package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Blocking"})
public final class ogd implements jd5<ngd> {
    public final b0d<g40> a;
    public final b0d<y03> b;

    public ogd(b0d<g40> b0dVar, b0d<y03> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static ogd create(b0d<g40> b0dVar, b0d<y03> b0dVar2) {
        return new ogd(b0dVar, b0dVar2);
    }

    public static ngd newInstance(g40 g40Var, y03 y03Var) {
        return new ngd(g40Var, y03Var);
    }

    @Override // defpackage.b0d
    public ngd get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
