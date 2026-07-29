package com.google.android.gms.location;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface SettingsApi {
    @kya
    PendingResult<LocationSettingsResult> checkLocationSettings(@kya GoogleApiClient googleApiClient, @kya LocationSettingsRequest locationSettingsRequest);
}
