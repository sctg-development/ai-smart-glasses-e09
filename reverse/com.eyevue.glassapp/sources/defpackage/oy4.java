package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@f8e("javax.inject.Singleton")
@k2d({"javax.inject.Named"})
@ce3
public final class oy4 implements id5<String> {
    public final b0d<Context> a;

    public oy4(b0d<Context> b0dVar) {
        this.a = b0dVar;
    }

    public static oy4 create(b0d<Context> b0dVar) {
        return new oy4(b0dVar);
    }

    public static String packageName(Context context) {
        return (String) aqc.checkNotNullFromProvides(my4.d(context));
    }

    @Override // defpackage.b0d
    public String get() {
        return packageName(this.a.get());
    }
}
