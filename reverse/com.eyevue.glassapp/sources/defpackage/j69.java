package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class j69 implements ld5<i69> {
    public final c0d<ku1> a;

    public j69(c0d<ku1> c0dVar) {
        this.a = c0dVar;
    }

    public static j69 create(c0d<ku1> c0dVar) {
        return new j69(c0dVar);
    }

    public static i69 newInstance(ku1 ku1Var) {
        return new i69(ku1Var);
    }

    @Override // defpackage.c0d
    public i69 get() {
        return newInstance(this.a.get());
    }
}
