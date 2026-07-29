package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class byh implements Runnable {
    public static final String i1 = u59.tagWithPrefix("WorkerWrapper");
    public androidx.work.a F;
    public le6 H;
    public WorkDatabase L;
    public sxh M;
    public lz3 N;
    public vxh Q;
    public List<String> X;
    public String Y;
    public Context a;
    public String b;
    public List<a6e> c;
    public WorkerParameters.a d;
    public rxh e;
    public ListenableWorker f;
    public volatile boolean h1;
    public pyf m;

    @kya
    public ListenableWorker.a C = ListenableWorker.a.failure();

    @kya
    public yne<Boolean> Z = yne.create();

    @l1b
    public lx8<ListenableWorker.a> g1 = null;

    public class a implements Runnable {
        public final /* synthetic */ lx8 a;
        public final /* synthetic */ yne b;

        public a(final lx8 val$runExpedited, final yne val$future) {
            this.a = val$runExpedited;
            this.b = val$future;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.get();
                u59.get().debug(byh.i1, String.format("Starting work for %s", byh.this.e.c), new Throwable[0]);
                byh byhVar = byh.this;
                byhVar.g1 = byhVar.f.startWork();
                this.b.setFuture(byh.this.g1);
            } catch (Throwable th) {
                this.b.setException(th);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ yne a;
        public final /* synthetic */ String b;

        public b(final yne val$future, final String val$workDescription) {
            this.a = val$future;
            this.b = val$workDescription;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @nrf({"SyntheticAccessor"})
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.a.get();
                    if (aVar == null) {
                        u59.get().error(byh.i1, String.format("%s returned a null result. Treating it as a failure.", byh.this.e.c), new Throwable[0]);
                    } else {
                        u59.get().debug(byh.i1, String.format("%s returned a %s result.", byh.this.e.c, aVar), new Throwable[0]);
                        byh.this.C = aVar;
                    }
                } catch (InterruptedException e) {
                    e = e;
                    u59.get().error(byh.i1, String.format("%s failed because it threw an exception/error", this.b), e);
                } catch (CancellationException e2) {
                    u59.get().info(byh.i1, String.format("%s was cancelled", this.b), e2);
                } catch (ExecutionException e3) {
                    e = e3;
                    u59.get().error(byh.i1, String.format("%s failed because it threw an exception/error", this.b), e);
                }
                byh.this.a();
            } catch (Throwable th) {
                byh.this.a();
                throw th;
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class c {

        @kya
        public Context a;

        @l1b
        public ListenableWorker b;

        @kya
        public le6 c;

        @kya
        public pyf d;

        @kya
        public androidx.work.a e;

        @kya
        public WorkDatabase f;

        @kya
        public String g;
        public List<a6e> h;

        @kya
        public WorkerParameters.a i = new WorkerParameters.a();

        public c(@kya Context context, @kya androidx.work.a configuration, @kya pyf workTaskExecutor, @kya le6 foregroundProcessor, @kya WorkDatabase database, @kya String workSpecId) {
            this.a = context.getApplicationContext();
            this.d = workTaskExecutor;
            this.c = foregroundProcessor;
            this.e = configuration;
            this.f = database;
            this.g = workSpecId;
        }

        @kya
        public byh build() {
            return new byh(this);
        }

        @kya
        public c withRuntimeExtras(@l1b WorkerParameters.a runtimeExtras) {
            if (runtimeExtras != null) {
                this.i = runtimeExtras;
            }
            return this;
        }

        @kya
        public c withSchedulers(@kya List<a6e> schedulers) {
            this.h = schedulers;
            return this;
        }

        @kya
        @mkh
        public c withWorker(@kya ListenableWorker worker) {
            this.b = worker;
            return this;
        }
    }

    public byh(@kya c builder) {
        this.a = builder.a;
        this.m = builder.d;
        this.H = builder.c;
        this.b = builder.g;
        this.c = builder.h;
        this.d = builder.i;
        this.f = builder.b;
        this.F = builder.e;
        WorkDatabase workDatabase = builder.f;
        this.L = workDatabase;
        this.M = workDatabase.workSpecDao();
        this.N = this.L.dependencyDao();
        this.Q = this.L.workTagDao();
    }

    private String createWorkDescription(List<String> tags) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.b);
        sb.append(", tags={ ");
        boolean z = true;
        for (String str : tags) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    private void handleResult(ListenableWorker.a result) {
        if (result instanceof ListenableWorker.a.c) {
            u59.get().info(i1, String.format("Worker result SUCCESS for %s", this.Y), new Throwable[0]);
            if (this.e.isPeriodic()) {
                resetPeriodicAndResolve();
                return;
            } else {
                setSucceededAndResolve();
                return;
            }
        }
        if (result instanceof ListenableWorker.a.b) {
            u59.get().info(i1, String.format("Worker result RETRY for %s", this.Y), new Throwable[0]);
            rescheduleAndResolve();
            return;
        }
        u59.get().info(i1, String.format("Worker result FAILURE for %s", this.Y), new Throwable[0]);
        if (this.e.isPeriodic()) {
            resetPeriodicAndResolve();
        } else {
            b();
        }
    }

    private void iterativelyFailWorkAndDependents(String workSpecId) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(workSpecId);
        while (!linkedList.isEmpty()) {
            String str = (String) linkedList.remove();
            if (this.M.getState(str) != wwh.a.CANCELLED) {
                this.M.setState(wwh.a.FAILED, str);
            }
            linkedList.addAll(this.N.getDependentWorkIds(str));
        }
    }

    private void rescheduleAndResolve() {
        this.L.beginTransaction();
        try {
            this.M.setState(wwh.a.ENQUEUED, this.b);
            this.M.setPeriodStartTime(this.b, System.currentTimeMillis());
            this.M.markWorkSpecScheduled(this.b, -1L);
            this.L.setTransactionSuccessful();
        } finally {
            this.L.endTransaction();
            resolve(true);
        }
    }

    private void resetPeriodicAndResolve() {
        this.L.beginTransaction();
        try {
            this.M.setPeriodStartTime(this.b, System.currentTimeMillis());
            this.M.setState(wwh.a.ENQUEUED, this.b);
            this.M.resetWorkSpecRunAttemptCount(this.b);
            this.M.markWorkSpecScheduled(this.b, -1L);
            this.L.setTransactionSuccessful();
        } finally {
            this.L.endTransaction();
            resolve(false);
        }
    }

    private void resolve(final boolean needsReschedule) {
        ListenableWorker listenableWorker;
        this.L.beginTransaction();
        try {
            if (!this.L.workSpecDao().hasUnfinishedWork()) {
                wtb.setComponentEnabled(this.a, RescheduleReceiver.class, false);
            }
            if (needsReschedule) {
                this.M.setState(wwh.a.ENQUEUED, this.b);
                this.M.markWorkSpecScheduled(this.b, -1L);
            }
            if (this.e != null && (listenableWorker = this.f) != null && listenableWorker.isRunInForeground()) {
                this.H.stopForeground(this.b);
            }
            this.L.setTransactionSuccessful();
            this.L.endTransaction();
            this.Z.set(Boolean.valueOf(needsReschedule));
        } catch (Throwable th) {
            this.L.endTransaction();
            throw th;
        }
    }

    private void resolveIncorrectStatus() {
        wwh.a state = this.M.getState(this.b);
        if (state == wwh.a.RUNNING) {
            u59.get().debug(i1, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.b), new Throwable[0]);
            resolve(true);
        } else {
            u59.get().debug(i1, String.format("Status for %s is %s; not doing any work", this.b, state), new Throwable[0]);
            resolve(false);
        }
    }

    private void runWorker() {
        androidx.work.b bVarMerge;
        if (tryCheckForInterruptionAndResolve()) {
            return;
        }
        this.L.beginTransaction();
        try {
            rxh workSpec = this.M.getWorkSpec(this.b);
            this.e = workSpec;
            if (workSpec == null) {
                u59.get().error(i1, String.format("Didn't find WorkSpec for id %s", this.b), new Throwable[0]);
                resolve(false);
                this.L.setTransactionSuccessful();
                this.L.endTransaction();
                return;
            }
            if (workSpec.b != wwh.a.ENQUEUED) {
                resolveIncorrectStatus();
                this.L.setTransactionSuccessful();
                u59.get().debug(i1, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.e.c), new Throwable[0]);
                this.L.endTransaction();
                return;
            }
            if (workSpec.isPeriodic() || this.e.isBackedOff()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                rxh rxhVar = this.e;
                if (rxhVar.n != 0 && jCurrentTimeMillis < rxhVar.calculateNextRunTime()) {
                    u59.get().debug(i1, String.format("Delaying execution for %s because it is being executed before schedule.", this.e.c), new Throwable[0]);
                    resolve(true);
                    this.L.setTransactionSuccessful();
                    this.L.endTransaction();
                    return;
                }
            }
            this.L.setTransactionSuccessful();
            this.L.endTransaction();
            if (this.e.isPeriodic()) {
                bVarMerge = this.e.e;
            } else {
                ar7 ar7VarCreateInputMergerWithDefaultFallback = this.F.getInputMergerFactory().createInputMergerWithDefaultFallback(this.e.d);
                if (ar7VarCreateInputMergerWithDefaultFallback == null) {
                    u59.get().error(i1, String.format("Could not create Input Merger %s", this.e.d), new Throwable[0]);
                    b();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.e.e);
                    arrayList.addAll(this.M.getInputsFromPrerequisites(this.b));
                    bVarMerge = ar7VarCreateInputMergerWithDefaultFallback.merge(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.b), bVarMerge, this.X, this.d, this.e.k, this.F.getExecutor(), this.m, this.F.getWorkerFactory(), new kxh(this.L, this.m), new vwh(this.L, this.H, this.m));
            if (this.f == null) {
                this.f = this.F.getWorkerFactory().createWorkerWithDefaultFallback(this.a, this.e.c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f;
            if (listenableWorker == null) {
                u59.get().error(i1, String.format("Could not create Worker %s", this.e.c), new Throwable[0]);
                b();
                return;
            }
            if (listenableWorker.isUsed()) {
                u59.get().error(i1, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.e.c), new Throwable[0]);
                b();
                return;
            }
            this.f.setUsed();
            if (!trySetRunning()) {
                resolveIncorrectStatus();
                return;
            }
            if (tryCheckForInterruptionAndResolve()) {
                return;
            }
            yne yneVarCreate = yne.create();
            uwh uwhVar = new uwh(this.a, this.e, this.f, workerParameters.getForegroundUpdater(), this.m);
            this.m.getMainThreadExecutor().execute(uwhVar);
            lx8<Void> future = uwhVar.getFuture();
            future.addListener(new a(future, yneVarCreate), this.m.getMainThreadExecutor());
            yneVarCreate.addListener(new b(yneVarCreate, this.Y), this.m.getBackgroundExecutor());
        } catch (Throwable th) {
            this.L.endTransaction();
            throw th;
        }
    }

    private void setSucceededAndResolve() {
        this.L.beginTransaction();
        try {
            this.M.setState(wwh.a.SUCCEEDED, this.b);
            this.M.setOutput(this.b, ((ListenableWorker.a.c) this.C).getOutputData());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.N.getDependentWorkIds(this.b)) {
                if (this.M.getState(str) == wwh.a.BLOCKED && this.N.hasCompletedAllPrerequisites(str)) {
                    u59.get().info(i1, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.M.setState(wwh.a.ENQUEUED, str);
                    this.M.setPeriodStartTime(str, jCurrentTimeMillis);
                }
            }
            this.L.setTransactionSuccessful();
        } finally {
            this.L.endTransaction();
            resolve(false);
        }
    }

    private boolean tryCheckForInterruptionAndResolve() {
        if (!this.h1) {
            return false;
        }
        u59.get().debug(i1, String.format("Work interrupted for %s", this.Y), new Throwable[0]);
        wwh.a state = this.M.getState(this.b);
        if (state == null) {
            resolve(false);
        } else {
            resolve(!state.isFinished());
        }
        return true;
    }

    private boolean trySetRunning() {
        boolean z;
        this.L.beginTransaction();
        try {
            if (this.M.getState(this.b) == wwh.a.ENQUEUED) {
                this.M.setState(wwh.a.RUNNING, this.b);
                this.M.incrementWorkSpecRunAttemptCount(this.b);
                z = true;
            } else {
                z = false;
            }
            this.L.setTransactionSuccessful();
            return z;
        } finally {
            this.L.endTransaction();
        }
    }

    public void a() {
        if (!tryCheckForInterruptionAndResolve()) {
            this.L.beginTransaction();
            try {
                wwh.a state = this.M.getState(this.b);
                this.L.workProgressDao().delete(this.b);
                if (state == null) {
                    resolve(false);
                } else if (state == wwh.a.RUNNING) {
                    handleResult(this.C);
                } else if (!state.isFinished()) {
                    rescheduleAndResolve();
                }
                this.L.setTransactionSuccessful();
                this.L.endTransaction();
            } catch (Throwable th) {
                this.L.endTransaction();
                throw th;
            }
        }
        List<a6e> list = this.c;
        if (list != null) {
            Iterator<a6e> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(this.b);
            }
            w6e.schedule(this.F, this.L, this.c);
        }
    }

    @mkh
    public void b() {
        this.L.beginTransaction();
        try {
            iterativelyFailWorkAndDependents(this.b);
            this.M.setOutput(this.b, ((ListenableWorker.a.C0186a) this.C).getOutputData());
            this.L.setTransactionSuccessful();
        } finally {
            this.L.endTransaction();
            resolve(false);
        }
    }

    @kya
    public lx8<Boolean> getFuture() {
        return this.Z;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void interrupt() {
        boolean zIsDone;
        this.h1 = true;
        tryCheckForInterruptionAndResolve();
        lx8<ListenableWorker.a> lx8Var = this.g1;
        if (lx8Var != null) {
            zIsDone = lx8Var.isDone();
            this.g1.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.stop();
        } else {
            u59.get().debug(i1, String.format("WorkSpec %s is already done. Not interrupting.", this.e), new Throwable[0]);
        }
    }

    @Override // java.lang.Runnable
    @ayh
    public void run() {
        List<String> tagsForWorkSpecId = this.Q.getTagsForWorkSpecId(this.b);
        this.X = tagsForWorkSpecId;
        this.Y = createWorkDescription(tagsForWorkSpecId);
        runWorker();
    }
}
