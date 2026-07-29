package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class d5e implements ld5<c5e> {
    public final c0d<e6e> a;

    public d5e(c0d<e6e> c0dVar) {
        this.a = c0dVar;
    }

    public static d5e create(c0d<e6e> c0dVar) {
        return new d5e(c0dVar);
    }

    public static c5e newInstance(e6e e6eVar) {
        return new c5e(e6eVar);
    }

    @Override // defpackage.c0d
    public c5e get() {
        return newInstance(this.a.get());
    }
}
