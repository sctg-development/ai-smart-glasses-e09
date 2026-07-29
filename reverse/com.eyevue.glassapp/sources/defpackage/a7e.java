package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.Monotonic"})
@ce3
public final class a7e implements id5<qxh> {
    public final b0d<Context> a;
    public final b0d<ky4> b;
    public final b0d<g6e> c;
    public final b0d<t22> d;

    public a7e(b0d<Context> b0dVar, b0d<ky4> b0dVar2, b0d<g6e> b0dVar3, b0d<t22> b0dVar4) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
    }

    public static a7e create(b0d<Context> b0dVar, b0d<ky4> b0dVar2, b0d<g6e> b0dVar3, b0d<t22> b0dVar4) {
        return new a7e(b0dVar, b0dVar2, b0dVar3, b0dVar4);
    }

    public static qxh workScheduler(Context context, ky4 ky4Var, g6e g6eVar, t22 t22Var) {
        return (qxh) aqc.checkNotNullFromProvides(z6e.b(context, ky4Var, g6eVar, t22Var));
    }

    @Override // defpackage.b0d
    public qxh get() {
        return workScheduler(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
