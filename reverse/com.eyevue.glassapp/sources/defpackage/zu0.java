package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class zu0 extends kc1<Boolean> {
    public static final String i = u59.tagWithPrefix("BatteryChrgTracker");

    public zu0(@kya Context context, @kya pyf taskExecutor) {
        super(context, taskExecutor);
    }

    private boolean isBatteryChangedIntentCharging(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    @Override // defpackage.kc1
    public IntentFilter getIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // defpackage.kc1
    public void onBroadcastReceive(Context context, @kya Intent intent) {
        byte b = 0;
        String action = intent.getAction();
        if (action == null) {
        }
        u59.get().debug(i, String.format("Received %s", action), new Throwable[0]);
        switch (action.hashCode()) {
            case -1886648615:
                if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b = -1;
                }
                break;
            case -54942926:
                b = !action.equals("android.os.action.DISCHARGING") ? (byte) -1 : (byte) 1;
                break;
            case 948344062:
                b = !action.equals("android.os.action.CHARGING") ? (byte) -1 : (byte) 2;
                break;
            case 1019184907:
                b = !action.equals("android.intent.action.ACTION_POWER_CONNECTED") ? (byte) -1 : (byte) 3;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                setState(Boolean.FALSE);
                break;
            case 1:
                setState(Boolean.FALSE);
                break;
            case 2:
                setState(Boolean.TRUE);
                break;
            case 3:
                setState(Boolean.TRUE);
                break;
        }
    }

    @Override // defpackage.hu2
    public Boolean getInitialState() {
        Intent intentRegisterReceiver = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(isBatteryChangedIntentCharging(intentRegisterReceiver));
        }
        u59.get().error(i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}
