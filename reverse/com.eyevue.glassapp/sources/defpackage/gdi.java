package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class gdi implements AppMeasurementSdk.OnEventListener {
    public final /* synthetic */ kdi a;

    public gdi(kdi kdiVar) {
        Objects.requireNonNull(kdiVar);
        this.a = kdiVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (str == null || !jci.zzc(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle(p23.e, bundle);
        this.a.a().onMessageTriggered(3, bundle2);
    }
}
