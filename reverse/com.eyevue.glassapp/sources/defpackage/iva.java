package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class iva {

    @l1b
    public static iva f;
    public final Executor a;
    public final CopyOnWriteArrayList<d> b;
    public final Object c;

    @k07("lock")
    public int d;

    @k07("lock")
    public boolean e;

    @smd(31)
    public static final class b {

        public static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
            public final iva a;

            public a(iva ivaVar) {
                this.a = ivaVar;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.a.updateNetworkType(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        private b() {
        }

        public static void disambiguate4gAnd5gNsa(Context context, iva ivaVar) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) r80.checkNotNull((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(ivaVar);
                telephonyManager.registerTelephonyCallback(ivaVar.a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                ivaVar.updateNetworkType(5);
            }
        }
    }

    public interface c {
        void onNetworkTypeChanged(int i);
    }

    public final class d {
        public final WeakReference<c> a;
        public final Executor b;

        public d(c cVar, Executor executor) {
            this.a = new WeakReference<>(cVar);
            this.b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnNetworkTypeChanged$0() {
            c cVar = this.a.get();
            if (cVar != null) {
                cVar.onNetworkTypeChanged(iva.this.getNetworkType());
            }
        }

        public void callOnNetworkTypeChanged() {
            this.b.execute(new Runnable() { // from class: mva
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callOnNetworkTypeChanged$0();
                }
            });
        }

        public boolean canBeRemoved() {
            return this.a.get() == null;
        }
    }

    public final class e extends BroadcastReceiver {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0(Context context) {
            iva.this.handleConnectivityActionBroadcast(context);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            iva.this.a.execute(new Runnable() { // from class: nva
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onReceive$0(context);
                }
            });
        }
    }

    private iva(final Context context) {
        Executor executor = gm0.get();
        this.a = executor;
        this.b = new CopyOnWriteArrayList<>();
        this.c = new Object();
        this.d = 0;
        executor.execute(new Runnable() { // from class: hva
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(context);
            }
        });
    }

    public static synchronized iva getInstance(Context context) {
        try {
            if (f == null) {
                f = new iva(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    private static int getMobileNetworkType(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Build.VERSION.SDK_INT >= 29 ? 9 : 0;
        }
    }

    private static int getNetworkTypeFromConnectivityManager(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return getMobileNetworkType(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectivityActionBroadcast(Context context) {
        int networkTypeFromConnectivityManager = getNetworkTypeFromConnectivityManager(context);
        if (Build.VERSION.SDK_INT < 31 || networkTypeFromConnectivityManager != 5) {
            updateNetworkType(networkTypeFromConnectivityManager);
        } else {
            b.disambiguate4gAnd5gNsa(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: init, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    private void removeClearedReferences() {
        for (d dVar : this.b) {
            if (dVar.canBeRemoved()) {
                this.b.remove(dVar);
            }
        }
    }

    @mkh
    public static synchronized void resetForTests() {
        f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkType(int i) {
        removeClearedReferences();
        synchronized (this.c) {
            try {
                if (this.e && this.d == i) {
                    return;
                }
                this.e = true;
                this.d = i;
                Iterator<d> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().callOnNetworkTypeChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getNetworkType() {
        int i;
        synchronized (this.c) {
            i = this.d;
        }
        return i;
    }

    @Deprecated
    @xp7(imports = {"android.os.Handler", "android.os.Looper"}, replacement = "this.register(listener, new Handler(Looper.getMainLooper())::post)")
    public void register(c cVar) {
        register(cVar, new ip2(new Handler(Looper.getMainLooper())));
    }

    public void register(c cVar, Executor executor) {
        boolean z;
        removeClearedReferences();
        d dVar = new d(cVar, executor);
        synchronized (this.c) {
            this.b.add(dVar);
            z = this.e;
        }
        if (z) {
            dVar.callOnNetworkTypeChanged();
        }
    }
}
