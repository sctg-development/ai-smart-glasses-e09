package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n1855#3,2:192\n*S KotlinDebug\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n*L\n154#1:192,2\n*E\n"})
public final class wl6 {

    @dza
    public final Executor a;

    @dza
    public final dm6<u1h> b;

    @dza
    public final Object c;

    @k07("lock")
    public int d;

    @k07("lock")
    public boolean e;

    @k07("lock")
    public boolean f;

    @k07("lock")
    @dza
    public final List<dm6<u1h>> g;

    @dza
    public final Runnable h;

    public wl6(@dza Executor executor, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(dm6Var, "reportFullyDrawn");
        this.a = executor;
        this.b = dm6Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: vl6
            @Override // java.lang.Runnable
            public final void run() {
                wl6.reportRunnable$lambda$2(this.a);
            }
        };
    }

    private final void postWhenReportersAreDone() {
        if (this.e || this.d != 0) {
            return;
        }
        this.e = true;
        this.a.execute(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportRunnable$lambda$2(wl6 wl6Var) {
        t08.checkNotNullParameter(wl6Var, "this$0");
        synchronized (wl6Var.c) {
            try {
                wl6Var.e = false;
                if (wl6Var.d == 0 && !wl6Var.f) {
                    wl6Var.b.invoke();
                    wl6Var.fullyDrawnReported();
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void addOnReportDrawnListener(@dza dm6<u1h> dm6Var) {
        boolean z;
        t08.checkNotNullParameter(dm6Var, "callback");
        synchronized (this.c) {
            if (this.f) {
                z = true;
            } else {
                this.g.add(dm6Var);
                z = false;
            }
        }
        if (z) {
            dm6Var.invoke();
        }
    }

    public final void addReporter() {
        synchronized (this.c) {
            try {
                if (!this.f) {
                    this.d++;
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void fullyDrawnReported() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator<T> it = this.g.iterator();
                while (it.hasNext()) {
                    ((dm6) it.next()).invoke();
                }
                this.g.clear();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isFullyDrawnReported() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }

    public final void removeOnReportDrawnListener(@dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "callback");
        synchronized (this.c) {
            this.g.remove(dm6Var);
            u1h u1hVar = u1h.a;
        }
    }

    public final void removeReporter() {
        int i;
        synchronized (this.c) {
            try {
                if (!this.f && (i = this.d) > 0) {
                    this.d = i - 1;
                    postWhenReportersAreDone();
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
