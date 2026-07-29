package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class m02<ReqT, RespT> extends l02<ReqT, RespT> {
    public static final Logger t = Logger.getLogger(m02.class.getName());
    public static final byte[] u = "gzip".getBytes(Charset.forName("US-ASCII"));
    public static final double v = TimeUnit.SECONDS.toNanos(1) * 1.0d;
    public final hea<ReqT, RespT> a;
    public final rwf b;
    public final Executor c;
    public final boolean d;
    public final fm1 e;
    public final ax2 f;
    public volatile ScheduledFuture<?> g;
    public final boolean h;
    public bm1 i;
    public d22 j;
    public volatile boolean k;
    public boolean l;
    public boolean m;
    public final e n;
    public final ScheduledExecutorService p;
    public boolean q;
    public final m02<ReqT, RespT>.f o = new f();
    public gk3 r = gk3.getDefaultInstance();
    public no2 s = no2.getDefaultInstance();

    public class b extends ay2 {
        public final /* synthetic */ l02.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l02.a aVar) {
            super(m02.this.f);
            this.b = aVar;
        }

        @Override // defpackage.ay2
        public void runInContext() {
            m02 m02Var = m02.this;
            m02Var.closeObserver(this.b, fy2.statusFromCancelled(m02Var.f), new bda());
        }
    }

    public class c extends ay2 {
        public final /* synthetic */ l02.a b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l02.a aVar, String str) {
            super(m02.this.f);
            this.b = aVar;
            this.c = str;
        }

        @Override // defpackage.ay2
        public void runInContext() {
            m02.this.closeObserver(this.b, fhf.s.withDescription(String.format("Unable to find compressor by name %s", this.c)), new bda());
        }
    }

    public class d implements e22 {
        public final l02.a<RespT> a;
        public fhf b;

        public final class a extends ay2 {
            public final /* synthetic */ du8 b;
            public final /* synthetic */ bda c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(du8 du8Var, bda bdaVar) {
                super(m02.this.f);
                this.b = du8Var;
                this.c = bdaVar;
            }

            private void runInternal() {
                if (d.this.b != null) {
                    return;
                }
                try {
                    d.this.a.onHeaders(this.c);
                } catch (Throwable th) {
                    d.this.exceptionThrown(fhf.f.withCause(th).withDescription("Failed to read headers"));
                }
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ClientCall$Listener.headersRead");
                try {
                    u6c.attachTag(m02.this.b);
                    u6c.linkIn(this.b);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public final class b extends ay2 {
            public final /* synthetic */ du8 b;
            public final /* synthetic */ pif.a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(du8 du8Var, pif.a aVar) {
                super(m02.this.f);
                this.b = du8Var;
                this.c = aVar;
            }

            /* JADX WARN: Bottom block not found for handler: all -> 0x002f */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            
                return;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private void runInternal() {
                /*
                    r3 = this;
                    m02$d r0 = m02.d.this
                    fhf r0 = m02.d.a(r0)
                    if (r0 == 0) goto Le
                    pif$a r0 = r3.c
                    defpackage.b07.b(r0)
                    return
                Le:
                    pif$a r0 = r3.c     // Catch: java.lang.Throwable -> L2f
                    java.io.InputStream r0 = r0.next()     // Catch: java.lang.Throwable -> L2f
                    if (r0 == 0) goto L4c
                    m02$d r1 = m02.d.this     // Catch: java.lang.Throwable -> L31
                    l02$a r1 = m02.d.b(r1)     // Catch: java.lang.Throwable -> L31
                    m02$d r2 = m02.d.this     // Catch: java.lang.Throwable -> L31
                    m02 r2 = defpackage.m02.this     // Catch: java.lang.Throwable -> L31
                    hea r2 = defpackage.m02.c(r2)     // Catch: java.lang.Throwable -> L31
                    java.lang.Object r2 = r2.parseResponse(r0)     // Catch: java.lang.Throwable -> L31
                    r1.onMessage(r2)     // Catch: java.lang.Throwable -> L31
                    r0.close()     // Catch: java.lang.Throwable -> L2f
                    goto Le
                L2f:
                    r0 = move-exception
                    goto L36
                L31:
                    r1 = move-exception
                    defpackage.b07.closeQuietly(r0)     // Catch: java.lang.Throwable -> L2f
                    throw r1     // Catch: java.lang.Throwable -> L2f
                L36:
                    pif$a r1 = r3.c
                    defpackage.b07.b(r1)
                    m02$d r1 = m02.d.this
                    fhf r2 = defpackage.fhf.f
                    fhf r0 = r2.withCause(r0)
                    java.lang.String r2 = "Failed to read message."
                    fhf r0 = r0.withDescription(r2)
                    m02.d.c(r1, r0)
                L4c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: m02.d.b.runInternal():void");
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ClientCall$Listener.messagesAvailable");
                try {
                    u6c.attachTag(m02.this.b);
                    u6c.linkIn(this.b);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public final class c extends ay2 {
            public final /* synthetic */ du8 b;
            public final /* synthetic */ fhf c;
            public final /* synthetic */ bda d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(du8 du8Var, fhf fhfVar, bda bdaVar) {
                super(m02.this.f);
                this.b = du8Var;
                this.c = fhfVar;
                this.d = bdaVar;
            }

            private void runInternal() {
                fhf fhfVar = this.c;
                bda bdaVar = this.d;
                if (d.this.b != null) {
                    fhfVar = d.this.b;
                    bdaVar = new bda();
                }
                m02.this.k = true;
                try {
                    d dVar = d.this;
                    m02.this.closeObserver(dVar.a, fhfVar, bdaVar);
                } finally {
                    m02.this.removeContextListenerAndCancelDeadlineFuture();
                    m02.this.e.reportCallEnded(fhfVar.isOk());
                }
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ClientCall$Listener.onClose");
                try {
                    u6c.attachTag(m02.this.b);
                    u6c.linkIn(this.b);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: m02$d$d, reason: collision with other inner class name */
        public final class C0516d extends ay2 {
            public final /* synthetic */ du8 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0516d(du8 du8Var) {
                super(m02.this.f);
                this.b = du8Var;
            }

            private void runInternal() {
                if (d.this.b != null) {
                    return;
                }
                try {
                    d.this.a.onReady();
                } catch (Throwable th) {
                    d.this.exceptionThrown(fhf.f.withCause(th).withDescription("Failed to call onReady."));
                }
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ClientCall$Listener.onReady");
                try {
                    u6c.attachTag(m02.this.b);
                    u6c.linkIn(this.b);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public d(l02.a<RespT> aVar) {
            this.a = (l02.a) bqc.checkNotNull(aVar, "observer");
        }

        private void closedInternal(fhf fhfVar, e22.a aVar, bda bdaVar) {
            ii3 ii3VarEffectiveDeadline = m02.this.effectiveDeadline();
            if (fhfVar.getCode() == fhf.b.CANCELLED && ii3VarEffectiveDeadline != null && ii3VarEffectiveDeadline.isExpired()) {
                fs7 fs7Var = new fs7();
                m02.this.j.appendTimeoutInsight(fs7Var);
                fhfVar = fhf.i.augmentDescription("ClientCall was cancelled at or after deadline. " + fs7Var);
                bdaVar = new bda();
            }
            m02.this.c.execute(new c(u6c.linkOut(), fhfVar, bdaVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void exceptionThrown(fhf fhfVar) {
            this.b = fhfVar;
            m02.this.j.cancel(fhfVar);
        }

        @Override // defpackage.e22
        public void closed(fhf fhfVar, e22.a aVar, bda bdaVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ClientStreamListener.closed");
            try {
                u6c.attachTag(m02.this.b);
                closedInternal(fhfVar, aVar, bdaVar);
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.e22
        public void headersRead(bda bdaVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ClientStreamListener.headersRead");
            try {
                u6c.attachTag(m02.this.b);
                m02.this.c.execute(new a(u6c.linkOut(), bdaVar));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ClientStreamListener.messagesAvailable");
            try {
                u6c.attachTag(m02.this.b);
                m02.this.c.execute(new b(u6c.linkOut(), aVar));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void onReady() {
            if (m02.this.a.getType().clientSendsOneMessage()) {
                return;
            }
            oyf oyfVarTraceTask = u6c.traceTask("ClientStreamListener.onReady");
            try {
                u6c.attachTag(m02.this.b);
                m02.this.c.execute(new C0516d(u6c.linkOut()));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public interface e {
        d22 newStream(hea<?, ?> heaVar, bm1 bm1Var, bda bdaVar, ax2 ax2Var);
    }

    public final class f implements ax2.g {
        private f() {
        }

        @Override // ax2.g
        public void cancelled(ax2 ax2Var) {
            m02.this.j.cancel(fy2.statusFromCancelled(ax2Var));
        }
    }

    public class g implements Runnable {
        public final long a;

        public g(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            fs7 fs7Var = new fs7();
            m02.this.j.appendTimeoutInsight(fs7Var);
            long jAbs = Math.abs(this.a);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long nanos = jAbs / timeUnit.toNanos(1L);
            long jAbs2 = Math.abs(this.a) % timeUnit.toNanos(1L);
            StringBuilder sb = new StringBuilder();
            sb.append("deadline exceeded after ");
            if (this.a < 0) {
                sb.append('-');
            }
            sb.append(nanos);
            Locale locale = Locale.US;
            sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
            sb.append("s. ");
            Long l = (Long) m02.this.i.getOption(f22.a);
            sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", Double.valueOf(l == null ? 0.0d : l.longValue() / m02.v)));
            sb.append(fs7Var);
            m02.this.j.cancel(fhf.i.augmentDescription(sb.toString()));
        }
    }

    public m02(hea<ReqT, RespT> heaVar, Executor executor, bm1 bm1Var, e eVar, ScheduledExecutorService scheduledExecutorService, fm1 fm1Var, @i1b qx7 qx7Var) {
        this.a = heaVar;
        rwf rwfVarCreateTag = u6c.createTag(heaVar.getFullMethodName(), System.identityHashCode(this));
        this.b = rwfVarCreateTag;
        if (executor == sia.directExecutor()) {
            this.c = new jie();
            this.d = true;
        } else {
            this.c = new vje(executor);
            this.d = false;
        }
        this.e = fm1Var;
        this.f = ax2.current();
        this.h = heaVar.getType() == hea.d.UNARY || heaVar.getType() == hea.d.SERVER_STREAMING;
        this.i = bm1Var;
        this.n = eVar;
        this.p = scheduledExecutorService;
        u6c.event("ClientCall.<init>", rwfVarCreateTag);
    }

    private void applyMethodConfig() {
        oe9.b bVar = (oe9.b) this.i.getOption(oe9.b.g);
        if (bVar == null) {
            return;
        }
        Long l = bVar.a;
        if (l != null) {
            ii3 ii3VarAfter = ii3.after(l.longValue(), TimeUnit.NANOSECONDS);
            ii3 deadline = this.i.getDeadline();
            if (deadline == null || ii3VarAfter.compareTo(deadline) < 0) {
                this.i = this.i.withDeadline(ii3VarAfter);
            }
        }
        Boolean bool = bVar.b;
        if (bool != null) {
            this.i = bool.booleanValue() ? this.i.withWaitForReady() : this.i.withoutWaitForReady();
        }
        if (bVar.c != null) {
            Integer maxInboundMessageSize = this.i.getMaxInboundMessageSize();
            if (maxInboundMessageSize != null) {
                this.i = this.i.withMaxInboundMessageSize(Math.min(maxInboundMessageSize.intValue(), bVar.c.intValue()));
            } else {
                this.i = this.i.withMaxInboundMessageSize(bVar.c.intValue());
            }
        }
        if (bVar.d != null) {
            Integer maxOutboundMessageSize = this.i.getMaxOutboundMessageSize();
            if (maxOutboundMessageSize != null) {
                this.i = this.i.withMaxOutboundMessageSize(Math.min(maxOutboundMessageSize.intValue(), bVar.d.intValue()));
            } else {
                this.i = this.i.withMaxOutboundMessageSize(bVar.d.intValue());
            }
        }
    }

    private void cancelInternal(@i1b String str, @i1b Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            t.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.l) {
            return;
        }
        this.l = true;
        try {
            if (this.j != null) {
                fhf fhfVar = fhf.f;
                fhf fhfVarWithDescription = str != null ? fhfVar.withDescription(str) : fhfVar.withDescription("Call cancelled without message");
                if (th != null) {
                    fhfVarWithDescription = fhfVarWithDescription.withCause(th);
                }
                this.j.cancel(fhfVarWithDescription);
            }
        } finally {
            removeContextListenerAndCancelDeadlineFuture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeObserver(l02.a<RespT> aVar, fhf fhfVar, bda bdaVar) {
        aVar.onClose(fhfVar, bdaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @i1b
    public ii3 effectiveDeadline() {
        return min(this.i.getDeadline(), this.f.getDeadline());
    }

    private void halfCloseInternal() {
        bqc.checkState(this.j != null, "Not started");
        bqc.checkState(!this.l, "call was cancelled");
        bqc.checkState(!this.m, "call already half-closed");
        this.m = true;
        this.j.halfClose();
    }

    private static boolean isFirstMin(@i1b ii3 ii3Var, @i1b ii3 ii3Var2) {
        if (ii3Var == null) {
            return false;
        }
        if (ii3Var2 == null) {
            return true;
        }
        return ii3Var.isBefore(ii3Var2);
    }

    private static void logIfContextNarrowedTimeout(ii3 ii3Var, @i1b ii3 ii3Var2, @i1b ii3 ii3Var3) {
        Logger logger = t;
        if (logger.isLoggable(Level.FINE) && ii3Var != null && ii3Var.equals(ii3Var2)) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jMax = Math.max(0L, ii3Var.timeRemaining(timeUnit));
            Locale locale = Locale.US;
            StringBuilder sb = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jMax)));
            if (ii3Var3 == null) {
                sb.append(" Explicit call timeout was not set.");
            } else {
                sb.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(ii3Var3.timeRemaining(timeUnit))));
            }
            logger.fine(sb.toString());
        }
    }

    @nkh
    public static void m(bda bdaVar, gk3 gk3Var, mo2 mo2Var, boolean z) {
        bdaVar.discardAll(b07.i);
        bda.i<String> iVar = b07.e;
        bdaVar.discardAll(iVar);
        if (mo2Var != l42.b.a) {
            bdaVar.put(iVar, mo2Var.getMessageEncoding());
        }
        bda.i<byte[]> iVar2 = b07.f;
        bdaVar.discardAll(iVar2);
        byte[] rawAdvertisedMessageEncodings = tx7.getRawAdvertisedMessageEncodings(gk3Var);
        if (rawAdvertisedMessageEncodings.length != 0) {
            bdaVar.put(iVar2, rawAdvertisedMessageEncodings);
        }
        bdaVar.discardAll(b07.g);
        bda.i<byte[]> iVar3 = b07.h;
        bdaVar.discardAll(iVar3);
        if (z) {
            bdaVar.put(iVar3, u);
        }
    }

    @i1b
    private static ii3 min(@i1b ii3 ii3Var, @i1b ii3 ii3Var2) {
        if (ii3Var == null) {
            return ii3Var2;
        }
        return ii3Var2 == null ? ii3Var : ii3Var.minimum(ii3Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeContextListenerAndCancelDeadlineFuture() {
        this.f.removeListener(this.o);
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    private void sendMessageInternal(ReqT reqt) {
        bqc.checkState(this.j != null, "Not started");
        bqc.checkState(!this.l, "call was cancelled");
        bqc.checkState(!this.m, "call was half-closed");
        try {
            d22 d22Var = this.j;
            if (d22Var instanceof bqd) {
                ((bqd) d22Var).P(reqt);
            } else {
                d22Var.writeMessage(this.a.streamRequest(reqt));
            }
            if (this.h) {
                return;
            }
            this.j.flush();
        } catch (Error e2) {
            this.j.cancel(fhf.f.withDescription("Client sendMessage() failed with Error"));
            throw e2;
        } catch (RuntimeException e3) {
            this.j.cancel(fhf.f.withCause(e3).withDescription("Failed to stream message"));
        }
    }

    private ScheduledFuture<?> startDeadlineTimer(ii3 ii3Var) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jTimeRemaining = ii3Var.timeRemaining(timeUnit);
        return this.p.schedule(new x49(new g(jTimeRemaining)), jTimeRemaining, timeUnit);
    }

    private void startInternal(l02.a<RespT> aVar, bda bdaVar) {
        mo2 mo2VarLookupCompressor;
        bqc.checkState(this.j == null, "Already started");
        bqc.checkState(!this.l, "call was cancelled");
        bqc.checkNotNull(aVar, "observer");
        bqc.checkNotNull(bdaVar, "headers");
        if (this.f.isCancelled()) {
            this.j = uya.a;
            this.c.execute(new b(aVar));
            return;
        }
        applyMethodConfig();
        String compressor = this.i.getCompressor();
        if (compressor != null) {
            mo2VarLookupCompressor = this.s.lookupCompressor(compressor);
            if (mo2VarLookupCompressor == null) {
                this.j = uya.a;
                this.c.execute(new c(aVar, compressor));
                return;
            }
        } else {
            mo2VarLookupCompressor = l42.b.a;
        }
        m(bdaVar, this.r, mo2VarLookupCompressor, this.q);
        ii3 ii3VarEffectiveDeadline = effectiveDeadline();
        if (ii3VarEffectiveDeadline == null || !ii3VarEffectiveDeadline.isExpired()) {
            logIfContextNarrowedTimeout(ii3VarEffectiveDeadline, this.f.getDeadline(), this.i.getDeadline());
            this.j = this.n.newStream(this.a, this.i, bdaVar, this.f);
        } else {
            f22[] clientStreamTracers = b07.getClientStreamTracers(this.i, bdaVar, 0, false);
            String str = isFirstMin(this.i.getDeadline(), this.f.getDeadline()) ? "CallOptions" : "Context";
            Long l = (Long) this.i.getOption(f22.a);
            double dTimeRemaining = ii3VarEffectiveDeadline.timeRemaining(TimeUnit.NANOSECONDS);
            double d2 = v;
            this.j = new fe5(fhf.i.withDescription(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(dTimeRemaining / d2), Double.valueOf(l == null ? 0.0d : l.longValue() / d2))), clientStreamTracers);
        }
        if (this.d) {
            this.j.optimizeForDirectExecutor();
        }
        if (this.i.getAuthority() != null) {
            this.j.setAuthority(this.i.getAuthority());
        }
        if (this.i.getMaxInboundMessageSize() != null) {
            this.j.setMaxInboundMessageSize(this.i.getMaxInboundMessageSize().intValue());
        }
        if (this.i.getMaxOutboundMessageSize() != null) {
            this.j.setMaxOutboundMessageSize(this.i.getMaxOutboundMessageSize().intValue());
        }
        if (ii3VarEffectiveDeadline != null) {
            this.j.setDeadline(ii3VarEffectiveDeadline);
        }
        this.j.setCompressor(mo2VarLookupCompressor);
        boolean z = this.q;
        if (z) {
            this.j.setFullStreamDecompression(z);
        }
        this.j.setDecompressorRegistry(this.r);
        this.e.reportCallStarted();
        this.j.start(new d(aVar));
        this.f.addListener(this.o, sia.directExecutor());
        if (ii3VarEffectiveDeadline != null && !ii3VarEffectiveDeadline.equals(this.f.getDeadline()) && this.p != null) {
            this.g = startDeadlineTimer(ii3VarEffectiveDeadline);
        }
        if (this.k) {
            removeContextListenerAndCancelDeadlineFuture();
        }
    }

    @Override // defpackage.l02
    public void cancel(@i1b String str, @i1b Throwable th) {
        oyf oyfVarTraceTask = u6c.traceTask("ClientCall.cancel");
        try {
            u6c.attachTag(this.b);
            cancelInternal(str, th);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th2) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // defpackage.l02
    public cc0 getAttributes() {
        d22 d22Var = this.j;
        return d22Var != null ? d22Var.getAttributes() : cc0.c;
    }

    @Override // defpackage.l02
    public void halfClose() {
        oyf oyfVarTraceTask = u6c.traceTask("ClientCall.halfClose");
        try {
            u6c.attachTag(this.b);
            halfCloseInternal();
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.l02
    public boolean isReady() {
        if (this.m) {
            return false;
        }
        return this.j.isReady();
    }

    public m02<ReqT, RespT> n(no2 no2Var) {
        this.s = no2Var;
        return this;
    }

    public m02<ReqT, RespT> o(gk3 gk3Var) {
        this.r = gk3Var;
        return this;
    }

    public m02<ReqT, RespT> p(boolean z) {
        this.q = z;
        return this;
    }

    @Override // defpackage.l02
    public void request(int i) {
        oyf oyfVarTraceTask = u6c.traceTask("ClientCall.request");
        try {
            u6c.attachTag(this.b);
            bqc.checkState(this.j != null, "Not started");
            bqc.checkArgument(i >= 0, "Number requested must be non-negative");
            this.j.request(i);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.l02
    public void sendMessage(ReqT reqt) {
        oyf oyfVarTraceTask = u6c.traceTask("ClientCall.sendMessage");
        try {
            u6c.attachTag(this.b);
            sendMessageInternal(reqt);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.l02
    public void setMessageCompression(boolean z) {
        bqc.checkState(this.j != null, "Not started");
        this.j.setMessageCompression(z);
    }

    @Override // defpackage.l02
    public void start(l02.a<RespT> aVar, bda bdaVar) {
        oyf oyfVarTraceTask = u6c.traceTask("ClientCall.start");
        try {
            u6c.attachTag(this.b);
            startInternal(aVar, bdaVar);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String toString() {
        return tia.toStringHelper(this).add(FirebaseAnalytics.d.v, this.a).toString();
    }
}
