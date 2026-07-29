package defpackage;

import android.location.LocationManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s29 implements Callable {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ t29.j b;

    public /* synthetic */ s29(LocationManager locationManager, t29.j jVar) {
        this.a = locationManager;
        this.b = jVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return t29.lambda$registerGnssStatusCallback$1(this.a, this.b);
    }
}
