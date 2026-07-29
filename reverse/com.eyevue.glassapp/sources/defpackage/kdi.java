package defpackage;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class kdi implements k9i {
    public final qn.b a;
    public final AppMeasurementSdk b;
    public final gdi c;

    public kdi(AppMeasurementSdk appMeasurementSdk, qn.b bVar) {
        this.a = bVar;
        this.b = appMeasurementSdk;
        gdi gdiVar = new gdi(this);
        this.c = gdiVar;
        appMeasurementSdk.registerOnMeasurementEventListener(gdiVar);
    }

    public final /* synthetic */ qn.b a() {
        return this.a;
    }

    @Override // defpackage.k9i
    public final qn.b zza() {
        return this.a;
    }

    @Override // defpackage.k9i
    public final void zzb(Set set) {
    }

    @Override // defpackage.k9i
    public final void zzc() {
    }
}
