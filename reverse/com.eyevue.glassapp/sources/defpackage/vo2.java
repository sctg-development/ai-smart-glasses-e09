package defpackage;

import androidx.lifecycle.q;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class vo2<T> {

    @dza
    public final Executor a;

    @dza
    public final q<T> b;

    @dza
    public final q<T> c;

    @dza
    public final AtomicBoolean d;

    @dza
    public final AtomicBoolean e;

    @dza
    @cb8
    public final Runnable f;

    @dza
    @cb8
    public final Runnable g;

    public static final class a extends q<T> {
        public final /* synthetic */ vo2<T> m;

        public a(vo2<T> vo2Var) {
            this.m = vo2Var;
        }

        @Override // androidx.lifecycle.q
        public void d() {
            this.m.getExecutor$lifecycle_livedata_release().execute(this.m.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public vo2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @mkh
    public static /* synthetic */ void getInvalidationRunnable$lifecycle_livedata_release$annotations() {
    }

    @mkh
    public static /* synthetic */ void getRefreshRunnable$lifecycle_livedata_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidationRunnable$lambda$1(vo2 vo2Var) {
        t08.checkNotNullParameter(vo2Var, "this$0");
        boolean zHasActiveObservers = vo2Var.getLiveData().hasActiveObservers();
        if (vo2Var.d.compareAndSet(false, true) && zHasActiveObservers) {
            vo2Var.a.execute(vo2Var.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void refreshRunnable$lambda$0(vo2 vo2Var) {
        t08.checkNotNullParameter(vo2Var, "this$0");
        do {
            boolean z = false;
            if (vo2Var.e.compareAndSet(false, true)) {
                Object objC = null;
                boolean z2 = false;
                while (vo2Var.d.compareAndSet(true, false)) {
                    try {
                        objC = vo2Var.c();
                        z2 = true;
                    } catch (Throwable th) {
                        vo2Var.e.set(false);
                        throw th;
                    }
                }
                if (z2) {
                    vo2Var.getLiveData().postValue(objC);
                }
                vo2Var.e.set(false);
                z = z2;
            }
            if (!z) {
                return;
            }
        } while (vo2Var.d.get());
    }

    @ayh
    public abstract T c();

    @dza
    public final AtomicBoolean getComputing$lifecycle_livedata_release() {
        return this.e;
    }

    @dza
    public final Executor getExecutor$lifecycle_livedata_release() {
        return this.a;
    }

    @dza
    public final AtomicBoolean getInvalid$lifecycle_livedata_release() {
        return this.d;
    }

    @dza
    public q<T> getLiveData() {
        return this.c;
    }

    public void invalidate() {
        w40.getInstance().executeOnMainThread(this.g);
    }

    @gb8
    public vo2(@dza Executor executor) {
        t08.checkNotNullParameter(executor, "executor");
        this.a = executor;
        a aVar = new a(this);
        this.b = aVar;
        this.c = aVar;
        this.d = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        this.f = new Runnable() { // from class: to2
            @Override // java.lang.Runnable
            public final void run() {
                vo2.refreshRunnable$lambda$0(this.a);
            }
        };
        this.g = new Runnable() { // from class: uo2
            @Override // java.lang.Runnable
            public final void run() {
                vo2.invalidationRunnable$lambda$1(this.a);
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ vo2(Executor executor, int i, oo3 oo3Var) {
        if ((i & 1) != 0) {
            executor = w40.getIOThreadExecutor();
            t08.checkNotNullExpressionValue(executor, "getIOThreadExecutor()");
        }
        this(executor);
    }
}
