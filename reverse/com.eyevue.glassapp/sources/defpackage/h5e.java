package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class h5e implements ld5<g5e> {
    public final c0d<wvd> a;
    public final c0d<sy7> b;
    public final c0d<c5e> c;

    public h5e(c0d<wvd> c0dVar, c0d<sy7> c0dVar2, c0d<c5e> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static h5e create(c0d<wvd> c0dVar, c0d<sy7> c0dVar2, c0d<c5e> c0dVar3) {
        return new h5e(c0dVar, c0dVar2, c0dVar3);
    }

    public static g5e newInstance(wvd wvdVar, sy7 sy7Var, c5e c5eVar) {
        return new g5e(wvdVar, sy7Var, c5eVar);
    }

    @Override // defpackage.c0d
    public g5e get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
