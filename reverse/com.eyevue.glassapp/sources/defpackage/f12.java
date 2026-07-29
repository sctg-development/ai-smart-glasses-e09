package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class f12 implements ld5<Boolean> {
    public final c0d<Context> a;

    public f12(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static f12 create(c0d<Context> c0dVar) {
        return new f12(c0dVar);
    }

    public static boolean provideIsNearbyPermissionNeverForLocation(Context context) {
        return p02.d.u(context);
    }

    @Override // defpackage.c0d
    public Boolean get() {
        return Boolean.valueOf(provideIsNearbyPermissionNeverForLocation(this.a.get()));
    }
}
