package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class cq extends if6<cq> {
    public static final String c = "AndroidChannelBuilder";

    @i1b
    public static final me9 d = findOkHttp();
    public final ie9<?> a;

    @i1b
    public Context b;

    @nkh
    public static final class b extends he9 {
        public final he9 a;

        @i1b
        public final Context b;

        @i1b
        public final ConnectivityManager c;
        public final Object d = new Object();

        @i07("lock")
        public Runnable e;

        public class a implements Runnable {
            public final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // java.lang.Runnable
            @pxf(21)
            public void run() {
                b.this.c.unregisterNetworkCallback(this.a);
            }
        }

        /* JADX INFO: renamed from: cq$b$b, reason: collision with other inner class name */
        public class RunnableC0294b implements Runnable {
            public final /* synthetic */ d a;

            public RunnableC0294b(d dVar) {
                this.a = dVar;
            }

            @Override // java.lang.Runnable
            @pxf(21)
            public void run() {
                b.this.b.unregisterReceiver(this.a);
            }
        }

        @pxf(24)
        public class c extends ConnectivityManager.NetworkCallback {
            private c() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b.this.a.enterIdle();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onBlockedStatusChanged(Network network, boolean z) {
                if (z) {
                    return;
                }
                b.this.a.enterIdle();
            }
        }

        public class d extends BroadcastReceiver {
            public boolean a;

            private d() {
                this.a = false;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z = this.a;
                boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
                this.a = z2;
                if (!z2 || z) {
                    return;
                }
                b.this.a.enterIdle();
            }
        }

        @nkh
        public b(he9 he9Var, @i1b Context context) {
            this.a = he9Var;
            this.b = context;
            if (context == null) {
                this.c = null;
                return;
            }
            this.c = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                configureNetworkMonitoring();
            } catch (SecurityException e) {
                Log.w(cq.c, "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e);
            }
        }

        @i07("lock")
        private void configureNetworkMonitoring() {
            if (this.c != null) {
                c cVar = new c();
                this.c.registerDefaultNetworkCallback(cVar);
                this.e = new a(cVar);
            } else {
                d dVar = new d();
                this.b.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.e = new RunnableC0294b(dVar);
            }
        }

        private void unregisterNetworkListener() {
            synchronized (this.d) {
                try {
                    Runnable runnable = this.e;
                    if (runnable != null) {
                        runnable.run();
                        this.e = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.as1
        public String authority() {
            return this.a.authority();
        }

        @Override // defpackage.he9
        public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.awaitTermination(j, timeUnit);
        }

        @Override // defpackage.he9
        public void enterIdle() {
            this.a.enterIdle();
        }

        @Override // defpackage.he9
        public ys2 getState(boolean z) {
            return this.a.getState(z);
        }

        @Override // defpackage.he9
        public boolean isShutdown() {
            return this.a.isShutdown();
        }

        @Override // defpackage.he9
        public boolean isTerminated() {
            return this.a.isTerminated();
        }

        @Override // defpackage.as1
        public <RequestT, ResponseT> l02<RequestT, ResponseT> newCall(hea<RequestT, ResponseT> heaVar, bm1 bm1Var) {
            return this.a.newCall(heaVar, bm1Var);
        }

        @Override // defpackage.he9
        public void notifyWhenStateChanged(ys2 ys2Var, Runnable runnable) {
            this.a.notifyWhenStateChanged(ys2Var, runnable);
        }

        @Override // defpackage.he9
        public void resetConnectBackoff() {
            this.a.resetConnectBackoff();
        }

        @Override // defpackage.he9
        public he9 shutdown() {
            unregisterNetworkListener();
            return this.a.shutdown();
        }

        @Override // defpackage.he9
        public he9 shutdownNow() {
            unregisterNetworkListener();
            return this.a.shutdownNow();
        }
    }

    private cq(String str) {
        me9 me9Var = d;
        if (me9Var == null) {
            throw new UnsupportedOperationException("Unable to load OkHttpChannelProvider");
        }
        this.a = ky7.builderForTarget(me9Var, str);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 4 */
    private static me9 findOkHttp() {
        try {
            try {
                me9 me9Var = (me9) djb.class.asSubclass(me9.class).getConstructor(null).newInstance(null);
                if (ky7.isAvailable(me9Var)) {
                    return me9Var;
                }
                Log.w(c, "OkHttpChannelProvider.isAvailable() returned false");
                return null;
            } catch (Exception e) {
                Log.w(c, "Failed to construct OkHttpChannelProvider", e);
                return null;
            }
        } catch (ClassCastException e2) {
            Log.w(c, "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e2);
            return null;
        }
    }

    public static cq forAddress(String str, int i) {
        return forTarget(b07.authorityFromHostAndPort(str, i));
    }

    public static cq forTarget(String str) {
        return new cq(str);
    }

    @h55("https://github.com/grpc/grpc-java/issues/6043")
    @Deprecated
    @xp7(imports = {"io.grpc.android.AndroidChannelBuilder"}, replacement = "AndroidChannelBuilder.usingBuilder(builder)")
    public static cq fromBuilder(ie9<?> ie9Var) {
        return usingBuilder(ie9Var);
    }

    public static cq usingBuilder(ie9<?> ie9Var) {
        return new cq(ie9Var);
    }

    @Override // defpackage.if6, defpackage.hf6
    public ie9<?> a() {
        return this.a;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public he9 build() {
        return new b(this.a.build(), this.b);
    }

    public cq context(Context context) {
        this.b = context;
        return this;
    }

    private cq(ie9<?> ie9Var) {
        this.a = (ie9) bqc.checkNotNull(ie9Var, "delegateBuilder");
    }
}
