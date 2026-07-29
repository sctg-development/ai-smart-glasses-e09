package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e("javax.inject.Singleton")
@k2d({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@ce3
public final class zqg implements id5<xqg> {
    public final b0d<t22> a;
    public final b0d<t22> b;
    public final b0d<b6e> c;
    public final b0d<w5h> d;
    public final b0d<zwh> e;

    public zqg(b0d<t22> b0dVar, b0d<t22> b0dVar2, b0d<b6e> b0dVar3, b0d<w5h> b0dVar4, b0d<zwh> b0dVar5) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
    }

    public static zqg create(b0d<t22> b0dVar, b0d<t22> b0dVar2, b0d<b6e> b0dVar3, b0d<w5h> b0dVar4, b0d<zwh> b0dVar5) {
        return new zqg(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5);
    }

    public static xqg newInstance(t22 t22Var, t22 t22Var2, b6e b6eVar, w5h w5hVar, zwh zwhVar) {
        return new xqg(t22Var, t22Var2, b6eVar, w5hVar, zwhVar);
    }

    @Override // defpackage.b0d
    public xqg get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
