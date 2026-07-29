package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"javax.inject.Named"})
@ce3
public final class o7e implements id5<n7e> {
    public final b0d<Context> a;
    public final b0d<String> b;
    public final b0d<Integer> c;

    public o7e(b0d<Context> b0dVar, b0d<String> b0dVar2, b0d<Integer> b0dVar3) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
    }

    public static o7e create(b0d<Context> b0dVar, b0d<String> b0dVar2, b0d<Integer> b0dVar3) {
        return new o7e(b0dVar, b0dVar2, b0dVar3);
    }

    public static n7e newInstance(Context context, String str, int i) {
        return new n7e(context, str, i);
    }

    @Override // defpackage.b0d
    public n7e get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get().intValue());
    }
}
