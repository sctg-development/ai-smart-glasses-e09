package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gph implements yhc.g {
    public static final String C = "EXTRA_CLOSE_ON_CONNECT";
    public static final String F = "EXTRA_CONNECTION_ONLY";
    public static final String H = "android.bluetooth.devicepicker.extra.FILTER_TYPE";
    public static final int L = 1;
    public static final String M = "WearUnsuitableOutputPlaybackSuppressionResolverListener:WakeLock";
    public static final long N = TimeUnit.MINUTES.toMillis(5);
    public static final String f = "com.android.settings.panel.action.MEDIA_OUTPUT";
    public static final String m = "com.android.settings.panel.extra.PACKAGE_NAME";
    public final Context a;
    public final long b;
    public final v22 c;

    @l1b
    public final PowerManager.WakeLock d;
    public long e;

    public gph(Context context) {
        this(context, N);
    }

    @l1b
    private static ComponentName getSystemOrSystemUpdatedAppComponent(Context context, Intent intent) {
        ApplicationInfo applicationInfo;
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                return new ComponentName(activityInfo.packageName, activityInfo.name);
            }
        }
        return null;
    }

    private static void launchSystemMediaOutputSwitcherUi(Context context) {
        Intent intentPutExtra = new Intent("com.android.settings.panel.action.MEDIA_OUTPUT").addFlags(268435456).putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName());
        ComponentName systemOrSystemUpdatedAppComponent = getSystemOrSystemUpdatedAppComponent(context, intentPutExtra);
        if (systemOrSystemUpdatedAppComponent != null) {
            intentPutExtra.setComponent(systemOrSystemUpdatedAppComponent);
            context.startActivity(intentPutExtra);
            return;
        }
        Intent intentPutExtra2 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra(C, true).putExtra(F, true).putExtra(H, 1);
        ComponentName systemOrSystemUpdatedAppComponent2 = getSystemOrSystemUpdatedAppComponent(context, intentPutExtra2);
        if (systemOrSystemUpdatedAppComponent2 != null) {
            intentPutExtra2.setComponent(systemOrSystemUpdatedAppComponent2);
            context.startActivity(intentPutExtra2);
        }
    }

    @Override // yhc.g
    public void onEvents(yhc yhcVar, yhc.f fVar) {
        if (x8h.isWear(this.a)) {
            if ((fVar.contains(6) || fVar.contains(5)) && yhcVar.getPlayWhenReady() && yhcVar.getPlaybackSuppressionReason() == 3) {
                yhcVar.pause();
                this.e = this.c.elapsedRealtime();
                PowerManager.WakeLock wakeLock = this.d;
                if (wakeLock != null && !wakeLock.isHeld()) {
                    this.d.acquire(this.b);
                }
                if (fVar.contains(5)) {
                    launchSystemMediaOutputSwitcherUi(this.a);
                    return;
                }
                return;
            }
            if (!fVar.contains(6) || yhcVar.getPlaybackSuppressionReason() != 0 || this.e == ij1.b || this.c.elapsedRealtime() - this.e >= this.b) {
                return;
            }
            this.e = ij1.b;
            yhcVar.play();
            PowerManager.WakeLock wakeLock2 = this.d;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
        }
    }

    public gph(Context context, @nu7(from = 0) long j) {
        this(context, j, v22.a);
    }

    @mkh
    public gph(Context context, @nu7(from = 0) long j, v22 v22Var) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        r80.checkArgument(j >= 0);
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = j;
        this.c = v22Var;
        this.e = ij1.b;
        PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
        if (powerManager != null) {
            wakeLockNewWakeLock = powerManager.newWakeLock(1, M);
            wakeLockNewWakeLock.setReferenceCounted(false);
        } else {
            wakeLockNewWakeLock = null;
        }
        this.d = wakeLockNewWakeLock;
    }
}
