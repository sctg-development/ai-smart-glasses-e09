package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class of7 implements ld5<nf7> {
    public final c0d<ku1> a;

    public of7(c0d<ku1> c0dVar) {
        this.a = c0dVar;
    }

    public static of7 create(c0d<ku1> c0dVar) {
        return new of7(c0dVar);
    }

    public static nf7 newInstance(ku1 ku1Var) {
        return new nf7(ku1Var);
    }

    @Override // defpackage.c0d
    public nf7 get() {
        return newInstance(this.a.get());
    }
}
