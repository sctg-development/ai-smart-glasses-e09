package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class ApiExceptionUtil {
    @kya
    @KeepForSdk
    public static ApiException fromStatus(@kya Status status) {
        return status.hasResolution() ? new ResolvableApiException(status) : new ApiException(status);
    }
}
