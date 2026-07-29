package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import defpackage.be9;
import defpackage.cxh;
import defpackage.d05;
import defpackage.fpd;
import defpackage.ioh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.ovc;
import defpackage.pyf;
import defpackage.she;
import defpackage.u59;
import defpackage.xxh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class d implements d05 {
    public static final String L = u59.tagWithPrefix("SystemAlarmDispatcher");
    public static final String M = "ProcessCommand";
    public static final String N = "KEY_START_ID";
    public static final int Q = 0;
    public final List<Intent> C;
    public Intent F;

    @l1b
    public c H;
    public final Context a;
    public final pyf b;
    public final xxh c;
    public final ovc d;
    public final cxh e;
    public final androidx.work.impl.background.systemalarm.a f;
    public final Handler m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            RunnableC0189d runnableC0189d;
            synchronized (d.this.C) {
                d dVar2 = d.this;
                dVar2.F = dVar2.C.get(0);
            }
            Intent intent = d.this.F;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.F.getIntExtra(d.N, 0);
                u59 u59Var = u59.get();
                String str = d.L;
                u59Var.debug(str, String.format("Processing command %s, %s", d.this.F, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockNewWakeLock = ioh.newWakeLock(d.this.a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    u59.get().debug(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                    wakeLockNewWakeLock.acquire();
                    d dVar3 = d.this;
                    dVar3.f.h(dVar3.F, intExtra, dVar3);
                    u59.get().debug(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                    wakeLockNewWakeLock.release();
                    dVar = d.this;
                    runnableC0189d = new RunnableC0189d(dVar);
                } catch (Throwable th) {
                    try {
                        u59 u59Var2 = u59.get();
                        String str2 = d.L;
                        u59Var2.error(str2, "Unexpected error in onHandleIntent", th);
                        u59.get().debug(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                        wakeLockNewWakeLock.release();
                        dVar = d.this;
                        runnableC0189d = new RunnableC0189d(dVar);
                    } catch (Throwable th2) {
                        u59.get().debug(d.L, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                        wakeLockNewWakeLock.release();
                        d dVar4 = d.this;
                        dVar4.g(new RunnableC0189d(dVar4));
                        throw th2;
                    }
                }
                dVar.g(runnableC0189d);
            }
        }
    }

    public static class b implements Runnable {
        public final d a;
        public final Intent b;
        public final int c;

        public b(@kya d dispatcher, @kya Intent intent, int startId) {
            this.a = dispatcher;
            this.b = intent;
            this.c = startId;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.add(this.b, this.c);
        }
    }

    public interface c {
        void onAllCommandsCompleted();
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$d, reason: collision with other inner class name */
    public static class RunnableC0189d implements Runnable {
        public final d a;

        public RunnableC0189d(@kya d dispatcher) {
            this.a = dispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    public d(@kya Context context) {
        this(context, null, null);
    }

    private void assertMainThread() {
        if (this.m.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @be9
    private boolean hasIntentWithAction(@kya String action) {
        assertMainThread();
        synchronized (this.C) {
            try {
                Iterator<Intent> it = this.C.iterator();
                while (it.hasNext()) {
                    if (action.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @be9
    private void processCommand() {
        assertMainThread();
        PowerManager.WakeLock wakeLockNewWakeLock = ioh.newWakeLock(this.a, M);
        try {
            wakeLockNewWakeLock.acquire();
            this.e.getWorkTaskExecutor().executeOnBackgroundThread(new a());
        } finally {
            wakeLockNewWakeLock.release();
        }
    }

    @be9
    public void a() {
        u59 u59Var = u59.get();
        String str = L;
        u59Var.debug(str, "Checking if commands are complete.", new Throwable[0]);
        assertMainThread();
        synchronized (this.C) {
            try {
                if (this.F != null) {
                    u59.get().debug(str, String.format("Removing command %s", this.F), new Throwable[0]);
                    if (!this.C.remove(0).equals(this.F)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.F = null;
                }
                she backgroundExecutor = this.b.getBackgroundExecutor();
                if (!this.f.g() && this.C.isEmpty() && !backgroundExecutor.hasPendingTasks()) {
                    u59.get().debug(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.H;
                    if (cVar != null) {
                        cVar.onAllCommandsCompleted();
                    }
                } else if (!this.C.isEmpty()) {
                    processCommand();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @be9
    public boolean add(@kya final Intent intent, final int startId) {
        u59 u59Var = u59.get();
        String str = L;
        u59Var.debug(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(startId)), new Throwable[0]);
        assertMainThread();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            u59.get().warning(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if (androidx.work.impl.background.systemalarm.a.C.equals(action) && hasIntentWithAction(androidx.work.impl.background.systemalarm.a.C)) {
            return false;
        }
        intent.putExtra(N, startId);
        synchronized (this.C) {
            try {
                boolean zIsEmpty = this.C.isEmpty();
                this.C.add(intent);
                if (zIsEmpty) {
                    processCommand();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public ovc b() {
        return this.d;
    }

    public pyf c() {
        return this.b;
    }

    public cxh d() {
        return this.e;
    }

    public xxh e() {
        return this.c;
    }

    public void f() {
        u59.get().debug(L, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.d.removeExecutionListener(this);
        this.c.onDestroy();
        this.H = null;
    }

    public void g(@kya Runnable runnable) {
        this.m.post(runnable);
    }

    public void h(@kya c listener) {
        if (this.H != null) {
            u59.get().error(L, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.H = listener;
        }
    }

    @Override // defpackage.d05
    public void onExecuted(@kya String workSpecId, boolean needsReschedule) {
        g(new b(this, androidx.work.impl.background.systemalarm.a.c(this.a, workSpecId, needsReschedule), 0));
    }

    @mkh
    public d(@kya Context context, @l1b ovc processor, @l1b cxh workManager) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = new androidx.work.impl.background.systemalarm.a(applicationContext);
        this.c = new xxh();
        workManager = workManager == null ? cxh.getInstance(context) : workManager;
        this.e = workManager;
        processor = processor == null ? workManager.getProcessor() : processor;
        this.d = processor;
        this.b = workManager.getWorkTaskExecutor();
        processor.addExecutionListener(this);
        this.C = new ArrayList();
        this.F = null;
        this.m = new Handler(Looper.getMainLooper());
    }
}
