package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjm;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class uci implements AppMeasurementSdk.OnEventListener {
    public final /* synthetic */ yci a;

    public uci(yci yciVar) {
        Objects.requireNonNull(yciVar);
        this.a = yciVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        yci yciVar = this.a;
        if (yciVar.a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i = jci.g;
            String strZza = zzjm.zza(str2);
            if (strZza != null) {
                str2 = strZza;
            }
            bundle2.putString("events", str2);
            yciVar.a().onMessageTriggered(2, bundle2);
        }
    }
}
