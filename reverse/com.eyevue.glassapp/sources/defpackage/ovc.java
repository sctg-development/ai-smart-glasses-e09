package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ovc implements d05, le6 {
    public static final String M = u59.tagWithPrefix("Processor");
    public static final String N = "ProcessorForegroundLck";
    public List<a6e> C;
    public Context b;
    public androidx.work.a c;
    public pyf d;
    public WorkDatabase e;
    public Map<String, byh> m = new HashMap();
    public Map<String, byh> f = new HashMap();
    public Set<String> F = new HashSet();
    public final List<d05> H = new ArrayList();

    @l1b
    public PowerManager.WakeLock a = null;
    public final Object L = new Object();

    public static class a implements Runnable {

        @kya
        public d05 a;

        @kya
        public String b;

        @kya
        public lx8<Boolean> c;

        public a(@kya d05 executionListener, @kya String workSpecId, @kya lx8<Boolean> future) {
            this.a = executionListener;
            this.b = workSpecId;
            this.c = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.a.onExecuted(this.b, zBooleanValue);
        }
    }

    public ovc(@kya Context appContext, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, @kya WorkDatabase workDatabase, @kya List<a6e> schedulers) {
        this.b = appContext;
        this.c = configuration;
        this.d = workTaskExecutor;
        this.e = workDatabase;
        this.C = schedulers;
    }

    private static boolean interrupt(@kya String id, @l1b byh wrapper) {
        if (wrapper == null) {
            u59.get().debug(M, String.format("WorkerWrapper could not be found for %s", id), new Throwable[0]);
            return false;
        }
        wrapper.interrupt();
        u59.get().debug(M, String.format("WorkerWrapper interrupted for %s", id), new Throwable[0]);
        return true;
    }

    private void stopForegroundService() {
        synchronized (this.L) {
            try {
                if (this.f.isEmpty()) {
                    try {
                        this.b.startService(androidx.work.impl.foreground.a.createStopForegroundIntent(this.b));
                    } catch (Throwable th) {
                        u59.get().error(M, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addExecutionListener(@kya d05 executionListener) {
        synchronized (this.L) {
            this.H.add(executionListener);
        }
    }

    public boolean hasWork() {
        boolean z;
        synchronized (this.L) {
            try {
                z = (this.m.isEmpty() && this.f.isEmpty()) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean isCancelled(@kya String id) {
        boolean zContains;
        synchronized (this.L) {
            zContains = this.F.contains(id);
        }
        return zContains;
    }

    public boolean isEnqueued(@kya String workSpecId) {
        boolean z;
        synchronized (this.L) {
            try {
                z = this.m.containsKey(workSpecId) || this.f.containsKey(workSpecId);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean isEnqueuedInForeground(@kya String workSpecId) {
        boolean zContainsKey;
        synchronized (this.L) {
            zContainsKey = this.f.containsKey(workSpecId);
        }
        return zContainsKey;
    }

    @Override // defpackage.d05
    public void onExecuted(@kya final String workSpecId, boolean needsReschedule) {
        synchronized (this.L) {
            try {
                this.m.remove(workSpecId);
                u59.get().debug(M, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), workSpecId, Boolean.valueOf(needsReschedule)), new Throwable[0]);
                Iterator<d05> it = this.H.iterator();
                while (it.hasNext()) {
                    it.next().onExecuted(workSpecId, needsReschedule);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeExecutionListener(@kya d05 executionListener) {
        synchronized (this.L) {
            this.H.remove(executionListener);
        }
    }

    @Override // defpackage.le6
    public void startForeground(@kya String workSpecId, @kya ke6 foregroundInfo) {
        synchronized (this.L) {
            try {
                u59.get().info(M, String.format("Moving WorkSpec (%s) to the foreground", workSpecId), new Throwable[0]);
                byh byhVarRemove = this.m.remove(workSpecId);
                if (byhVarRemove != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockNewWakeLock = ioh.newWakeLock(this.b, N);
                        this.a = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.acquire();
                    }
                    this.f.put(workSpecId, byhVarRemove);
                    gx2.startForegroundService(this.b, androidx.work.impl.foreground.a.createStartForegroundIntent(this.b, workSpecId, foregroundInfo));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean startWork(@kya String id) {
        return startWork(id, null);
    }

    public boolean stopAndCancelWork(@kya String id) {
        boolean zInterrupt;
        synchronized (this.L) {
            try {
                u59.get().debug(M, String.format("Processor cancelling %s", id), new Throwable[0]);
                this.F.add(id);
                byh byhVarRemove = this.f.remove(id);
                boolean z = byhVarRemove != null;
                if (byhVarRemove == null) {
                    byhVarRemove = this.m.remove(id);
                }
                zInterrupt = interrupt(id, byhVarRemove);
                if (z) {
                    stopForegroundService();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zInterrupt;
    }

    @Override // defpackage.le6
    public void stopForeground(@kya String workSpecId) {
        synchronized (this.L) {
            this.f.remove(workSpecId);
            stopForegroundService();
        }
    }

    public boolean stopForegroundWork(@kya String id) {
        boolean zInterrupt;
        synchronized (this.L) {
            u59.get().debug(M, String.format("Processor stopping foreground work %s", id), new Throwable[0]);
            zInterrupt = interrupt(id, this.f.remove(id));
        }
        return zInterrupt;
    }

    public boolean stopWork(@kya String id) {
        boolean zInterrupt;
        synchronized (this.L) {
            u59.get().debug(M, String.format("Processor stopping background work %s", id), new Throwable[0]);
            zInterrupt = interrupt(id, this.m.remove(id));
        }
        return zInterrupt;
    }

    public boolean startWork(@kya String id, @l1b WorkerParameters.a runtimeExtras) {
        synchronized (this.L) {
            try {
                if (isEnqueued(id)) {
                    u59.get().debug(M, String.format("Work %s is already enqueued for processing", id), new Throwable[0]);
                    return false;
                }
                byh byhVarBuild = new byh.c(this.b, this.c, this.d, this, this.e, id).withSchedulers(this.C).withRuntimeExtras(runtimeExtras).build();
                lx8<Boolean> future = byhVarBuild.getFuture();
                future.addListener(new a(this, id, future), this.d.getMainThreadExecutor());
                this.m.put(id, byhVarBuild);
                this.d.getBackgroundExecutor().execute(byhVarBuild);
                u59.get().debug(M, String.format("%s: processing %s", getClass().getSimpleName(), id), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
