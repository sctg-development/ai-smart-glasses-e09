package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import defpackage.kya;
import defpackage.y6c;
import defpackage.zmd;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface ActivityRecognitionApi {
    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    PendingResult<Status> removeActivityUpdates(@kya GoogleApiClient googleApiClient, @kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    PendingResult<Status> requestActivityUpdates(@kya GoogleApiClient googleApiClient, long j, @kya PendingIntent pendingIntent);
}
