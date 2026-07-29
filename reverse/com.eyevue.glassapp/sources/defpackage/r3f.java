package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class r3f {
    public static volatile r3f d = null;
    public static final String e = "ConnectivityMonitor";
    public final c a;

    @k07("this")
    public final Set<vs2.a> b = new HashSet();

    @k07("this")
    public boolean c;

    public class a implements vu6.b<ConnectivityManager> {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // vu6.b
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    public class b implements vs2.a {
        public b() {
        }

        @Override // vs2.a
        public void onConnectivityChanged(boolean z) {
            ArrayList arrayList;
            synchronized (r3f.this) {
                arrayList = new ArrayList(r3f.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((vs2.a) it.next()).onConnectivityChanged(z);
            }
        }
    }

    public interface c {
        boolean register();

        void unregister();
    }

    @smd(24)
    public static final class d implements c {
        public boolean a;
        public final vs2.a b;
        public final vu6.b<ConnectivityManager> c;
        public final ConnectivityManager.NetworkCallback d = new a();

        public class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: r3f$d$a$a, reason: collision with other inner class name */
            public class RunnableC0624a implements Runnable {
                public final /* synthetic */ boolean a;

                public RunnableC0624a(boolean z) {
                    this.a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.a);
                }
            }

            public a() {
            }

            private void postOnConnectivityChange(boolean z) {
                z8h.postOnUiThread(new RunnableC0624a(z));
            }

            public void a(boolean z) {
                z8h.assertMainThread();
                d dVar = d.this;
                boolean z2 = dVar.a;
                dVar.a = z;
                if (z2 != z) {
                    dVar.b.onConnectivityChanged(z);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@kya Network network) {
                postOnConnectivityChange(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@kya Network network) {
                postOnConnectivityChange(false);
            }
        }

        public d(vu6.b<ConnectivityManager> bVar, vs2.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // r3f.c
        @nrf({"MissingPermission"})
        public boolean register() {
            this.a = this.c.get().getActiveNetwork() != null;
            try {
                this.c.get().registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }

        @Override // r3f.c
        public void unregister() {
            this.c.get().unregisterNetworkCallback(this.d);
        }
    }

    public static final class e implements c {
        public final Context a;
        public final vs2.a b;
        public final vu6.b<ConnectivityManager> c;
        public boolean d;
        public final BroadcastReceiver e = new a();

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@kya Context context, Intent intent) {
                e eVar = e.this;
                boolean z = eVar.d;
                eVar.d = eVar.a();
                if (z != e.this.d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("connectivity changed, isConnected: ");
                        sb.append(e.this.d);
                    }
                    e eVar2 = e.this;
                    eVar2.b.onConnectivityChanged(eVar2.d);
                }
            }
        }

        public e(Context context, vu6.b<ConnectivityManager> bVar, vs2.a aVar) {
            this.a = context.getApplicationContext();
            this.c = bVar;
            this.b = aVar;
        }

        @nrf({"MissingPermission"})
        public boolean a() {
            try {
                NetworkInfo activeNetworkInfo = this.c.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
                }
                return true;
            }
        }

        @Override // r3f.c
        public boolean register() {
            this.d = a();
            try {
                this.a.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                return true;
            } catch (SecurityException e) {
                if (!Log.isLoggable("ConnectivityMonitor", 5)) {
                    return false;
                }
                Log.w("ConnectivityMonitor", "Failed to register", e);
                return false;
            }
        }

        @Override // r3f.c
        public void unregister() {
            this.a.unregisterReceiver(this.e);
        }
    }

    private r3f(@kya Context context) {
        this.a = new d(vu6.memorize(new a(context)), new b());
    }

    public static r3f a(@kya Context context) {
        if (d == null) {
            synchronized (r3f.class) {
                try {
                    if (d == null) {
                        d = new r3f(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    @mkh
    public static void c() {
        d = null;
    }

    @k07("this")
    private void maybeRegisterReceiver() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.a.register();
    }

    @k07("this")
    private void maybeUnregisterReceiver() {
        if (this.c && this.b.isEmpty()) {
            this.a.unregister();
            this.c = false;
        }
    }

    public synchronized void b(vs2.a aVar) {
        this.b.add(aVar);
        maybeRegisterReceiver();
    }

    public synchronized void d(vs2.a aVar) {
        this.b.remove(aVar);
        maybeUnregisterReceiver();
    }
}
