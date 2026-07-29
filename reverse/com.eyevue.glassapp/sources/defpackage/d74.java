package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d
@ee3
public final class d74 implements ld5<c74> {
    public final c0d<v12> a;
    public final c0d<g74> b;

    public d74(c0d<v12> c0dVar, c0d<g74> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static d74 create(c0d<v12> c0dVar, c0d<g74> c0dVar2) {
        return new d74(c0dVar, c0dVar2);
    }

    public static c74 newInstance(v12 v12Var, g74 g74Var) {
        return new c74(v12Var, g74Var);
    }

    @Override // defpackage.c0d
    public c74 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
