package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public class b71 {
    public static final int i = 6000;
    public final Context b;
    public final BluetoothAdapter c;
    public final dd1 d;
    public final boolean e;
    public b g;
    public s71 h;
    public String a = getClass().getSimpleName();
    public final Handler f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: a71
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return this.a.d(message);
        }
    });

    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                if (intExtra2 == -1) {
                    return;
                }
                n48.i(b71.this.a, "ACTION_STATE_CHANGED", "state : " + intExtra2 + ", prevState : " + intExtra);
                if (intExtra == intExtra2) {
                    return;
                }
                if (10 == intExtra2) {
                    b71.this.g(false);
                } else if (12 == intExtra2) {
                    b71.this.g(true);
                }
            }
        }
    }

    public b71(Context context) {
        this.b = (Context) oc2.checkNotNull(context, "Context can not be null.");
        oc2.setMainContext(context);
        this.e = c81.hasBle(context);
        this.d = new dd1();
        this.h = s71.createDefault();
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        this.c = adapter == null ? BluetoothAdapter.getDefaultAdapter() : adapter;
        a();
        n48.i(this.a, "init", "clazz : " + this);
    }

    private void a() {
        if (this.g != null || this.b == null) {
            return;
        }
        this.g = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.b.registerReceiver(this.g, intentFilter);
    }

    private void b() {
        Context context;
        b bVar = this.g;
        if (bVar == null || (context = this.b) == null) {
            return;
        }
        context.unregisterReceiver(bVar);
        this.g = null;
    }

    public void addOnBtAssistantCallback(xkb xkbVar) {
        this.d.addCallback(xkbVar);
    }

    public void c(int i2, BluetoothDevice bluetoothDevice, long j) {
        l(i2);
        if (j < 0) {
            j = 0;
        }
        if (bluetoothDevice == null) {
            this.f.sendEmptyMessageDelayed(i2, j);
        } else {
            Handler handler = this.f;
            handler.sendMessageDelayed(handler.obtainMessage(i2, bluetoothDevice), j);
        }
    }

    public void configure(s71 s71Var) {
        if (s71Var == null) {
            return;
        }
        this.h = s71Var;
    }

    public boolean d(@kya Message message) {
        return true;
    }

    public boolean e(int i2) {
        return this.f.hasMessages(i2);
    }

    public boolean f(String str, BluetoothDevice bluetoothDevice) {
        if (!oc2.checkHasConnectPermission(this.b)) {
            n48.w(this.a, str, "Missing connect permissions.");
            return true;
        }
        if (bluetoothDevice == null) {
            n48.w(this.a, str, "Device is null.");
            return true;
        }
        if (c81.isBluetoothEnable()) {
            return false;
        }
        n48.w(this.a, str, "Bluetooth is off.");
        return true;
    }

    public void g(boolean z) {
        this.d.onAdapterStatus(z, this.e);
    }

    public s71 getBluetoothOption() {
        return this.h;
    }

    public boolean isBluetoothEnable() {
        BluetoothAdapter bluetoothAdapter = this.c;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    public String j(BluetoothDevice bluetoothDevice) {
        return k(bluetoothDevice, true);
    }

    public String k(BluetoothDevice bluetoothDevice, boolean z) {
        return c81.printBtDeviceInfo(this.b, bluetoothDevice, z);
    }

    public void l(int i2) {
        this.f.removeMessages(i2);
    }

    public void m(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.f.post(runnable);
        }
    }

    public void release() {
        b();
        this.f.removeCallbacksAndMessages(null);
        this.d.release();
        n48.i(this.a, "release", "clazz : " + this);
    }

    public void removeOnBtAssistantCallback(xkb xkbVar) {
        this.d.removeCallback(xkbVar);
    }
}
