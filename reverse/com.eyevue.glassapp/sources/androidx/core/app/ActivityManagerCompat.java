package androidx.core.app;

import android.app.ActivityManager;
import defpackage.kya;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityManagerCompat {
    private ActivityManagerCompat() {
    }

    public static boolean isLowRamDevice(@kya ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
