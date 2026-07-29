package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class z1i {
    public static final Map o = new HashMap();
    public final Context a;
    public final z8i b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final h9i i;

    @l1b
    public ServiceConnection m;

    @l1b
    public IInterface n;
    public final List d = new ArrayList();

    @k07("attachedRemoteTasksLock")
    public final Set e = new HashSet();
    public final Object f = new Object();
    public final IBinder.DeathRecipient k = new IBinder.DeathRecipient() { // from class: c9i
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            z1i.k(this.a);
        }
    };

    @k07("attachedRemoteTasksLock")
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public z1i(Context context, z8i z8iVar, String str, Intent intent, h9i h9iVar, @l1b g9i g9iVar) {
        this.a = context;
        this.b = z8iVar;
        this.c = str;
        this.h = intent;
        this.i = h9iVar;
    }

    public static /* synthetic */ void k(z1i z1iVar) {
        z1iVar.b.d("reportBinderDeath", new Object[0]);
        g9i g9iVar = (g9i) z1iVar.j.get();
        if (g9iVar != null) {
            z1iVar.b.d("calling onBinderDied", new Object[0]);
            g9iVar.a();
        } else {
            z1iVar.b.d("%s : Binder has died.", z1iVar.c);
            Iterator it = z1iVar.d.iterator();
            while (it.hasNext()) {
                ((b9i) it.next()).a(z1iVar.w());
            }
            z1iVar.d.clear();
        }
        synchronized (z1iVar.f) {
            z1iVar.x();
        }
    }

    public static /* bridge */ /* synthetic */ void o(final z1i z1iVar, final TaskCompletionSource taskCompletionSource) {
        z1iVar.e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: d9i
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.u(taskCompletionSource, task);
            }
        });
    }

    public static /* bridge */ /* synthetic */ void q(z1i z1iVar, b9i b9iVar) {
        if (z1iVar.n != null || z1iVar.g) {
            if (!z1iVar.g) {
                b9iVar.run();
                return;
            } else {
                z1iVar.b.d("Waiting to bind to the service.", new Object[0]);
                z1iVar.d.add(b9iVar);
                return;
            }
        }
        z1iVar.b.d("Initiate binding to the service.", new Object[0]);
        z1iVar.d.add(b9iVar);
        y1i y1iVar = new y1i(z1iVar, null);
        z1iVar.m = y1iVar;
        z1iVar.g = true;
        if (z1iVar.a.bindService(z1iVar.h, y1iVar, 1)) {
            return;
        }
        z1iVar.b.d("Failed to bind to the service.", new Object[0]);
        z1iVar.g = false;
        Iterator it = z1iVar.d.iterator();
        while (it.hasNext()) {
            ((b9i) it.next()).a(new a2i());
        }
        z1iVar.d.clear();
    }

    public static /* bridge */ /* synthetic */ void r(z1i z1iVar) {
        z1iVar.b.d("linkToDeath", new Object[0]);
        try {
            z1iVar.n.asBinder().linkToDeath(z1iVar.k, 0);
        } catch (RemoteException e) {
            z1iVar.b.c(e, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void s(z1i z1iVar) {
        z1iVar.b.d("unlinkToDeath", new Object[0]);
        z1iVar.n.asBinder().unlinkToDeath(z1iVar.k, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k07("attachedRemoteTasksLock")
    public final void x() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(w());
        }
        this.e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    @l1b
    public final IInterface e() {
        return this.n;
    }

    public final void t(b9i b9iVar, @l1b TaskCompletionSource taskCompletionSource) {
        c().post(new e9i(this, b9iVar.c(), taskCompletionSource, b9iVar));
    }

    public final /* synthetic */ void u(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
    }

    public final void v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        c().post(new f9i(this));
    }
}
