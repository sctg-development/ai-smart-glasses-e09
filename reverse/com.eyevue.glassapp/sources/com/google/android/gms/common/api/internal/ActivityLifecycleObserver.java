package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public abstract class ActivityLifecycleObserver {
    @kya
    @KeepForSdk
    public static final ActivityLifecycleObserver of(@kya Activity activity) {
        return new zab(zaa.zaa(activity));
    }

    @kya
    @KeepForSdk
    public abstract ActivityLifecycleObserver onStopCallOnce(@kya Runnable runnable);
}
