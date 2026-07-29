package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class aag implements ld5<z9g> {
    public final c0d<nf7> a;

    public aag(c0d<nf7> c0dVar) {
        this.a = c0dVar;
    }

    public static aag create(c0d<nf7> c0dVar) {
        return new aag(c0dVar);
    }

    public static z9g newInstance(nf7 nf7Var) {
        return new z9g(nf7Var);
    }

    @Override // defpackage.c0d
    public z9g get() {
        return newInstance(this.a.get());
    }
}
