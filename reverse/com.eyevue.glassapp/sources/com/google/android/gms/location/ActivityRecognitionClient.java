package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.y6c;
import defpackage.zmd;

/* JADX INFO: loaded from: classes4.dex */
public interface ActivityRecognitionClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    Task<Void> removeActivityTransitionUpdates(@kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    Task<Void> removeActivityUpdates(@kya PendingIntent pendingIntent);

    @kya
    Task<Void> removeSleepSegmentUpdates(@kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    Task<Void> requestActivityTransitionUpdates(@kya ActivityTransitionRequest activityTransitionRequest, @kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    Task<Void> requestActivityUpdates(long j, @kya PendingIntent pendingIntent);

    @kya
    @zmd(anyOf = {y6c.y, "com.google.android.gms.permission.ACTIVITY_RECOGNITION"})
    Task<Void> requestSleepSegmentUpdates(@kya PendingIntent pendingIntent, @kya SleepSegmentRequest sleepSegmentRequest);
}
