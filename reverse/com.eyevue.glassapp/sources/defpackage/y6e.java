package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.WallTime"})
@ce3
public final class y6e implements id5<g6e> {
    public final b0d<t22> a;

    public y6e(b0d<t22> b0dVar) {
        this.a = b0dVar;
    }

    public static g6e config(t22 t22Var) {
        return (g6e) aqc.checkNotNullFromProvides(x6e.a(t22Var));
    }

    public static y6e create(b0d<t22> b0dVar) {
        return new y6e(b0dVar);
    }

    @Override // defpackage.b0d
    public g6e get() {
        return config(this.a.get());
    }
}
