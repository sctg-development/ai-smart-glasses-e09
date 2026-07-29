package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.y6c;
import defpackage.zmd;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface GeofencingClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @kya
    @zmd(y6c.H)
    Task<Void> addGeofences(@kya GeofencingRequest geofencingRequest, @kya PendingIntent pendingIntent);

    @kya
    Task<Void> removeGeofences(@kya PendingIntent pendingIntent);

    @kya
    Task<Void> removeGeofences(@kya List<String> list);
}
