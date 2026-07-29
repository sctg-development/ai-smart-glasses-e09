package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@ce3
public final class x5h implements id5<w5h> {
    public final b0d<Context> a;
    public final b0d<zl0> b;
    public final b0d<ky4> c;
    public final b0d<qxh> d;
    public final b0d<Executor> e;
    public final b0d<zsf> f;
    public final b0d<t22> g;
    public final b0d<t22> h;
    public final b0d<q12> i;

    public x5h(b0d<Context> b0dVar, b0d<zl0> b0dVar2, b0d<ky4> b0dVar3, b0d<qxh> b0dVar4, b0d<Executor> b0dVar5, b0d<zsf> b0dVar6, b0d<t22> b0dVar7, b0d<t22> b0dVar8, b0d<q12> b0dVar9) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
        this.f = b0dVar6;
        this.g = b0dVar7;
        this.h = b0dVar8;
        this.i = b0dVar9;
    }

    public static x5h create(b0d<Context> b0dVar, b0d<zl0> b0dVar2, b0d<ky4> b0dVar3, b0d<qxh> b0dVar4, b0d<Executor> b0dVar5, b0d<zsf> b0dVar6, b0d<t22> b0dVar7, b0d<t22> b0dVar8, b0d<q12> b0dVar9) {
        return new x5h(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5, b0dVar6, b0dVar7, b0dVar8, b0dVar9);
    }

    public static w5h newInstance(Context context, zl0 zl0Var, ky4 ky4Var, qxh qxhVar, Executor executor, zsf zsfVar, t22 t22Var, t22 t22Var2, q12 q12Var) {
        return new w5h(context, zl0Var, ky4Var, qxhVar, executor, zsfVar, t22Var, t22Var2, q12Var);
    }

    @Override // defpackage.b0d
    public w5h get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get());
    }
}
