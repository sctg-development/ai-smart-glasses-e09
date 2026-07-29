package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
@Deprecated
public class WakeLockTracker {
    private static final WakeLockTracker zza = new WakeLockTracker();

    @kya
    @KeepForSdk
    public static WakeLockTracker getInstance() {
        return zza;
    }

    @KeepForSdk
    public void registerAcquireEvent(@kya Context context, @kya Intent intent, @kya String str, @kya String str2, @kya String str3, int i, @kya String str4) {
    }

    @KeepForSdk
    public void registerDeadlineEvent(@kya Context context, @kya String str, @kya String str2, @kya String str3, int i, @kya List<String> list, boolean z, long j) {
    }

    @KeepForSdk
    public void registerEvent(@kya Context context, @kya String str, int i, @kya String str2, @kya String str3, @kya String str4, int i2, @kya List<String> list) {
    }

    @KeepForSdk
    public void registerReleaseEvent(@kya Context context, @kya Intent intent) {
    }

    @KeepForSdk
    public void registerEvent(@kya Context context, @kya String str, int i, @kya String str2, @kya String str3, @kya String str4, int i2, @kya List<String> list, long j) {
    }
}
