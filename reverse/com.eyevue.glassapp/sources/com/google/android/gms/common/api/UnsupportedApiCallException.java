package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final Feature zza;

    @KeepForSdk
    public UnsupportedApiCallException(@kya Feature feature) {
        this.zza = feature;
    }

    @Override // java.lang.Throwable
    @kya
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.zza));
    }
}
