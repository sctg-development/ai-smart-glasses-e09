package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class t4e implements ld5<s4e> {
    public final c0d<q4e> a;
    public final c0d<e6e> b;

    public t4e(c0d<q4e> c0dVar, c0d<e6e> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static t4e create(c0d<q4e> c0dVar, c0d<e6e> c0dVar2) {
        return new t4e(c0dVar, c0dVar2);
    }

    public static s4e newInstance(q4e q4eVar, e6e e6eVar) {
        return new s4e(q4eVar, e6eVar);
    }

    @Override // defpackage.c0d
    public s4e get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
