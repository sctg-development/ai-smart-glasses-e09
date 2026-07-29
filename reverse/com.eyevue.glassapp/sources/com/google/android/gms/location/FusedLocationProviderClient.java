package com.google.android.gms.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.l1b;
import defpackage.y6c;
import defpackage.zmd;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public interface FusedLocationProviderClient extends HasApiKey<Api.ApiOptions.NoOptions> {

    @kya
    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @kya
    @Deprecated
    public static final String KEY_VERTICAL_ACCURACY = "verticalAccuracy";

    @kya
    Task<Void> flushLocations();

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Location> getCurrentLocation(int i, @l1b CancellationToken cancellationToken);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Location> getCurrentLocation(@kya CurrentLocationRequest currentLocationRequest, @l1b CancellationToken cancellationToken);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Location> getLastLocation();

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Location> getLastLocation(@kya LastLocationRequest lastLocationRequest);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<LocationAvailability> getLocationAvailability();

    @kya
    Task<Void> removeLocationUpdates(@kya PendingIntent pendingIntent);

    @kya
    Task<Void> removeLocationUpdates(@kya LocationCallback locationCallback);

    @kya
    Task<Void> removeLocationUpdates(@kya LocationListener locationListener);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> requestLocationUpdates(@kya LocationRequest locationRequest, @kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> requestLocationUpdates(@kya LocationRequest locationRequest, @kya LocationCallback locationCallback, @l1b Looper looper);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> requestLocationUpdates(@kya LocationRequest locationRequest, @kya LocationListener locationListener, @l1b Looper looper);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> requestLocationUpdates(@kya LocationRequest locationRequest, @kya Executor executor, @kya LocationCallback locationCallback);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> requestLocationUpdates(@kya LocationRequest locationRequest, @kya Executor executor, @kya LocationListener locationListener);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> setMockLocation(@kya Location location);

    @kya
    @zmd(anyOf = {y6c.I, y6c.H})
    Task<Void> setMockMode(boolean z);
}
