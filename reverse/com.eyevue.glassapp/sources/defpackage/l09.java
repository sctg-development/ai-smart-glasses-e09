package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class l09 implements jd5<j09> {
    public final b0d<Context> a;

    public l09(b0d<Context> b0dVar) {
        this.a = b0dVar;
    }

    public static l09 create(b0d<Context> b0dVar) {
        return new l09(b0dVar);
    }

    public static j09 newInstance(Context context) {
        return new j09(context);
    }

    @Override // defpackage.b0d
    public j09 get() {
        return newInstance(this.a.get());
    }
}
