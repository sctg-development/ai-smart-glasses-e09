package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class cs2 implements ld5<lcg> {
    public final c0d<e6e> a;
    public final c0d<jcg> b;

    public cs2(c0d<e6e> c0dVar, c0d<jcg> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static cs2 create(c0d<e6e> c0dVar, c0d<jcg> c0dVar2) {
        return new cs2(c0dVar, c0dVar2);
    }

    public static lcg providesOperationTimeoutConf(e6e e6eVar, jcg jcgVar) {
        return (lcg) ypc.checkNotNullFromProvides(wr2.p(e6eVar, jcgVar));
    }

    @Override // defpackage.c0d
    public lcg get() {
        return providesOperationTimeoutConf(this.a.get(), this.b.get());
    }
}
