package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class kr implements ws2 {
    public static final String e = "AndroidConnectivityMonitor";
    public final Context a;

    @l1b
    public final ConnectivityManager b;

    @l1b
    public Runnable c;
    public final List<ru2<ws2.a>> d = new ArrayList();

    public class a implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ AtomicBoolean a;

        public a(AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@kya Activity activity, Bundle bundle) {
            if (this.a.compareAndSet(true, false)) {
                kr.this.raiseForegroundNotification();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@kya Activity activity) {
            if (this.a.compareAndSet(true, false)) {
                kr.this.raiseForegroundNotification();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@kya Activity activity, @kya Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@kya Activity activity) {
            if (this.a.compareAndSet(true, false)) {
                kr.this.raiseForegroundNotification();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@kya Activity activity) {
        }
    }

    public class b implements ComponentCallbacks2 {
        public final /* synthetic */ AtomicBoolean a;

        public b(AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@kya Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i == 20) {
                this.a.set(true);
            }
        }
    }

    @pxf(24)
    public class c extends ConnectivityManager.NetworkCallback {
        private c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            kr.this.raiseCallbacks(true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            kr.this.raiseCallbacks(false);
        }

        public /* synthetic */ c(kr krVar, a aVar) {
            this();
        }
    }

    public kr(Context context) {
        n80.hardAssert(context != null, "Context must be non-null", new Object[0]);
        this.a = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        configureBackgroundStateListener();
        configureNetworkMonitoring();
    }

    private void configureBackgroundStateListener() {
        Application application = (Application) this.a.getApplicationContext();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        application.registerActivityLifecycleCallbacks(new a(atomicBoolean));
        application.registerComponentCallbacks(new b(atomicBoolean));
    }

    private void configureNetworkMonitoring() {
        a aVar = null;
        if (this.b != null) {
            final c cVar = new c(this, aVar);
            this.b.registerDefaultNetworkCallback(cVar);
            this.c = new Runnable() { // from class: ir
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$configureNetworkMonitoring$0(cVar);
                }
            };
        } else {
            final d dVar = new d(this, aVar);
            this.a.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.c = new Runnable() { // from class: jr
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$configureNetworkMonitoring$1(dVar);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isConnected() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureNetworkMonitoring$0(c cVar) {
        this.b.unregisterNetworkCallback(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureNetworkMonitoring$1(d dVar) {
        this.a.unregisterReceiver(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void raiseCallbacks(boolean z) {
        synchronized (this.d) {
            try {
                Iterator<ru2<ws2.a>> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().accept(z ? ws2.a.REACHABLE : ws2.a.UNREACHABLE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ws2
    public void addCallback(ru2<ws2.a> ru2Var) {
        synchronized (this.d) {
            this.d.add(ru2Var);
        }
    }

    public void raiseForegroundNotification() {
        x59.debug(e, "App has entered the foreground.", new Object[0]);
        if (isConnected()) {
            raiseCallbacks(true);
        }
    }

    @Override // defpackage.ws2
    public void shutdown() {
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
            this.c = null;
        }
    }

    public class d extends BroadcastReceiver {
        public boolean a;

        private d() {
            this.a = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zIsConnected = kr.this.isConnected();
            if (kr.this.isConnected() && !this.a) {
                kr.this.raiseCallbacks(true);
            } else if (!zIsConnected && this.a) {
                kr.this.raiseCallbacks(false);
            }
            this.a = zIsConnected;
        }

        public /* synthetic */ d(kr krVar, a aVar) {
            this();
        }
    }
}
