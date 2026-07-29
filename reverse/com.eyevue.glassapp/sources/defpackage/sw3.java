package defpackage;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class sw3<ReqT, RespT> extends l02<ReqT, RespT> {
    public static final Logger j = Logger.getLogger(sw3.class.getName());
    public static final l02<Object, Object> k = new j();
    public static final /* synthetic */ boolean l = false;

    @i1b
    public final ScheduledFuture<?> a;
    public final Executor b;
    public final ax2 c;
    public volatile boolean d;
    public l02.a<RespT> e;
    public l02<ReqT, RespT> f;

    @i07("this")
    public fhf g;

    @i07("this")
    public List<Runnable> h = new ArrayList();

    @i07("this")
    public l<RespT> i;

    public class a extends ay2 {
        public a(ax2 ax2Var) {
            super(ax2Var);
        }

        @Override // defpackage.ay2
        public void runInContext() {
            sw3.this.drainPendingCalls();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ StringBuilder a;

        public b(StringBuilder sb) {
            this.a = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.cancel(fhf.i.withDescription(this.a.toString()), true);
        }
    }

    public class c extends ay2 {
        public final /* synthetic */ l b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l lVar) {
            super(sw3.this.c);
            this.b = lVar;
        }

        @Override // defpackage.ay2
        public void runInContext() {
            this.b.b();
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ l02.a a;
        public final /* synthetic */ bda b;

        public d(l02.a aVar, bda bdaVar) {
            this.a = aVar;
            this.b = bdaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.start(this.a, this.b);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ fhf a;

        public e(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.cancel(this.a.getDescription(), this.a.getCause());
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ Object a;

        public f(Object obj) {
            this.a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.sendMessage(this.a);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ boolean a;

        public g(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.setMessageCompression(this.a);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ int a;

        public h(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.request(this.a);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sw3.this.f.halfClose();
        }
    }

    public class j extends l02<Object, Object> {
        @Override // defpackage.l02
        public void cancel(String str, Throwable th) {
        }

        @Override // defpackage.l02
        public void halfClose() {
        }

        @Override // defpackage.l02
        public boolean isReady() {
            return false;
        }

        @Override // defpackage.l02
        public void request(int i) {
        }

        @Override // defpackage.l02
        public void sendMessage(Object obj) {
        }

        @Override // defpackage.l02
        public void start(l02.a<Object> aVar, bda bdaVar) {
        }
    }

    public final class k extends ay2 {
        public final l02.a<RespT> b;
        public final fhf c;

        public k(l02.a<RespT> aVar, fhf fhfVar) {
            super(sw3.this.c);
            this.b = aVar;
            this.c = fhfVar;
        }

        @Override // defpackage.ay2
        public void runInContext() {
            this.b.onClose(this.c, new bda());
        }
    }

    public static final class l<RespT> extends l02.a<RespT> {
        public static final /* synthetic */ boolean d = false;
        public final l02.a<RespT> a;
        public volatile boolean b;

        @i07("this")
        public List<Runnable> c = new ArrayList();

        public class a implements Runnable {
            public final /* synthetic */ bda a;

            public a(bda bdaVar) {
                this.a = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.a.onHeaders(this.a);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Object a;

            public b(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.a.onMessage(this.a);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ fhf a;
            public final /* synthetic */ bda b;

            public c(fhf fhfVar, bda bdaVar) {
                this.a = fhfVar;
                this.b = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.a.onClose(this.a, this.b);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.a.onReady();
            }
        }

        public l(l02.a<RespT> aVar) {
            this.a = aVar;
        }

        private void delayOrExecute(Runnable runnable) {
            synchronized (this) {
                try {
                    if (this.b) {
                        runnable.run();
                    } else {
                        this.c.add(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            List<Runnable> list;
            List<Runnable> arrayList = new ArrayList<>();
            while (true) {
                synchronized (this) {
                    try {
                        if (this.c.isEmpty()) {
                            this.c = null;
                            this.b = true;
                            return;
                        } else {
                            list = this.c;
                            this.c = arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                list.clear();
                arrayList = list;
            }
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            delayOrExecute(new c(fhfVar, bdaVar));
        }

        @Override // l02.a
        public void onHeaders(bda bdaVar) {
            if (this.b) {
                this.a.onHeaders(bdaVar);
            } else {
                delayOrExecute(new a(bdaVar));
            }
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            if (this.b) {
                this.a.onMessage(respt);
            } else {
                delayOrExecute(new b(respt));
            }
        }

        @Override // l02.a
        public void onReady() {
            if (this.b) {
                this.a.onReady();
            } else {
                delayOrExecute(new d());
            }
        }
    }

    public sw3(Executor executor, ScheduledExecutorService scheduledExecutorService, @i1b ii3 ii3Var) {
        this.b = (Executor) bqc.checkNotNull(executor, "callExecutor");
        bqc.checkNotNull(scheduledExecutorService, "scheduler");
        this.c = ax2.current();
        this.a = scheduleDeadlineIfNeeded(scheduledExecutorService, ii3Var);
    }

    private void delayOrExecute(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.d) {
                    runnable.run();
                } else {
                    this.h.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        r0.next().run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drainPendingCalls() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.h     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.h = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.d = r0     // Catch: java.lang.Throwable -> L24
            sw3$l<RespT> r0 = r3.i     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.b
            sw3$c r2 = new sw3$c
            r2.<init>(r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List<java.lang.Runnable> r1 = r3.h     // Catch: java.lang.Throwable -> L24
            r3.h = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw3.drainPendingCalls():void");
    }

    private boolean isAbeforeB(@i1b ii3 ii3Var, @i1b ii3 ii3Var2) {
        if (ii3Var2 == null) {
            return true;
        }
        if (ii3Var == null) {
            return false;
        }
        return ii3Var.isBefore(ii3Var2);
    }

    @i1b
    private ScheduledFuture<?> scheduleDeadlineIfNeeded(ScheduledExecutorService scheduledExecutorService, @i1b ii3 ii3Var) {
        ii3 deadline = this.c.getDeadline();
        if (ii3Var == null && deadline == null) {
            return null;
        }
        long jTimeRemaining = ii3Var != null ? ii3Var.timeRemaining(TimeUnit.NANOSECONDS) : Long.MAX_VALUE;
        if (deadline != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (deadline.timeRemaining(timeUnit) < jTimeRemaining) {
                jTimeRemaining = deadline.timeRemaining(timeUnit);
                Logger logger = j;
                if (logger.isLoggable(Level.FINE)) {
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jTimeRemaining)));
                    if (ii3Var == null) {
                        sb.append(" Explicit call timeout was not set.");
                    } else {
                        sb.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(ii3Var.timeRemaining(timeUnit))));
                    }
                    logger.fine(sb.toString());
                }
            }
        }
        long jAbs = Math.abs(jTimeRemaining);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit2.toNanos(1L);
        long jAbs2 = Math.abs(jTimeRemaining) % timeUnit2.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        String str = isAbeforeB(deadline, ii3Var) ? "Context" : "CallOptions";
        if (jTimeRemaining < 0) {
            sb2.append("ClientCall started after ");
            sb2.append(str);
            sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb2.append("Deadline ");
            sb2.append(str);
            sb2.append(" will be exceeded in ");
        }
        sb2.append(nanos);
        sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s. ");
        return scheduledExecutorService.schedule(new b(sb2), jTimeRemaining, TimeUnit.NANOSECONDS);
    }

    @i07("this")
    private void setRealCall(l02<ReqT, RespT> l02Var) {
        l02<ReqT, RespT> l02Var2 = this.f;
        bqc.checkState(l02Var2 == null, "realCall already set to %s", l02Var2);
        ScheduledFuture<?> scheduledFuture = this.a;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f = l02Var;
    }

    @Override // defpackage.l02
    public final void cancel(@i1b String str, @i1b Throwable th) {
        fhf fhfVar = fhf.f;
        fhf fhfVarWithDescription = str != null ? fhfVar.withDescription(str) : fhfVar.withDescription("Call cancelled without message");
        if (th != null) {
            fhfVarWithDescription = fhfVarWithDescription.withCause(th);
        }
        cancel(fhfVarWithDescription, false);
    }

    public void e() {
    }

    @nkh
    public final l02<ReqT, RespT> f() {
        return this.f;
    }

    @Override // defpackage.l02
    public final cc0 getAttributes() {
        l02<ReqT, RespT> l02Var;
        synchronized (this) {
            l02Var = this.f;
        }
        return l02Var != null ? l02Var.getAttributes() : cc0.c;
    }

    @Override // defpackage.l02
    public final void halfClose() {
        delayOrExecute(new i());
    }

    @Override // defpackage.l02
    public final boolean isReady() {
        if (this.d) {
            return this.f.isReady();
        }
        return false;
    }

    @Override // defpackage.l02
    public final void request(int i2) {
        if (this.d) {
            this.f.request(i2);
        } else {
            delayOrExecute(new h(i2));
        }
    }

    @Override // defpackage.l02
    public final void sendMessage(ReqT reqt) {
        if (this.d) {
            this.f.sendMessage(reqt);
        } else {
            delayOrExecute(new f(reqt));
        }
    }

    public final Runnable setCall(l02<ReqT, RespT> l02Var) {
        synchronized (this) {
            try {
                if (this.f != null) {
                    return null;
                }
                setRealCall((l02) bqc.checkNotNull(l02Var, NotificationCompat.CATEGORY_CALL));
                return new a(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.l02
    public final void setMessageCompression(boolean z) {
        if (this.d) {
            this.f.setMessageCompression(z);
        } else {
            delayOrExecute(new g(z));
        }
    }

    @Override // defpackage.l02
    public final void start(l02.a<RespT> aVar, bda bdaVar) {
        fhf fhfVar;
        boolean z;
        bqc.checkState(this.e == null, "already started");
        synchronized (this) {
            try {
                this.e = (l02.a) bqc.checkNotNull(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                fhfVar = this.g;
                z = this.d;
                if (!z) {
                    l<RespT> lVar = new l<>(aVar);
                    this.i = lVar;
                    aVar = lVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fhfVar != null) {
            this.b.execute(new k(aVar, fhfVar));
        } else if (z) {
            this.f.start(aVar, bdaVar);
        } else {
            delayOrExecute(new d(aVar, bdaVar));
        }
    }

    public String toString() {
        return tia.toStringHelper(this).add("realCall", this.f).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void cancel(fhf fhfVar, boolean z) {
        boolean z2;
        l02.a<RespT> aVar;
        synchronized (this) {
            try {
                if (this.f == null) {
                    setRealCall(k);
                    aVar = this.e;
                    this.g = fhfVar;
                    z2 = false;
                } else {
                    if (z) {
                        return;
                    }
                    z2 = true;
                    aVar = null;
                }
                if (z2) {
                    delayOrExecute(new e(fhfVar));
                } else {
                    if (aVar != null) {
                        this.b.execute(new k(aVar, fhfVar));
                    }
                    drainPendingCalls();
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
