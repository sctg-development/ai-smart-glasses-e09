package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@f8e("javax.inject.Singleton")
@k2d
@ce3
public final class fda implements id5<eda> {
    public final b0d<Context> a;
    public final b0d<c63> b;

    public fda(b0d<Context> b0dVar, b0d<c63> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static fda create(b0d<Context> b0dVar, b0d<c63> b0dVar2) {
        return new fda(b0dVar, b0dVar2);
    }

    public static eda newInstance(Context context, Object obj) {
        return new eda(context, (c63) obj);
    }

    @Override // defpackage.b0d
    public eda get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
