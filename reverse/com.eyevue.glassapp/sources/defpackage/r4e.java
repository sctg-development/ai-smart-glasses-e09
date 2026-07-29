package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class r4e implements ld5<q4e> {
    public final c0d<wvd> a;
    public final c0d<t39> b;

    public r4e(c0d<wvd> c0dVar, c0d<t39> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static r4e create(c0d<wvd> c0dVar, c0d<t39> c0dVar2) {
        return new r4e(c0dVar, c0dVar2);
    }

    public static q4e newInstance(wvd wvdVar, t39 t39Var) {
        return new q4e(wvdVar, t39Var);
    }

    @Override // defpackage.c0d
    public q4e get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
