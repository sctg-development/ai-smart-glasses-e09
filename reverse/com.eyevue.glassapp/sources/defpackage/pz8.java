package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pz8 implements qz8 {
    public static final String d = "ExoPlayer:Loader:";
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final c i;
    public static final c j;
    public static final c k;
    public static final c l;
    public final wfd a;

    @l1b
    public d<? extends e> b;

    @l1b
    public IOException c;

    public interface b<T extends e> {
        void onLoadCanceled(T t, long j, long j2, boolean z);

        void onLoadCompleted(T t, long j, long j2);

        c onLoadError(T t, long j, long j2, IOException iOException, int i);

        default void onLoadStarted(T t, long j, long j2, int i) {
        }
    }

    public static final class c {
        public final int a;
        public final long b;

        public boolean isRetry() {
            int i = this.a;
            return i == 0 || i == 1;
        }

        private c(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    @nrf({"HandlerLeak"})
    public final class d<T extends e> extends Handler implements Runnable {
        public static final String L = "LoadTask";
        public static final int M = 1;
        public static final int N = 2;
        public static final int Q = 3;
        public static final int X = 4;
        public boolean C;
        public volatile boolean F;
        public final int a;
        public final T b;
        public final long c;

        @l1b
        public b<T> d;

        @l1b
        public IOException e;
        public int f;

        @l1b
        public Thread m;

        public d(Looper looper, T t, b<T> bVar, int i, long j) {
            super(looper);
            this.b = t;
            this.d = bVar;
            this.a = i;
            this.c = j;
        }

        private void execute() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) r80.checkNotNull(this.d)).onLoadStarted(this.b, jElapsedRealtime, jElapsedRealtime - this.c, this.f);
            this.e = null;
            pz8.this.a.execute((Runnable) r80.checkNotNull(pz8.this.b));
        }

        private void finish() {
            pz8.this.b = null;
        }

        private long getRetryDelayMillis() {
            return Math.min((this.f - 1) * 1000, 5000);
        }

        public void cancel(boolean z) {
            this.F = z;
            this.e = null;
            if (hasMessages(1)) {
                this.C = true;
                removeMessages(1);
                if (!z) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.C = true;
                        this.b.cancelLoad();
                        Thread thread = this.m;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                finish();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) r80.checkNotNull(this.d)).onLoadCanceled(this.b, jElapsedRealtime, jElapsedRealtime - this.c, true);
                this.d = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.F) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                execute();
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            finish();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.c;
            b bVar = (b) r80.checkNotNull(this.d);
            if (this.C) {
                bVar.onLoadCanceled(this.b, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 2) {
                try {
                    bVar.onLoadCompleted(this.b, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    q49.e(L, "Unexpected exception handling load completed", e);
                    pz8.this.c = new h(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            c cVarOnLoadError = bVar.onLoadError(this.b, jElapsedRealtime, j, iOException, i3);
            if (cVarOnLoadError.a == 3) {
                pz8.this.c = this.e;
            } else if (cVarOnLoadError.a != 2) {
                if (cVarOnLoadError.a == 1) {
                    this.f = 1;
                }
                start(cVarOnLoadError.b != ij1.b ? cVarOnLoadError.b : getRetryDelayMillis());
            }
        }

        public void maybeThrowError(int i) throws IOException {
            IOException iOException = this.e;
            if (iOException != null && this.f > i) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.C;
                    this.m = Thread.currentThread();
                }
                if (!z) {
                    ggg.beginSection("load:" + this.b.getClass().getSimpleName());
                    try {
                        this.b.load();
                        ggg.endSection();
                    } catch (Throwable th) {
                        ggg.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.m = null;
                    Thread.interrupted();
                }
                if (this.F) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.F) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Error e2) {
                if (!this.F) {
                    q49.e(L, "Unexpected error loading stream", e2);
                    obtainMessage(4, e2).sendToTarget();
                }
                throw e2;
            } catch (Exception e3) {
                if (this.F) {
                    return;
                }
                q49.e(L, "Unexpected exception loading stream", e3);
                obtainMessage(3, new h(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                if (this.F) {
                    return;
                }
                q49.e(L, "OutOfMemory error loading stream", e4);
                obtainMessage(3, new h(e4)).sendToTarget();
            }
        }

        public void start(long j) {
            r80.checkState(pz8.this.b == null);
            pz8.this.b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(1, j);
            } else {
                execute();
            }
        }
    }

    public interface e {
        void cancelLoad();

        void load() throws IOException;
    }

    public interface f {
        void onLoaderReleased();
    }

    public static final class g implements Runnable {
        public final f a;

        public g(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onLoaderReleased();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb.append(str);
            super(sb.toString(), th);
        }
    }

    static {
        long j2 = ij1.b;
        i = createRetryAction(false, ij1.b);
        j = createRetryAction(true, ij1.b);
        k = new c(2, j2);
        l = new c(3, j2);
    }

    public pz8(String str) {
        this(wfd.from(x8h.newSingleThreadExecutor(d + str), new qu2() { // from class: nz8
            @Override // defpackage.qu2
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    public static c createRetryAction(boolean z, long j2) {
        return new c(z ? 1 : 0, j2);
    }

    public void cancelLoading() {
        ((d) r80.checkStateNotNull(this.b)).cancel(false);
    }

    public void clearFatalError() {
        this.c = null;
    }

    public boolean hasFatalError() {
        return this.c != null;
    }

    public boolean isLoading() {
        return this.b != null;
    }

    @Override // defpackage.qz8
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends e> long startLoading(T t, b<T> bVar, int i2) {
        Looper looper = (Looper) r80.checkStateNotNull(Looper.myLooper());
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t, bVar, i2, jElapsedRealtime).start(0L);
        return jElapsedRealtime;
    }

    @Override // defpackage.qz8
    public void maybeThrowError(int i2) throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = dVar.a;
            }
            dVar.maybeThrowError(i2);
        }
    }

    public void release(@l1b f fVar) {
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            dVar.cancel(true);
        }
        if (fVar != null) {
            this.a.execute(new g(fVar));
        }
        this.a.release();
    }

    public pz8(wfd wfdVar) {
        this.a = wfdVar;
    }
}
