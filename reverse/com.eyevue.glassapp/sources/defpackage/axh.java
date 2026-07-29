package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d
@ce3
public final class axh implements id5<zwh> {
    public final b0d<Executor> a;
    public final b0d<ky4> b;
    public final b0d<qxh> c;
    public final b0d<zsf> d;

    public axh(b0d<Executor> b0dVar, b0d<ky4> b0dVar2, b0d<qxh> b0dVar3, b0d<zsf> b0dVar4) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
    }

    public static axh create(b0d<Executor> b0dVar, b0d<ky4> b0dVar2, b0d<qxh> b0dVar3, b0d<zsf> b0dVar4) {
        return new axh(b0dVar, b0dVar2, b0dVar3, b0dVar4);
    }

    public static zwh newInstance(Executor executor, ky4 ky4Var, qxh qxhVar, zsf zsfVar) {
        return new zwh(executor, ky4Var, qxhVar, zsfVar);
    }

    @Override // defpackage.b0d
    public zwh get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
