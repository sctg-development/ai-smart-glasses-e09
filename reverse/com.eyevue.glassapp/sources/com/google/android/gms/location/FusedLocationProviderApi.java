package com.google.android.gms.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import defpackage.kya;
import defpackage.l1b;
import defpackage.y6c;
import defpackage.zmd;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface FusedLocationProviderApi {

    @kya
    @Deprecated
    public static final String KEY_LOCATION_CHANGED = "com.google.android.location.LOCATION";

    @kya
    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @kya
    PendingResult<Status> flushLocations(@kya GoogleApiClient googleApiClient);

    @l1b
    @zmd(anyOf = {y6c.I, y6c.H})
    Location getLastLocation(@kya GoogleApiClient googleApiClient);

    @l1b
    @zmd(anyOf = {y6c.I, y6c.H})
    LocationAvailability getLocationAvailability(@kya GoogleApiClient googleApiClient);

    @kya
    PendingResult<Status> removeLocationUpdates(@kya GoogleApiClient googleApiClient, @kya PendingIntent pendingIntent);

    @kya
    PendingResult<Status> removeLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationCallback locationCallback);

    @kya
    PendingResult<Status> removeLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationListener locationListener);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> requestLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationRequest locationRequest, @kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> requestLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationRequest locationRequest, @kya LocationCallback locationCallback, @kya Looper looper);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> requestLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationRequest locationRequest, @kya LocationListener locationListener);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> requestLocationUpdates(@kya GoogleApiClient googleApiClient, @kya LocationRequest locationRequest, @kya LocationListener locationListener, @kya Looper looper);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> setMockLocation(@kya GoogleApiClient googleApiClient, @kya Location location);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    PendingResult<Status> setMockMode(@kya GoogleApiClient googleApiClient, boolean z);
}
