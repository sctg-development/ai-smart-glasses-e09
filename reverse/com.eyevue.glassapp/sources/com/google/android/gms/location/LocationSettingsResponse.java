package com.google.android.gms.location;

import com.google.android.gms.common.api.Response;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class LocationSettingsResponse extends Response<LocationSettingsResult> {
    public LocationSettingsResponse(@kya LocationSettingsResult locationSettingsResult) {
        super(locationSettingsResult);
    }

    @l1b
    public LocationSettingsStates getLocationSettingsStates() {
        return getResult().getLocationSettingsStates();
    }
}
