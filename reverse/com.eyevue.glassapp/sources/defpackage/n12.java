package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class n12 implements ld5<Integer> {
    public final c0d<Context> a;

    public n12(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static n12 create(c0d<Context> c0dVar) {
        return new n12(c0dVar);
    }

    public static int provideTargetSdk(Context context) {
        return p02.d.D(context);
    }

    @Override // defpackage.c0d
    public Integer get() {
        return Integer.valueOf(provideTargetSdk(this.a.get()));
    }
}
