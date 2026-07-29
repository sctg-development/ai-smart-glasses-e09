package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRecognition {

    @kya
    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API = com.google.android.gms.internal.location.zzag.zzb;

    @kya
    @Deprecated
    public static final ActivityRecognitionApi ActivityRecognitionApi = new com.google.android.gms.internal.location.zzw();

    private ActivityRecognition() {
    }

    @kya
    public static ActivityRecognitionClient getClient(@kya Activity activity) {
        return new com.google.android.gms.internal.location.zzag(activity);
    }

    @kya
    public static ActivityRecognitionClient getClient(@kya Context context) {
        return new com.google.android.gms.internal.location.zzag(context);
    }
}
