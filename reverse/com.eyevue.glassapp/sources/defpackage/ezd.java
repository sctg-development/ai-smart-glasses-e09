package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e("javax.inject.Singleton")
@k2d({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic", "javax.inject.Named"})
@ce3
public final class ezd implements id5<dzd> {
    public final b0d<t22> a;
    public final b0d<t22> b;
    public final b0d<ly4> c;
    public final b0d<n7e> d;
    public final b0d<String> e;

    public ezd(b0d<t22> b0dVar, b0d<t22> b0dVar2, b0d<ly4> b0dVar3, b0d<n7e> b0dVar4, b0d<String> b0dVar5) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
    }

    public static ezd create(b0d<t22> b0dVar, b0d<t22> b0dVar2, b0d<ly4> b0dVar3, b0d<n7e> b0dVar4, b0d<String> b0dVar5) {
        return new ezd(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5);
    }

    public static dzd newInstance(t22 t22Var, t22 t22Var2, Object obj, Object obj2, b0d<String> b0dVar) {
        return new dzd(t22Var, t22Var2, (ly4) obj, (n7e) obj2, b0dVar);
    }

    @Override // defpackage.b0d
    public dzd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
