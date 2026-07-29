package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.cxh;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lx8;
import defpackage.mkh;
import defpackage.pwh;
import defpackage.pyf;
import defpackage.qwh;
import defpackage.rxh;
import defpackage.u59;
import defpackage.yne;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ConstraintTrackingWorker extends ListenableWorker implements pwh {
    public static final String L = u59.tagWithPrefix("ConstraintTrkngWrkr");
    public static final String M = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
    public volatile boolean C;
    public yne<ListenableWorker.a> F;

    @l1b
    public ListenableWorker H;
    public WorkerParameters f;
    public final Object m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.c();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ lx8 a;

        public b(final lx8 val$innerFuture) {
            this.a = val$innerFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.m) {
                try {
                    if (ConstraintTrackingWorker.this.C) {
                        ConstraintTrackingWorker.this.b();
                    } else {
                        ConstraintTrackingWorker.this.F.setFuture(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(@kya Context appContext, @kya WorkerParameters workerParams) {
        super(appContext, workerParams);
        this.f = workerParams;
        this.m = new Object();
        this.C = false;
        this.F = yne.create();
    }

    public void a() {
        this.F.set(ListenableWorker.a.failure());
    }

    public void b() {
        this.F.set(ListenableWorker.a.retry());
    }

    public void c() {
        String string = getInputData().getString(M);
        if (TextUtils.isEmpty(string)) {
            u59.get().error(L, "No worker to delegate to.", new Throwable[0]);
            a();
            return;
        }
        ListenableWorker listenableWorkerCreateWorkerWithDefaultFallback = getWorkerFactory().createWorkerWithDefaultFallback(getApplicationContext(), string, this.f);
        this.H = listenableWorkerCreateWorkerWithDefaultFallback;
        if (listenableWorkerCreateWorkerWithDefaultFallback == null) {
            u59.get().debug(L, "No worker to delegate to.", new Throwable[0]);
            a();
            return;
        }
        rxh workSpec = getWorkDatabase().workSpecDao().getWorkSpec(getId().toString());
        if (workSpec == null) {
            a();
            return;
        }
        qwh qwhVar = new qwh(getApplicationContext(), getTaskExecutor(), this);
        qwhVar.replace(Collections.singletonList(workSpec));
        if (!qwhVar.areAllConstraintsMet(getId().toString())) {
            u59.get().debug(L, String.format("Constraints not met for delegate %s. Requesting retry.", string), new Throwable[0]);
            b();
            return;
        }
        u59.get().debug(L, String.format("Constraints met for delegate %s", string), new Throwable[0]);
        try {
            lx8<ListenableWorker.a> lx8VarStartWork = this.H.startWork();
            lx8VarStartWork.addListener(new b(lx8VarStartWork), getBackgroundExecutor());
        } catch (Throwable th) {
            u59 u59Var = u59.get();
            String str = L;
            u59Var.debug(str, String.format("Delegated worker %s threw exception in startWork.", string), th);
            synchronized (this.m) {
                try {
                    if (this.C) {
                        u59.get().debug(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        b();
                    } else {
                        a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    @mkh
    public ListenableWorker getDelegate() {
        return this.H;
    }

    @Override // androidx.work.ListenableWorker
    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public pyf getTaskExecutor() {
        return cxh.getInstance(getApplicationContext()).getWorkTaskExecutor();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public WorkDatabase getWorkDatabase() {
        return cxh.getInstance(getApplicationContext()).getWorkDatabase();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.H;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // defpackage.pwh
    public void onAllConstraintsMet(@kya List<String> workSpecIds) {
    }

    @Override // defpackage.pwh
    public void onAllConstraintsNotMet(@kya List<String> workSpecIds) {
        u59.get().debug(L, String.format("Constraints changed for %s", workSpecIds), new Throwable[0]);
        synchronized (this.m) {
            this.C = true;
        }
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.H;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.H.stop();
    }

    @Override // androidx.work.ListenableWorker
    @kya
    public lx8<ListenableWorker.a> startWork() {
        getBackgroundExecutor().execute(new a());
        return this.F;
    }
}
