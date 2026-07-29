package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class nm0 implements ld5<mm0> {
    public final c0d<wvd> a;
    public final c0d<vu> b;
    public final c0d<sy7> c;
    public final c0d<dz7> d;

    public nm0(c0d<wvd> c0dVar, c0d<vu> c0dVar2, c0d<sy7> c0dVar3, c0d<dz7> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static nm0 create(c0d<wvd> c0dVar, c0d<vu> c0dVar2, c0d<sy7> c0dVar3, c0d<dz7> c0dVar4) {
        return new nm0(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static mm0 newInstance(wvd wvdVar, vu vuVar, sy7 sy7Var, dz7 dz7Var) {
        return new mm0(wvdVar, vuVar, sy7Var, dz7Var);
    }

    @Override // defpackage.c0d
    public mm0 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
