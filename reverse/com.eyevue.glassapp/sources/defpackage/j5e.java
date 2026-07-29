package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class j5e implements ld5<i5e> {
    public final c0d<wvd> a;
    public final c0d<sy7> b;
    public final c0d<c5e> c;
    public final c0d<vu> d;

    public j5e(c0d<wvd> c0dVar, c0d<sy7> c0dVar2, c0d<c5e> c0dVar3, c0d<vu> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static j5e create(c0d<wvd> c0dVar, c0d<sy7> c0dVar2, c0d<c5e> c0dVar3, c0d<vu> c0dVar4) {
        return new j5e(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static i5e newInstance(wvd wvdVar, sy7 sy7Var, c5e c5eVar, vu vuVar) {
        return new i5e(wvdVar, sy7Var, c5eVar, vuVar);
    }

    @Override // defpackage.c0d
    public i5e get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
