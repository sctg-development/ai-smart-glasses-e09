package com.google.android.gms.common.wrappers;

import android.content.AttributionSource;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class AttributionSourceWrapper {

    @l1b
    private final AttributionSource zza;

    @KeepForSdk
    public AttributionSourceWrapper(@l1b AttributionSource attributionSource) {
        this.zza = attributionSource;
    }

    @KeepForSdk
    @l1b
    public AttributionSource getAttributionSource() {
        return this.zza;
    }
}
