package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class c22 implements ld5<b22> {
    public final c0d<wvd> a;
    public final c0d<c4b<uvd.b>> b;
    public final c0d<c4b<Boolean>> c;
    public final c0d<t39> d;
    public final c0d<e6e> e;

    public c22(c0d<wvd> c0dVar, c0d<c4b<uvd.b>> c0dVar2, c0d<c4b<Boolean>> c0dVar3, c0d<t39> c0dVar4, c0d<e6e> c0dVar5) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
    }

    public static c22 create(c0d<wvd> c0dVar, c0d<c4b<uvd.b>> c0dVar2, c0d<c4b<Boolean>> c0dVar3, c0d<t39> c0dVar4, c0d<e6e> c0dVar5) {
        return new c22(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5);
    }

    public static b22 newInstance(wvd wvdVar, c4b<uvd.b> c4bVar, c4b<Boolean> c4bVar2, t39 t39Var, e6e e6eVar) {
        return new b22(wvdVar, c4bVar, c4bVar2, t39Var, e6eVar);
    }

    @Override // defpackage.c0d
    public b22 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
