package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import defpackage.cxh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.u59;
import defpackage.wtb;

/* JADX INFO: loaded from: classes3.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final String a = u59.tagWithPrefix("ConstrntProxyUpdtRecvr");
    public static final String b = "androidx.work.impl.background.systemalarm.UpdateProxies";
    public static final String c = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";
    public static final String d = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
    public static final String e = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
    public static final String f = "KEY_NETWORK_STATE_PROXY_ENABLED";

    public class a implements Runnable {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ BroadcastReceiver.PendingResult c;

        public a(final Intent val$intent, final Context val$context, final BroadcastReceiver.PendingResult val$pendingResult) {
            this.a = val$intent;
            this.b = val$context;
            this.c = val$pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.a.getBooleanExtra(ConstraintProxyUpdateReceiver.c, false);
                boolean booleanExtra2 = this.a.getBooleanExtra(ConstraintProxyUpdateReceiver.d, false);
                boolean booleanExtra3 = this.a.getBooleanExtra(ConstraintProxyUpdateReceiver.e, false);
                boolean booleanExtra4 = this.a.getBooleanExtra(ConstraintProxyUpdateReceiver.f, false);
                u59.get().debug(ConstraintProxyUpdateReceiver.a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                wtb.setComponentEnabled(this.b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                wtb.setComponentEnabled(this.b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                wtb.setComponentEnabled(this.b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                wtb.setComponentEnabled(this.b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.c.finish();
            }
        }
    }

    public static Intent newConstraintProxyUpdateIntent(Context context, boolean batteryNotLowProxyEnabled, boolean batteryChargingProxyEnabled, boolean storageNotLowProxyEnabled, boolean networkStateProxyEnabled) {
        Intent intent = new Intent(b);
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra(c, batteryNotLowProxyEnabled).putExtra(d, batteryChargingProxyEnabled).putExtra(e, storageNotLowProxyEnabled).putExtra(f, networkStateProxyEnabled);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@kya final Context context, @l1b final Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (b.equals(action)) {
            cxh.getInstance(context).getWorkTaskExecutor().executeOnBackgroundThread(new a(intent, context, goAsync()));
        } else {
            u59.get().debug(a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        }
    }
}
