package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class o69 implements ld5<n69> {
    public final c0d<nf7> a;

    public o69(c0d<nf7> c0dVar) {
        this.a = c0dVar;
    }

    public static o69 create(c0d<nf7> c0dVar) {
        return new o69(c0dVar);
    }

    public static n69 newInstance(nf7 nf7Var) {
        return new n69(nf7Var);
    }

    @Override // defpackage.c0d
    public n69 get() {
        return newInstance(this.a.get());
    }
}
