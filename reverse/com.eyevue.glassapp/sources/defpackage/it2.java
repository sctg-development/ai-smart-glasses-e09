package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class it2 implements ld5<ht2> {
    public final c0d<v12> a;
    public final c0d<tr2.a> b;
    public final c0d<e6e> c;

    public it2(c0d<v12> c0dVar, c0d<tr2.a> c0dVar2, c0d<e6e> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static it2 create(c0d<v12> c0dVar, c0d<tr2.a> c0dVar2, c0d<e6e> c0dVar3) {
        return new it2(c0dVar, c0dVar2, c0dVar3);
    }

    public static ht2 newInstance(v12 v12Var, tr2.a aVar, e6e e6eVar) {
        return new ht2(v12Var, aVar, e6eVar);
    }

    @Override // defpackage.c0d
    public ht2 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
