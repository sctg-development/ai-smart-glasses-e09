package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class yla {

    @dza
    public final String a;

    @dza
    public final s18 b;

    @dza
    public final Executor c;
    public final Context d;
    public int e;
    public s18.c f;

    @k1b
    public jd7 g;

    @dza
    public final id7 h;

    @dza
    public final AtomicBoolean i;

    @dza
    public final ServiceConnection j;

    @dza
    public final Runnable k;

    @dza
    public final Runnable l;

    public static final class a extends s18.c {
        public a(String[] strArr) {
            super(strArr);
        }

        @Override // s18.c
        public boolean isRemote$room_runtime_release() {
            return true;
        }

        @Override // s18.c
        public void onInvalidated(@dza Set<String> set) {
            t08.checkNotNullParameter(set, "tables");
            if (yla.this.getStopped().get()) {
                return;
            }
            try {
                jd7 service = yla.this.getService();
                if (service != null) {
                    int clientId = yla.this.getClientId();
                    Object[] array = set.toArray(new String[0]);
                    t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    service.broadcastInvalidation(clientId, (String[]) array);
                }
            } catch (RemoteException e) {
                Log.w(ksd.b, "Cannot broadcast invalidation", e);
            }
        }
    }

    public static final class b extends id7.b {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onInvalidation$lambda$0(yla ylaVar, String[] strArr) {
            t08.checkNotNullParameter(ylaVar, "this$0");
            t08.checkNotNullParameter(strArr, "$tables");
            ylaVar.getInvalidationTracker().notifyObserversByTableNames((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Override // defpackage.id7
        public void onInvalidation(@dza final String[] strArr) {
            t08.checkNotNullParameter(strArr, "tables");
            Executor executor = yla.this.getExecutor();
            final yla ylaVar = yla.this;
            executor.execute(new Runnable() { // from class: zla
                @Override // java.lang.Runnable
                public final void run() {
                    yla.b.onInvalidation$lambda$0(ylaVar, strArr);
                }
            });
        }
    }

    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@dza ComponentName componentName, @dza IBinder iBinder) {
            t08.checkNotNullParameter(componentName, "name");
            t08.checkNotNullParameter(iBinder, "service");
            yla.this.setService(jd7.b.asInterface(iBinder));
            yla.this.getExecutor().execute(yla.this.getSetUpRunnable());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@dza ComponentName componentName) {
            t08.checkNotNullParameter(componentName, "name");
            yla.this.getExecutor().execute(yla.this.getRemoveObserverRunnable());
            yla.this.setService(null);
        }
    }

    public yla(@dza Context context, @dza String str, @dza Intent intent, @dza s18 s18Var, @dza Executor executor) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(intent, "serviceIntent");
        t08.checkNotNullParameter(s18Var, "invalidationTracker");
        t08.checkNotNullParameter(executor, "executor");
        this.a = str;
        this.b = s18Var;
        this.c = executor;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.h = new b();
        this.i = new AtomicBoolean(false);
        c cVar = new c();
        this.j = cVar;
        this.k = new Runnable() { // from class: wla
            @Override // java.lang.Runnable
            public final void run() {
                yla.setUpRunnable$lambda$1(this.a);
            }
        };
        this.l = new Runnable() { // from class: xla
            @Override // java.lang.Runnable
            public final void run() {
                yla.removeObserverRunnable$lambda$2(this.a);
            }
        };
        Object[] array = s18Var.getTableIdLookup$room_runtime_release().keySet().toArray(new String[0]);
        t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        setObserver(new a((String[]) array));
        applicationContext.bindService(intent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeObserverRunnable$lambda$2(yla ylaVar) {
        t08.checkNotNullParameter(ylaVar, "this$0");
        ylaVar.b.removeObserver(ylaVar.getObserver());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpRunnable$lambda$1(yla ylaVar) {
        t08.checkNotNullParameter(ylaVar, "this$0");
        try {
            jd7 jd7Var = ylaVar.g;
            if (jd7Var != null) {
                ylaVar.e = jd7Var.registerCallback(ylaVar.h, ylaVar.a);
                ylaVar.b.addObserver(ylaVar.getObserver());
            }
        } catch (RemoteException e) {
            Log.w(ksd.b, "Cannot register multi-instance invalidation callback", e);
        }
    }

    @dza
    public final id7 getCallback() {
        return this.h;
    }

    public final int getClientId() {
        return this.e;
    }

    @dza
    public final Executor getExecutor() {
        return this.c;
    }

    @dza
    public final s18 getInvalidationTracker() {
        return this.b;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    @dza
    public final s18.c getObserver() {
        s18.c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        t08.throwUninitializedPropertyAccessException("observer");
        return null;
    }

    @dza
    public final Runnable getRemoveObserverRunnable() {
        return this.l;
    }

    @k1b
    public final jd7 getService() {
        return this.g;
    }

    @dza
    public final ServiceConnection getServiceConnection() {
        return this.j;
    }

    @dza
    public final Runnable getSetUpRunnable() {
        return this.k;
    }

    @dza
    public final AtomicBoolean getStopped() {
        return this.i;
    }

    public final void setClientId(int i) {
        this.e = i;
    }

    public final void setObserver(@dza s18.c cVar) {
        t08.checkNotNullParameter(cVar, "<set-?>");
        this.f = cVar;
    }

    public final void setService(@k1b jd7 jd7Var) {
        this.g = jd7Var;
    }

    public final void stop() {
        if (this.i.compareAndSet(false, true)) {
            this.b.removeObserver(getObserver());
            try {
                jd7 jd7Var = this.g;
                if (jd7Var != null) {
                    jd7Var.unregisterCallback(this.h, this.e);
                }
            } catch (RemoteException e) {
                Log.w(ksd.b, "Cannot unregister multi-instance invalidation callback", e);
            }
            this.d.unbindService(this.j);
        }
    }
}
