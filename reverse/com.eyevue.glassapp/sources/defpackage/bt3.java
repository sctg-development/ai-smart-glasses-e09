package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d
@ce3
public final class bt3 implements id5<at3> {
    public final b0d<Executor> a;
    public final b0d<zl0> b;
    public final b0d<qxh> c;
    public final b0d<ky4> d;
    public final b0d<zsf> e;

    public bt3(b0d<Executor> b0dVar, b0d<zl0> b0dVar2, b0d<qxh> b0dVar3, b0d<ky4> b0dVar4, b0d<zsf> b0dVar5) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
    }

    public static bt3 create(b0d<Executor> b0dVar, b0d<zl0> b0dVar2, b0d<qxh> b0dVar3, b0d<ky4> b0dVar4, b0d<zsf> b0dVar5) {
        return new bt3(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5);
    }

    public static at3 newInstance(Executor executor, zl0 zl0Var, qxh qxhVar, ky4 ky4Var, zsf zsfVar) {
        return new at3(executor, zl0Var, qxhVar, ky4Var, zsfVar);
    }

    @Override // defpackage.b0d
    public at3 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
