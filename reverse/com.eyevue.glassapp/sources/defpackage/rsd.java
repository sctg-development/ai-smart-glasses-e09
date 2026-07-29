package defpackage;

import androidx.lifecycle.q;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"RestrictedApi"})
public final class rsd<T> extends q<T> {

    @dza
    public final lsd m;

    @dza
    public final p18 n;
    public final boolean o;

    @dza
    public final Callable<T> p;

    @dza
    public final s18.c q;

    @dza
    public final AtomicBoolean r;

    @dza
    public final AtomicBoolean s;

    @dza
    public final AtomicBoolean t;

    @dza
    public final Runnable u;

    @dza
    public final Runnable v;

    public static final class a extends s18.c {
        public final /* synthetic */ rsd<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, rsd<T> rsdVar) {
            super(strArr);
            this.b = rsdVar;
        }

        @Override // s18.c
        public void onInvalidated(@dza Set<String> set) {
            t08.checkNotNullParameter(set, "tables");
            w40.getInstance().executeOnMainThread(this.b.getInvalidationRunnable());
        }
    }

    public rsd(@dza lsd lsdVar, @dza p18 p18Var, boolean z, @dza Callable<T> callable, @dza String[] strArr) {
        t08.checkNotNullParameter(lsdVar, "database");
        t08.checkNotNullParameter(p18Var, itg.X);
        t08.checkNotNullParameter(callable, "computeFunction");
        t08.checkNotNullParameter(strArr, "tableNames");
        this.m = lsdVar;
        this.n = p18Var;
        this.o = z;
        this.p = callable;
        this.q = new a(strArr, this);
        this.r = new AtomicBoolean(true);
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.u = new Runnable() { // from class: psd
            @Override // java.lang.Runnable
            public final void run() {
                rsd.refreshRunnable$lambda$0(this.a);
            }
        };
        this.v = new Runnable() { // from class: qsd
            @Override // java.lang.Runnable
            public final void run() {
                rsd.invalidationRunnable$lambda$1(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidationRunnable$lambda$1(rsd rsdVar) {
        t08.checkNotNullParameter(rsdVar, "this$0");
        boolean zHasActiveObservers = rsdVar.hasActiveObservers();
        if (rsdVar.r.compareAndSet(false, true) && zHasActiveObservers) {
            rsdVar.getQueryExecutor().execute(rsdVar.u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0034 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void refreshRunnable$lambda$0(defpackage.rsd r5) {
        /*
            java.lang.String r0 = "this$0"
            defpackage.t08.checkNotNullParameter(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.t
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L1a
            lsd r0 = r5.m
            s18 r0 = r0.getInvalidationTracker()
            s18$c r3 = r5.q
            r0.addWeakObserver(r3)
        L1a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.s
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L50
            r0 = 0
            r3 = r1
        L24:
            java.util.concurrent.atomic.AtomicBoolean r4 = r5.r     // Catch: java.lang.Throwable -> L34
            boolean r4 = r4.compareAndSet(r2, r1)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L3f
            java.util.concurrent.Callable<T> r0 = r5.p     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.Object r0 = r0.call()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            r3 = r2
            goto L24
        L34:
            r0 = move-exception
            goto L4a
        L36:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = "Exception while computing database live data."
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L34
            throw r2     // Catch: java.lang.Throwable -> L34
        L3f:
            if (r3 == 0) goto L44
            r5.postValue(r0)     // Catch: java.lang.Throwable -> L34
        L44:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.s
            r0.set(r1)
            goto L51
        L4a:
            java.util.concurrent.atomic.AtomicBoolean r5 = r5.s
            r5.set(r1)
            throw r0
        L50:
            r3 = r1
        L51:
            if (r3 == 0) goto L5b
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.r
            boolean r0 = r0.get()
            if (r0 != 0) goto L1a
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsd.refreshRunnable$lambda$0(rsd):void");
    }

    @Override // androidx.lifecycle.q
    public void d() {
        super.d();
        p18 p18Var = this.n;
        t08.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        p18Var.onActive(this);
        getQueryExecutor().execute(this.u);
    }

    @Override // androidx.lifecycle.q
    public void e() {
        super.e();
        p18 p18Var = this.n;
        t08.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        p18Var.onInactive(this);
    }

    @dza
    public final Callable<T> getComputeFunction() {
        return this.p;
    }

    @dza
    public final AtomicBoolean getComputing() {
        return this.s;
    }

    @dza
    public final lsd getDatabase() {
        return this.m;
    }

    public final boolean getInTransaction() {
        return this.o;
    }

    @dza
    public final AtomicBoolean getInvalid() {
        return this.r;
    }

    @dza
    public final Runnable getInvalidationRunnable() {
        return this.v;
    }

    @dza
    public final s18.c getObserver() {
        return this.q;
    }

    @dza
    public final Executor getQueryExecutor() {
        return this.o ? this.m.getTransactionExecutor() : this.m.getQueryExecutor();
    }

    @dza
    public final Runnable getRefreshRunnable() {
        return this.u;
    }

    @dza
    public final AtomicBoolean getRegisteredObserver() {
        return this.t;
    }
}
