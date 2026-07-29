package com.google.android.gms.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface SettingsClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @kya
    Task<LocationSettingsResponse> checkLocationSettings(@kya LocationSettingsRequest locationSettingsRequest);
}
