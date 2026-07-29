package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
public abstract class xx4 extends g13 {
    public long c;
    public boolean d;

    @k1b
    public a60<b84<?>> e;

    public static /* synthetic */ void decrementUseCount$default(xx4 xx4Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        xx4Var.decrementUseCount(z);
    }

    private final long delta(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public static /* synthetic */ void incrementUseCount$default(xx4 xx4Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        xx4Var.incrementUseCount(z);
    }

    public long a() {
        a60<b84<?>> a60Var = this.e;
        return (a60Var == null || a60Var.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public boolean b() {
        return isUnconfinedQueueEmpty();
    }

    public final void decrementUseCount(boolean z) {
        long jDelta = this.c - delta(z);
        this.c = jDelta;
        if (jDelta <= 0 && this.d) {
            shutdown();
        }
    }

    public final void dispatchUnconfined(@dza b84<?> b84Var) {
        a60<b84<?>> a60Var = this.e;
        if (a60Var == null) {
            a60Var = new a60<>();
            this.e = a60Var;
        }
        a60Var.addLast(b84Var);
    }

    public final void incrementUseCount(boolean z) {
        this.c += delta(z);
        if (z) {
            return;
        }
        this.d = true;
    }

    public final boolean isActive() {
        return this.c > 0;
    }

    public final boolean isUnconfinedLoopActive() {
        return this.c >= delta(true);
    }

    public final boolean isUnconfinedQueueEmpty() {
        a60<b84<?>> a60Var = this.e;
        if (a60Var != null) {
            return a60Var.isEmpty();
        }
        return true;
    }

    @Override // defpackage.g13
    @dza
    public final g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return ft8.namedOrThis(this, str);
    }

    public long processNextEvent() {
        return !processUnconfinedEvent() ? Long.MAX_VALUE : 0L;
    }

    public final boolean processUnconfinedEvent() {
        b84<?> b84VarRemoveFirstOrNull;
        a60<b84<?>> a60Var = this.e;
        if (a60Var == null || (b84VarRemoveFirstOrNull = a60Var.removeFirstOrNull()) == null) {
            return false;
        }
        b84VarRemoveFirstOrNull.run();
        return true;
    }

    public boolean shouldBeProcessedFromContext() {
        return false;
    }

    public void shutdown() {
    }
}
