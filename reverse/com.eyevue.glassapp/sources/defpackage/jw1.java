package defpackage;

import android.content.ContentResolver;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class jw1 implements ld5<iw1> {
    public final c0d<ContentResolver> a;
    public final c0d<LocationManager> b;

    public jw1(c0d<ContentResolver> c0dVar, c0d<LocationManager> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static jw1 create(c0d<ContentResolver> c0dVar, c0d<LocationManager> c0dVar2) {
        return new jw1(c0dVar, c0dVar2);
    }

    public static iw1 newInstance(ContentResolver contentResolver, LocationManager locationManager) {
        return new iw1(contentResolver, locationManager);
    }

    @Override // defpackage.c0d
    public iw1 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
