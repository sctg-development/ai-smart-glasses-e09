package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.cxh;
import defpackage.u59;

/* JADX INFO: loaded from: classes3.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = u59.tagWithPrefix("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        u59.get().debug(a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            cxh.getInstance(context).setReschedulePendingResult(goAsync());
        } catch (IllegalStateException e) {
            u59.get().error(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
