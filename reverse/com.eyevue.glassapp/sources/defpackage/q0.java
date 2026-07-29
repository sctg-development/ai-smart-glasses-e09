package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q0 extends g5 implements d22, fca.d {
    public static final Logger g = Logger.getLogger(q0.class.getName());
    public final brg a;
    public final lj6 b;
    public boolean c;
    public boolean d;
    public bda e;
    public volatile boolean f;

    public class a implements lj6 {
        public bda a;
        public boolean b;
        public final chf c;
        public byte[] d;

        public a(bda bdaVar, chf chfVar) {
            this.a = (bda) bqc.checkNotNull(bdaVar, "headers");
            this.c = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        }

        @Override // defpackage.lj6
        public void close() {
            this.b = true;
            bqc.checkState(this.d != null, "Lack of request message. GET request is only supported for unary requests");
            q0.this.e().writeHeaders(this.a, this.d);
            this.d = null;
            this.a = null;
        }

        @Override // defpackage.lj6
        public void dispose() {
            this.b = true;
            this.d = null;
            this.a = null;
        }

        @Override // defpackage.lj6
        public void flush() {
        }

        @Override // defpackage.lj6
        public boolean isClosed() {
            return this.b;
        }

        @Override // defpackage.lj6
        public lj6 setCompressor(mo2 mo2Var) {
            return this;
        }

        @Override // defpackage.lj6
        public void setMaxOutboundMessageSize(int i) {
        }

        @Override // defpackage.lj6
        public lj6 setMessageCompression(boolean z) {
            return this;
        }

        @Override // defpackage.lj6
        public void writePayload(InputStream inputStream) {
            bqc.checkState(this.d == null, "writePayload should not be called multiple times");
            try {
                this.d = si1.toByteArray(inputStream);
                this.c.outboundMessage(0);
                chf chfVar = this.c;
                byte[] bArr = this.d;
                chfVar.outboundMessageSent(0, bArr.length, bArr.length);
                this.c.outboundUncompressedSize(this.d.length);
                this.c.outboundWireSize(this.d.length);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public interface b {
        void cancel(fhf fhfVar);

        void writeFrame(@i1b vyh vyhVar, boolean z, boolean z2, int i);

        void writeHeaders(bda bdaVar, @i1b byte[] bArr);
    }

    public static abstract class c extends g5.a {
        public final chf j;
        public boolean k;
        public e22 l;
        public boolean m;
        public gk3 n;
        public boolean o;
        public Runnable p;
        public volatile boolean q;
        public boolean r;
        public boolean s;

        public class a implements Runnable {
            public final /* synthetic */ fhf a;
            public final /* synthetic */ e22.a b;
            public final /* synthetic */ bda c;

            public a(fhf fhfVar, e22.a aVar, bda bdaVar) {
                this.a = fhfVar;
                this.b = aVar;
                this.c = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.closeListener(this.a, this.b, this.c);
            }
        }

        public c(int i, chf chfVar, brg brgVar) {
            super(i, chfVar, brgVar);
            this.n = gk3.getDefaultInstance();
            this.o = false;
            this.j = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void closeListener(fhf fhfVar, e22.a aVar, bda bdaVar) {
            if (this.k) {
                return;
            }
            this.k = true;
            this.j.streamClosed(fhfVar);
            if (g() != null) {
                g().reportStreamClosed(fhfVar.isOk());
            }
            h().closed(fhfVar, aVar, bdaVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDecompressorRegistry(gk3 gk3Var) {
            bqc.checkState(this.l == null, "Already called start");
            this.n = (gk3) bqc.checkNotNull(gk3Var, "decompressorRegistry");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFullStreamDecompression(boolean z) {
            this.m = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setOutboundClosed() {
            this.q = true;
        }

        public void deframerClosed(boolean z) {
            bqc.checkState(this.r, "status should have been reported on deframer closed");
            this.o = true;
            if (this.s && z) {
                transportReportStatus(fhf.s.withDescription("Encountered end-of-stream mid-frame"), true, new bda());
            }
            Runnable runnable = this.p;
            if (runnable != null) {
                runnable.run();
                this.p = null;
            }
        }

        public void r(z8d z8dVar) throws Throwable {
            bqc.checkNotNull(z8dVar, svg.a.L);
            boolean z = true;
            try {
                if (this.r) {
                    q0.g.log(Level.INFO, "Received data on closed stream");
                    z8dVar.close();
                    return;
                } else {
                    try {
                        f(z8dVar);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (z) {
                z8dVar.close();
            }
            throw th;
        }

        public void s(bda bdaVar) {
            boolean z = true;
            bqc.checkState(!this.r, "Received headers on closed stream");
            this.j.clientInboundHeaders();
            String str = (String) bdaVar.get(b07.g);
            if (!this.m || str == null) {
                z = false;
            } else if (str.equalsIgnoreCase("gzip")) {
                l(new j17());
            } else {
                if (!str.equalsIgnoreCase("identity")) {
                    deframeFailed(fhf.s.withDescription(String.format("Can't find full stream decompressor for %s", str)).asRuntimeException());
                    return;
                }
                z = false;
            }
            String str2 = (String) bdaVar.get(b07.e);
            if (str2 != null) {
                fk3 fk3VarLookupDecompressor = this.n.lookupDecompressor(str2);
                if (fk3VarLookupDecompressor == null) {
                    deframeFailed(fhf.s.withDescription(String.format("Can't find decompressor for %s", str2)).asRuntimeException());
                    return;
                } else if (fk3VarLookupDecompressor != l42.b.a) {
                    if (z) {
                        deframeFailed(fhf.s.withDescription("Full stream and gRPC message encoding cannot both be set").asRuntimeException());
                        return;
                    }
                    k(fk3VarLookupDecompressor);
                }
            }
            h().headersRead(bdaVar);
        }

        @nkh
        public final void setListener(e22 e22Var) {
            bqc.checkState(this.l == null, "Already called setListener");
            this.l = (e22) bqc.checkNotNull(e22Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public void t(bda bdaVar, fhf fhfVar) {
            bqc.checkNotNull(fhfVar, "status");
            bqc.checkNotNull(bdaVar, b07.q);
            if (this.r) {
                q0.g.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{fhfVar, bdaVar});
            } else {
                this.j.clientInboundTrailers(bdaVar);
                transportReportStatus(fhfVar, false, bdaVar);
            }
        }

        public final void transportReportStatus(fhf fhfVar, boolean z, bda bdaVar) {
            transportReportStatus(fhfVar, e22.a.PROCESSED, z, bdaVar);
        }

        public final boolean u() {
            return this.q;
        }

        @Override // g5.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public final e22 h() {
            return this.l;
        }

        public final void transportReportStatus(fhf fhfVar, e22.a aVar, boolean z, bda bdaVar) {
            bqc.checkNotNull(fhfVar, "status");
            bqc.checkNotNull(bdaVar, b07.q);
            if (!this.r || z) {
                this.r = true;
                this.s = fhfVar.isOk();
                i();
                if (this.o) {
                    this.p = null;
                    closeListener(fhfVar, aVar, bdaVar);
                } else {
                    this.p = new a(fhfVar, aVar, bdaVar);
                    e(z);
                }
            }
        }
    }

    public q0(wyh wyhVar, chf chfVar, brg brgVar, bda bdaVar, bm1 bm1Var, boolean z) {
        bqc.checkNotNull(bdaVar, "headers");
        this.a = (brg) bqc.checkNotNull(brgVar, "transportTracer");
        this.c = b07.shouldBeCountedForInUse(bm1Var);
        this.d = z;
        if (z) {
            this.b = new a(bdaVar, chfVar);
        } else {
            this.b = new fca(this, wyhVar, chfVar);
            this.e = bdaVar;
        }
    }

    @Override // defpackage.d22
    public final void appendTimeoutInsight(fs7 fs7Var) {
        fs7Var.appendKeyValue("remote_addr", getAttributes().get(pz6.a));
    }

    @Override // defpackage.g5
    public final lj6 b() {
        return this.b;
    }

    @Override // defpackage.d22
    public final void cancel(fhf fhfVar) {
        bqc.checkArgument(!fhfVar.isOk(), "Should not cancel with OK status");
        this.f = true;
        e().cancel(fhfVar);
    }

    @Override // fca.d
    public final void deliverFrame(vyh vyhVar, boolean z, boolean z2, int i) {
        bqc.checkArgument(vyhVar != null || z, "null frame before EOS");
        e().writeFrame(vyhVar, z, z2, i);
    }

    public abstract b e();

    public brg g() {
        return this.a;
    }

    @Override // defpackage.g5
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract c d();

    @Override // defpackage.d22
    public final void halfClose() {
        if (d().u()) {
            return;
        }
        d().setOutboundClosed();
        a();
    }

    @Override // defpackage.g5, defpackage.fif
    public final boolean isReady() {
        return super.isReady() && !this.f;
    }

    @Override // defpackage.d22
    public void setDeadline(ii3 ii3Var) {
        bda bdaVar = this.e;
        bda.i<Long> iVar = b07.d;
        bdaVar.discardAll(iVar);
        this.e.put(iVar, Long.valueOf(Math.max(0L, ii3Var.timeRemaining(TimeUnit.NANOSECONDS))));
    }

    @Override // defpackage.d22
    public final void setDecompressorRegistry(gk3 gk3Var) {
        d().setDecompressorRegistry(gk3Var);
    }

    @Override // defpackage.d22
    public final void setFullStreamDecompression(boolean z) {
        d().setFullStreamDecompression(z);
    }

    @Override // defpackage.d22
    public void setMaxInboundMessageSize(int i) {
        d().m(i);
    }

    @Override // defpackage.d22
    public void setMaxOutboundMessageSize(int i) {
        this.b.setMaxOutboundMessageSize(i);
    }

    public final boolean shouldBeCountedForInUse() {
        return this.c;
    }

    @Override // defpackage.d22
    public final void start(e22 e22Var) {
        d().setListener(e22Var);
        if (this.d) {
            return;
        }
        e().writeHeaders(this.e, null);
        this.e = null;
    }
}
