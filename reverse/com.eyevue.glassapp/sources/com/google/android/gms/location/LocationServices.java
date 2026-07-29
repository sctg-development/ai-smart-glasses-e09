package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.location.zzau;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.internal.location.zzbv;
import com.google.android.gms.internal.location.zzbz;
import com.google.android.gms.internal.location.zzcc;
import com.google.android.gms.internal.location.zzce;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class LocationServices {

    @kya
    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API = zzbp.zzb;

    @kya
    @Deprecated
    public static final FusedLocationProviderApi FusedLocationApi = new zzau();

    @kya
    @Deprecated
    public static final GeofencingApi GeofencingApi = new zzbv();

    @kya
    @Deprecated
    public static final SettingsApi SettingsApi = new zzcc();

    private LocationServices() {
    }

    @kya
    public static FusedLocationProviderClient getFusedLocationProviderClient(@kya Activity activity) {
        return new zzbp(activity);
    }

    @kya
    public static GeofencingClient getGeofencingClient(@kya Activity activity) {
        return new zzbz(activity);
    }

    @kya
    public static SettingsClient getSettingsClient(@kya Activity activity) {
        return new zzce(activity);
    }

    @kya
    public static FusedLocationProviderClient getFusedLocationProviderClient(@kya Context context) {
        return new zzbp(context);
    }

    @kya
    public static GeofencingClient getGeofencingClient(@kya Context context) {
        return new zzbz(context);
    }

    @kya
    public static SettingsClient getSettingsClient(@kya Context context) {
        return new zzce(context);
    }
}
