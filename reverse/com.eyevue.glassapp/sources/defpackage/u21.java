package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class u21 implements ld5<t21> {
    public final c0d<Context> a;

    public u21(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static u21 create(c0d<Context> c0dVar) {
        return new u21(c0dVar);
    }

    public static t21 newInstance(Context context) {
        return new t21(context);
    }

    @Override // defpackage.c0d
    public t21 get() {
        return newInstance(this.a.get());
    }
}
