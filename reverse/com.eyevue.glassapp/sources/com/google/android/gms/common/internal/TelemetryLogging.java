package com.google.android.gms.common.internal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class TelemetryLogging {
    private TelemetryLogging() {
    }

    @kya
    @KeepForSdk
    public static TelemetryLoggingClient getClient(@kya Context context) {
        return getClient(context, TelemetryLoggingOptions.zaa);
    }

    @kya
    @KeepForSdk
    public static TelemetryLoggingClient getClient(@kya Context context, @kya TelemetryLoggingOptions telemetryLoggingOptions) {
        return new com.google.android.gms.common.internal.service.zao(context, telemetryLoggingOptions);
    }
}
