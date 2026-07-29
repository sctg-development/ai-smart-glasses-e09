package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,135:1\n62#1,8:136\n62#1,8:144\n27#2:152\n27#2:154\n16#3:153\n16#3:155\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n*L\n44#1:136,8\n51#1:144,8\n75#1:152\n88#1:154\n75#1:153\n88#1:155\n*E\n"})
public final class et8 extends g13 implements pw3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater F = AtomicIntegerFieldUpdater.newUpdater(et8.class, "runningWorkers$volatile");

    @dza
    public final Object C;
    public final /* synthetic */ pw3 c;

    @dza
    public final g13 d;
    public final int e;

    @k1b
    public final String f;

    @dza
    public final f49<Runnable> m;
    private volatile /* synthetic */ int runningWorkers$volatile;

    public final class a implements Runnable {

        @dza
        public Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                try {
                    this.a.run();
                } catch (Throwable th) {
                    k13.handleCoroutineException(tr4.a, th);
                }
                Runnable runnableObtainTaskOrDeallocateWorker = et8.this.obtainTaskOrDeallocateWorker();
                if (runnableObtainTaskOrDeallocateWorker == null) {
                    return;
                }
                this.a = runnableObtainTaskOrDeallocateWorker;
                i++;
                if (i >= 16 && et8.this.d.isDispatchNeeded(et8.this)) {
                    et8.this.d.mo4859dispatch(et8.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public et8(@dza g13 g13Var, int i, @k1b String str) {
        pw3 pw3Var = g13Var instanceof pw3 ? (pw3) g13Var : null;
        this.c = pw3Var == null ? lp3.getDefaultDelay() : pw3Var;
        this.d = g13Var;
        this.e = i;
        this.f = str;
        this.m = new f49<>(false);
        this.C = new Object();
    }

    private final void dispatchInternal(Runnable runnable, gm6<? super a, u1h> gm6Var) {
        Runnable runnableObtainTaskOrDeallocateWorker;
        this.m.addLast(runnable);
        if (F.get(this) < this.e && tryAllocateWorker() && (runnableObtainTaskOrDeallocateWorker = obtainTaskOrDeallocateWorker()) != null) {
            gm6Var.invoke(new a(runnableObtainTaskOrDeallocateWorker));
        }
    }

    private final /* synthetic */ int getRunningWorkers$volatile() {
        return this.runningWorkers$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable obtainTaskOrDeallocateWorker() {
        while (true) {
            Runnable runnableRemoveFirstOrNull = this.m.removeFirstOrNull();
            if (runnableRemoveFirstOrNull != null) {
                return runnableRemoveFirstOrNull;
            }
            synchronized (this.C) {
                F.decrementAndGet(this);
                if (this.m.getSize() == 0) {
                    return null;
                }
                F.incrementAndGet(this);
            }
        }
    }

    private final /* synthetic */ void setRunningWorkers$volatile(int i) {
        this.runningWorkers$volatile = i;
    }

    private final boolean tryAllocateWorker() {
        synchronized (this.C) {
            if (F.get(this) >= this.e) {
                return false;
            }
            F.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return this.c.delay(j, uy2Var);
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        Runnable runnableObtainTaskOrDeallocateWorker;
        this.m.addLast(runnable);
        if (F.get(this) >= this.e || !tryAllocateWorker() || (runnableObtainTaskOrDeallocateWorker = obtainTaskOrDeallocateWorker()) == null) {
            return;
        }
        this.d.mo4859dispatch(this, new a(runnableObtainTaskOrDeallocateWorker));
    }

    @Override // defpackage.g13
    @sx7
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        Runnable runnableObtainTaskOrDeallocateWorker;
        this.m.addLast(runnable);
        if (F.get(this) >= this.e || !tryAllocateWorker() || (runnableObtainTaskOrDeallocateWorker = obtainTaskOrDeallocateWorker()) == null) {
            return;
        }
        this.d.dispatchYield(this, new a(runnableObtainTaskOrDeallocateWorker));
    }

    @Override // defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        return this.c.invokeOnTimeout(j, runnable, y03Var);
    }

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return i >= this.e ? ft8.namedOrThis(this, str) : super.limitedParallelism(i, str);
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        this.c.mo4860scheduleResumeAfterDelay(j, ko1Var);
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
