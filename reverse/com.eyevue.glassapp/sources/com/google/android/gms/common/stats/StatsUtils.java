package com.google.android.gms.common.stats;

import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
@Deprecated
public class StatsUtils {
    @kya
    @KeepForSdk
    public static String getEventKey(@kya PowerManager.WakeLock wakeLock, @kya String str) {
        String strValueOf = String.valueOf((((long) Process.myPid()) << 32) | ((long) System.identityHashCode(wakeLock)));
        if (true == TextUtils.isEmpty(str)) {
            str = "";
        }
        return String.valueOf(strValueOf).concat(String.valueOf(str));
    }
}
