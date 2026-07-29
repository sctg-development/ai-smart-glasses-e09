package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class z14 implements ld5<lcg> {
    public final c0d<e6e> a;

    public z14(c0d<e6e> c0dVar) {
        this.a = c0dVar;
    }

    public static z14 create(c0d<e6e> c0dVar) {
        return new z14(c0dVar);
    }

    public static lcg providesConnectTimeoutConf(e6e e6eVar) {
        return (lcg) ypc.checkNotNullFromProvides(v14.f(e6eVar));
    }

    @Override // defpackage.c0d
    public lcg get() {
        return providesConnectTimeoutConf(this.a.get());
    }
}
