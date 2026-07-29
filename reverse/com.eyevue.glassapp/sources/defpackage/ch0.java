package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class ch0 {

    @dza
    public static final a m = new a(null);

    @dza
    public static final String n = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";
    public crf a;

    @dza
    public final Handler b;

    @k1b
    public Runnable c;

    @dza
    public final Object d;
    public long e;

    @dza
    public final Executor f;

    @k07("lock")
    public int g;

    @k07("lock")
    public long h;

    @k07("lock")
    @k1b
    public brf i;
    public boolean j;

    @dza
    public final Runnable k;

    @dza
    public final Runnable l;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public ch0(long j, @dza TimeUnit timeUnit, @dza Executor executor) {
        t08.checkNotNullParameter(timeUnit, "autoCloseTimeUnit");
        t08.checkNotNullParameter(executor, "autoCloseExecutor");
        this.b = new Handler(Looper.getMainLooper());
        this.d = new Object();
        this.e = timeUnit.toMillis(j);
        this.f = executor;
        this.h = SystemClock.uptimeMillis();
        this.k = new Runnable() { // from class: ah0
            @Override // java.lang.Runnable
            public final void run() {
                ch0.executeAutoCloser$lambda$0(this.a);
            }
        };
        this.l = new Runnable() { // from class: bh0
            @Override // java.lang.Runnable
            public final void run() {
                ch0.autoCloser$lambda$3(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void autoCloser$lambda$3(ch0 ch0Var) {
        u1h u1hVar;
        t08.checkNotNullParameter(ch0Var, "this$0");
        synchronized (ch0Var.d) {
            try {
                if (SystemClock.uptimeMillis() - ch0Var.h < ch0Var.e) {
                    return;
                }
                if (ch0Var.g != 0) {
                    return;
                }
                Runnable runnable = ch0Var.c;
                if (runnable != null) {
                    runnable.run();
                    u1hVar = u1h.a;
                } else {
                    u1hVar = null;
                }
                if (u1hVar == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                brf brfVar = ch0Var.i;
                if (brfVar != null && brfVar.isOpen()) {
                    brfVar.close();
                }
                ch0Var.i = null;
                u1h u1hVar2 = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAutoCloser$lambda$0(ch0 ch0Var) {
        t08.checkNotNullParameter(ch0Var, "this$0");
        ch0Var.f.execute(ch0Var.l);
    }

    public final void closeDatabaseIfOpen() throws IOException {
        synchronized (this.d) {
            try {
                this.j = true;
                brf brfVar = this.i;
                if (brfVar != null) {
                    brfVar.close();
                }
                this.i = null;
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void decrementCountAndScheduleClose() {
        synchronized (this.d) {
            try {
                int i = this.g;
                if (i <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i2 = i - 1;
                this.g = i2;
                if (i2 == 0) {
                    if (this.i == null) {
                        return;
                    } else {
                        this.b.postDelayed(this.k, this.e);
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <V> V executeRefCountingFunction(@dza gm6<? super brf, ? extends V> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            return gm6Var.invoke(incrementCountAndEnsureDbIsOpen());
        } finally {
            decrementCountAndScheduleClose();
        }
    }

    @k1b
    public final brf getDelegateDatabase$room_runtime_release() {
        return this.i;
    }

    @dza
    public final crf getDelegateOpenHelper() {
        crf crfVar = this.a;
        if (crfVar != null) {
            return crfVar;
        }
        t08.throwUninitializedPropertyAccessException("delegateOpenHelper");
        return null;
    }

    public final long getLastDecrementRefCountTimeStamp$room_runtime_release() {
        return this.h;
    }

    @k1b
    public final Runnable getOnAutoCloseCallback$room_runtime_release() {
        return this.c;
    }

    public final int getRefCount$room_runtime_release() {
        return this.g;
    }

    @mkh
    public final int getRefCountForTest$room_runtime_release() {
        int i;
        synchronized (this.d) {
            i = this.g;
        }
        return i;
    }

    @dza
    public final brf incrementCountAndEnsureDbIsOpen() {
        synchronized (this.d) {
            this.b.removeCallbacks(this.k);
            this.g++;
            if (this.j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            brf brfVar = this.i;
            if (brfVar != null && brfVar.isOpen()) {
                return brfVar;
            }
            brf writableDatabase = getDelegateOpenHelper().getWritableDatabase();
            this.i = writableDatabase;
            return writableDatabase;
        }
    }

    public final void init(@dza crf crfVar) {
        t08.checkNotNullParameter(crfVar, "delegateOpenHelper");
        setDelegateOpenHelper(crfVar);
    }

    public final boolean isActive() {
        return !this.j;
    }

    public final void setAutoCloseCallback(@dza Runnable runnable) {
        t08.checkNotNullParameter(runnable, "onAutoClose");
        this.c = runnable;
    }

    public final void setDelegateDatabase$room_runtime_release(@k1b brf brfVar) {
        this.i = brfVar;
    }

    public final void setDelegateOpenHelper(@dza crf crfVar) {
        t08.checkNotNullParameter(crfVar, "<set-?>");
        this.a = crfVar;
    }

    public final void setLastDecrementRefCountTimeStamp$room_runtime_release(long j) {
        this.h = j;
    }

    public final void setOnAutoCloseCallback$room_runtime_release(@k1b Runnable runnable) {
        this.c = runnable;
    }

    public final void setRefCount$room_runtime_release(int i) {
        this.g = i;
    }
}
