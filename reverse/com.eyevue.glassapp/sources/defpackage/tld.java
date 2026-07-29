package defpackage;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class tld<R> implements jp6<R>, xld<R> {
    public static final a L = new a();

    @k07("this")
    public boolean C;

    @k07("this")
    public boolean F;

    @k07("this")
    @l1b
    public ou6 H;
    public final int a;
    public final int b;
    public final boolean c;
    public final a d;

    @k07("this")
    @l1b
    public R e;

    @k07("this")
    @l1b
    public jld f;

    @k07("this")
    public boolean m;

    @mkh
    public static class a {
        public void a(Object obj) {
            obj.notifyAll();
        }

        public void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public tld(int i, int i2) {
        this(i, i2, true, L);
    }

    private synchronized R doGet(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.c && !isDone()) {
                z8h.assertBackgroundThread();
            }
            if (this.m) {
                throw new CancellationException();
            }
            if (this.F) {
                throw new ExecutionException(this.H);
            }
            if (this.C) {
                return this.e;
            }
            if (l == null) {
                this.d.b(this, 0L);
            } else if (l.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.F) {
                throw new ExecutionException(this.H);
            }
            if (this.m) {
                throw new CancellationException();
            }
            if (!this.C) {
                throw new TimeoutException();
            }
            return this.e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.m = true;
                this.d.a(this);
                jld jldVar = null;
                if (z) {
                    jld jldVar2 = this.f;
                    this.f = null;
                    jldVar = jldVar2;
                }
                if (jldVar != null) {
                    jldVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return doGet(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.kxf
    @l1b
    public synchronized jld getRequest() {
        return this.f;
    }

    @Override // defpackage.kxf
    public void getSize(@kya e4f e4fVar) {
        e4fVar.onSizeReady(this.a, this.b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.m;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.m || this.C || this.F;
    }

    @Override // defpackage.hs8
    public void onDestroy() {
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public synchronized void onLoadFailed(@l1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onLoadStarted(@l1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public synchronized void onResourceReady(@kya R r, @l1b jog<? super R> jogVar) {
    }

    @Override // defpackage.hs8
    public void onStart() {
    }

    @Override // defpackage.hs8
    public void onStop() {
    }

    @Override // defpackage.kxf
    public void removeCallback(@kya e4f e4fVar) {
    }

    @Override // defpackage.kxf
    public synchronized void setRequest(@l1b jld jldVar) {
        this.f = jldVar;
    }

    public String toString() {
        jld jldVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                jldVar = null;
                if (this.m) {
                    str = "CANCELLED";
                } else if (this.F) {
                    str = "FAILURE";
                } else if (this.C) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    jldVar = this.f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jldVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + jldVar + "]]";
    }

    public tld(int i, int i2, boolean z, a aVar) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = aVar;
    }

    @Override // defpackage.xld
    public synchronized boolean onLoadFailed(@l1b ou6 ou6Var, Object obj, kxf<R> kxfVar, boolean z) {
        this.F = true;
        this.H = ou6Var;
        this.d.a(this);
        return false;
    }

    @Override // defpackage.xld
    public synchronized boolean onResourceReady(R r, Object obj, kxf<R> kxfVar, ig3 ig3Var, boolean z) {
        this.C = true;
        this.e = r;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @kya TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return doGet(Long.valueOf(timeUnit.toMillis(j)));
    }
}
