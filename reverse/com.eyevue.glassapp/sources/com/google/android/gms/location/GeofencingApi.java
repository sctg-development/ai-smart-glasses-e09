package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import defpackage.kya;
import defpackage.y6c;
import defpackage.zmd;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface GeofencingApi {
    @kya
    @zmd(y6c.H)
    PendingResult<Status> addGeofences(@kya GoogleApiClient googleApiClient, @kya GeofencingRequest geofencingRequest, @kya PendingIntent pendingIntent);

    @kya
    @zmd(y6c.H)
    @Deprecated
    PendingResult<Status> addGeofences(@kya GoogleApiClient googleApiClient, @kya List<Geofence> list, @kya PendingIntent pendingIntent);

    @kya
    PendingResult<Status> removeGeofences(@kya GoogleApiClient googleApiClient, @kya PendingIntent pendingIntent);

    @kya
    PendingResult<Status> removeGeofences(@kya GoogleApiClient googleApiClient, @kya List<String> list);
}
