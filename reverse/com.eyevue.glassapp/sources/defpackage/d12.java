package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class d12 implements ld5<Boolean> {
    public final c0d<Context> a;
    public final c0d<Integer> b;

    public d12(c0d<Context> c0dVar, c0d<Integer> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static d12 create(c0d<Context> c0dVar, c0d<Integer> c0dVar2) {
        return new d12(c0dVar, c0dVar2);
    }

    public static boolean provideIsAndroidWear(Context context, int i) {
        return p02.d.s(context, i);
    }

    @Override // defpackage.c0d
    public Boolean get() {
        return Boolean.valueOf(provideIsAndroidWear(this.a.get(), this.b.get().intValue()));
    }
}
