package defpackage;

import androidx.core.app.NotificationCompat;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class dd8 {
    public static final long l = TimeUnit.SECONDS.toNanos(10);
    public static final long m = TimeUnit.MILLISECONDS.toNanos(10);
    public final ScheduledExecutorService a;

    @i07("this")
    public final vhf b;
    public final d c;
    public final boolean d;

    @i07("this")
    public e e;

    @i07("this")
    public ScheduledFuture<?> f;

    @i07("this")
    public ScheduledFuture<?> g;
    public final Runnable h;
    public final Runnable i;
    public final long j;
    public final long k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            synchronized (dd8.this) {
                try {
                    e eVar = dd8.this.e;
                    e eVar2 = e.DISCONNECTED;
                    if (eVar != eVar2) {
                        dd8.this.e = eVar2;
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                dd8.this.c.onPingTimeout();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            synchronized (dd8.this) {
                try {
                    dd8.this.g = null;
                    e eVar = dd8.this.e;
                    e eVar2 = e.PING_SCHEDULED;
                    if (eVar == eVar2) {
                        dd8.this.e = e.PING_SENT;
                        dd8 dd8Var = dd8.this;
                        dd8Var.f = dd8Var.a.schedule(dd8.this.h, dd8.this.k, TimeUnit.NANOSECONDS);
                        z = true;
                    } else {
                        if (dd8.this.e == e.PING_DELAYED) {
                            dd8 dd8Var2 = dd8.this;
                            ScheduledExecutorService scheduledExecutorService = dd8Var2.a;
                            Runnable runnable = dd8.this.i;
                            long j = dd8.this.j;
                            vhf vhfVar = dd8.this.b;
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            dd8Var2.g = scheduledExecutorService.schedule(runnable, j - vhfVar.elapsed(timeUnit), timeUnit);
                            dd8.this.e = eVar2;
                        }
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                dd8.this.c.ping();
            }
        }
    }

    public static final class c implements d {
        public final sr2 a;

        public class a implements g22.a {
            public a() {
            }

            @Override // g22.a
            public void onFailure(Throwable th) {
                c.this.a.shutdownNow(fhf.t.withDescription("Keepalive failed. The connection is likely gone"));
            }

            @Override // g22.a
            public void onSuccess(long j) {
            }
        }

        public c(sr2 sr2Var) {
            this.a = sr2Var;
        }

        @Override // dd8.d
        public void onPingTimeout() {
            this.a.shutdownNow(fhf.t.withDescription("Keepalive failed. The connection is likely gone"));
        }

        @Override // dd8.d
        public void ping() {
            this.a.ping(new a(), sia.directExecutor());
        }
    }

    public interface d {
        void onPingTimeout();

        void ping();
    }

    public enum e {
        IDLE,
        PING_SCHEDULED,
        PING_DELAYED,
        PING_SENT,
        IDLE_AND_PING_SENT,
        DISCONNECTED
    }

    public dd8(d dVar, ScheduledExecutorService scheduledExecutorService, long j, long j2, boolean z) {
        this(dVar, scheduledExecutorService, vhf.createUnstarted(), j, j2, z);
    }

    public static long clampKeepAliveTimeInNanos(long j) {
        return Math.max(j, l);
    }

    public static long clampKeepAliveTimeoutInNanos(long j) {
        return Math.max(j, m);
    }

    public synchronized void onDataReceived() {
        try {
            this.b.reset().start();
            e eVar = this.e;
            e eVar2 = e.PING_SCHEDULED;
            if (eVar == eVar2) {
                this.e = e.PING_DELAYED;
            } else if (eVar == e.PING_SENT || eVar == e.IDLE_AND_PING_SENT) {
                ScheduledFuture<?> scheduledFuture = this.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.e == e.IDLE_AND_PING_SENT) {
                    this.e = e.IDLE;
                } else {
                    this.e = eVar2;
                    bqc.checkState(this.g == null, "There should be no outstanding pingFuture");
                    this.g = this.a.schedule(this.i, this.j, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onTransportActive() {
        try {
            e eVar = this.e;
            if (eVar == e.IDLE) {
                this.e = e.PING_SCHEDULED;
                if (this.g == null) {
                    ScheduledExecutorService scheduledExecutorService = this.a;
                    Runnable runnable = this.i;
                    long j = this.j;
                    vhf vhfVar = this.b;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.g = scheduledExecutorService.schedule(runnable, j - vhfVar.elapsed(timeUnit), timeUnit);
                }
            } else if (eVar == e.IDLE_AND_PING_SENT) {
                this.e = e.PING_SENT;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onTransportIdle() {
        try {
            if (this.d) {
                return;
            }
            e eVar = this.e;
            if (eVar == e.PING_SCHEDULED || eVar == e.PING_DELAYED) {
                this.e = e.IDLE;
            }
            if (this.e == e.PING_SENT) {
                this.e = e.IDLE_AND_PING_SENT;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void onTransportStarted() {
        if (this.d) {
            onTransportActive();
        }
    }

    public synchronized void onTransportTermination() {
        try {
            e eVar = this.e;
            e eVar2 = e.DISCONNECTED;
            if (eVar != eVar2) {
                this.e = eVar2;
                ScheduledFuture<?> scheduledFuture = this.f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledFuture<?> scheduledFuture2 = this.g;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                    this.g = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @nkh
    public dd8(d dVar, ScheduledExecutorService scheduledExecutorService, vhf vhfVar, long j, long j2, boolean z) {
        this.e = e.IDLE;
        this.h = new x49(new a());
        this.i = new x49(new b());
        this.c = (d) bqc.checkNotNull(dVar, "keepAlivePinger");
        this.a = (ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "scheduler");
        this.b = (vhf) bqc.checkNotNull(vhfVar, NotificationCompat.CATEGORY_STOPWATCH);
        this.j = j;
        this.k = j2;
        this.d = z;
        vhfVar.reset().start();
    }
}
