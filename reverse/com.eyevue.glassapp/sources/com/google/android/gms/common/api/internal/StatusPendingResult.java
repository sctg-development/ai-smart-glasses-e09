package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class StatusPendingResult extends BasePendingResult<Status> {
    @Deprecated
    public StatusPendingResult(@kya Looper looper) {
        super(looper);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    @kya
    public final /* bridge */ /* synthetic */ Result createFailedResult(@kya Status status) {
        return status;
    }

    @KeepForSdk
    public StatusPendingResult(@kya GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }
}
