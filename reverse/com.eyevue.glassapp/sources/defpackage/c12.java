package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class c12 implements ld5<p02.c> {
    public final c0d<ExecutorService> a;
    public final c0d<e6e> b;
    public final c0d<ExecutorService> c;

    public c12(c0d<ExecutorService> c0dVar, c0d<e6e> c0dVar2, c0d<ExecutorService> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static c12 create(c0d<ExecutorService> c0dVar, c0d<e6e> c0dVar2, c0d<ExecutorService> c0dVar3) {
        return new c12(c0dVar, c0dVar2, c0dVar3);
    }

    public static p02.c provideFinalizationCloseable(ExecutorService executorService, e6e e6eVar, ExecutorService executorService2) {
        return (p02.c) ypc.checkNotNullFromProvides(p02.d.r(executorService, e6eVar, executorService2));
    }

    @Override // defpackage.c0d
    public p02.c get() {
        return provideFinalizationCloseable(this.a.get(), this.b.get(), this.c.get());
    }
}
