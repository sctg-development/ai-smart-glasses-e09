package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@ce3
public final class d63 implements id5<c63> {
    public final b0d<Context> a;
    public final b0d<t22> b;
    public final b0d<t22> c;

    public d63(b0d<Context> b0dVar, b0d<t22> b0dVar2, b0d<t22> b0dVar3) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
    }

    public static d63 create(b0d<Context> b0dVar, b0d<t22> b0dVar2, b0d<t22> b0dVar3) {
        return new d63(b0dVar, b0dVar2, b0dVar3);
    }

    public static c63 newInstance(Context context, t22 t22Var, t22 t22Var2) {
        return new c63(context, t22Var, t22Var2);
    }

    @Override // defpackage.b0d
    public c63 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
