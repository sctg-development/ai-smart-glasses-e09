package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class lf7 implements ld5<kf7> {
    public final c0d<mf7> a;

    public lf7(c0d<mf7> c0dVar) {
        this.a = c0dVar;
    }

    public static lf7 create(c0d<mf7> c0dVar) {
        return new lf7(c0dVar);
    }

    public static kf7 newInstance(mf7 mf7Var) {
        return new kf7(mf7Var);
    }

    @Override // defpackage.c0d
    public kf7 get() {
        return newInstance(this.a.get());
    }
}
