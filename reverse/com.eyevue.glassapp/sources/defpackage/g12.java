package defpackage;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class g12 implements ld5<LocationManager> {
    public final c0d<Context> a;

    public g12(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static g12 create(c0d<Context> c0dVar) {
        return new g12(c0dVar);
    }

    public static LocationManager provideLocationManager(Context context) {
        return (LocationManager) ypc.checkNotNullFromProvides(p02.d.v(context));
    }

    @Override // defpackage.c0d
    public LocationManager get() {
        return provideLocationManager(this.a.get());
    }
}
