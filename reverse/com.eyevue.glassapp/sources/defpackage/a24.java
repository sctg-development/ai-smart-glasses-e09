package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class a24 implements ld5<lcg> {
    public final c0d<e6e> a;

    public a24(c0d<e6e> c0dVar) {
        this.a = c0dVar;
    }

    public static a24 create(c0d<e6e> c0dVar) {
        return new a24(c0dVar);
    }

    public static lcg providesDisconnectTimeoutConf(e6e e6eVar) {
        return (lcg) ypc.checkNotNullFromProvides(v14.g(e6eVar));
    }

    @Override // defpackage.c0d
    public lcg get() {
        return providesDisconnectTimeoutConf(this.a.get());
    }
}
