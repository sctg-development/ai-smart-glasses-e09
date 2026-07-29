package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p4 extends g5 implements vke, fca.d {
    public static final /* synthetic */ boolean e = false;
    public final fca a;
    public final chf b;
    public boolean c;
    public boolean d;

    public interface a {
        void cancel(fhf fhfVar);

        void writeFrame(vyh vyhVar, boolean z, int i);

        void writeHeaders(bda bdaVar, boolean z);

        void writeTrailers(bda bdaVar, boolean z, fhf fhfVar);
    }

    public static abstract class b extends g5.a {
        public boolean j;
        public wke k;
        public final chf l;
        public boolean m;
        public boolean n;
        public boolean o;
        public Runnable p;

        @i1b
        public fhf q;

        public class a implements Runnable {
            public final /* synthetic */ fhf a;

            public a(fhf fhfVar) {
                this.a = fhfVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.closeListener(this.a);
            }
        }

        /* JADX INFO: renamed from: p4$b$b, reason: collision with other inner class name */
        public class RunnableC0590b implements Runnable {
            public RunnableC0590b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.closeListener(fhf.e);
            }
        }

        public b(int i, chf chfVar, brg brgVar) {
            super(i, chfVar, (brg) bqc.checkNotNull(brgVar, "transportTracer"));
            this.m = false;
            this.n = false;
            this.o = false;
            this.l = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void closeListener(fhf fhfVar) {
            bqc.checkState((fhfVar.isOk() && this.q == null) ? false : true);
            if (this.j) {
                return;
            }
            if (fhfVar.isOk()) {
                this.l.streamClosed(this.q);
                g().reportStreamClosed(this.q.isOk());
            } else {
                this.l.streamClosed(fhfVar);
                g().reportStreamClosed(false);
            }
            this.j = true;
            i();
            h().closed(fhfVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClosedStatus(fhf fhfVar) {
            bqc.checkState(this.q == null, "closedStatus can only be set once");
            this.q = fhfVar;
        }

        public void complete() {
            if (this.n) {
                this.p = null;
                closeListener(fhf.e);
            } else {
                this.p = new RunnableC0590b();
                this.o = true;
                e(true);
            }
        }

        @Override // cca.b
        public void deframerClosed(boolean z) {
            this.n = true;
            if (this.m && !this.o) {
                if (z) {
                    deframeFailed(fhf.s.withDescription("Encountered end-of-stream mid-frame").asRuntimeException());
                    this.p = null;
                    return;
                }
                this.k.halfClosed();
            }
            Runnable runnable = this.p;
            if (runnable != null) {
                runnable.run();
                this.p = null;
            }
        }

        public void inboundDataReceived(z8d z8dVar, boolean z) {
            bqc.checkState(!this.m, "Past end of stream");
            f(z8dVar);
            if (z) {
                this.m = true;
                e(false);
            }
        }

        @Override // g5.a
        public final void onStreamAllocated() {
            super.onStreamAllocated();
            g().reportRemoteStreamStarted();
        }

        @Override // g5.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public wke h() {
            return this.k;
        }

        public final void setListener(wke wkeVar) {
            bqc.checkState(this.k == null, "setListener should be called only once");
            this.k = (wke) bqc.checkNotNull(wkeVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public final void transportReportStatus(fhf fhfVar) {
            bqc.checkArgument(!fhfVar.isOk(), "status must not be OK");
            if (this.n) {
                this.p = null;
                closeListener(fhfVar);
            } else {
                this.p = new a(fhfVar);
                this.o = true;
                e(true);
            }
        }
    }

    public p4(wyh wyhVar, chf chfVar) {
        this.b = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        this.a = new fca(this, wyhVar, chfVar);
    }

    private void addStatusToTrailers(bda bdaVar, fhf fhfVar) {
        bda.i<fhf> iVar = az7.b;
        bdaVar.discardAll(iVar);
        bda.i<String> iVar2 = az7.a;
        bdaVar.discardAll(iVar2);
        bdaVar.put(iVar, fhfVar);
        if (fhfVar.getDescription() != null) {
            bdaVar.put(iVar2, fhfVar.getDescription());
        }
    }

    @Override // defpackage.vke
    public final void cancel(fhf fhfVar) {
        e().cancel(fhfVar);
    }

    @Override // defpackage.vke
    public final void close(fhf fhfVar, bda bdaVar) {
        bqc.checkNotNull(fhfVar, "status");
        bqc.checkNotNull(bdaVar, b07.q);
        if (this.c) {
            return;
        }
        this.c = true;
        a();
        addStatusToTrailers(bdaVar, fhfVar);
        d().setClosedStatus(fhfVar);
        e().writeTrailers(bdaVar, this.d, fhfVar);
    }

    @Override // fca.d
    public final void deliverFrame(vyh vyhVar, boolean z, boolean z2, int i) {
        if (vyhVar == null) {
            return;
        }
        if (z) {
            z2 = false;
        }
        e().writeFrame(vyhVar, z2, i);
    }

    public abstract a e();

    @Override // defpackage.g5
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final fca b() {
        return this.a;
    }

    @Override // defpackage.g5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract b d();

    @Override // defpackage.vke
    public cc0 getAttributes() {
        return cc0.c;
    }

    @Override // defpackage.vke
    public String getAuthority() {
        return null;
    }

    @Override // defpackage.g5, defpackage.fif
    public final boolean isReady() {
        return super.isReady();
    }

    @Override // defpackage.vke
    public final void setDecompressor(fk3 fk3Var) {
        d().k((fk3) bqc.checkNotNull(fk3Var, "decompressor"));
    }

    @Override // defpackage.vke
    public final void setListener(wke wkeVar) {
        d().setListener(wkeVar);
    }

    @Override // defpackage.vke
    public chf statsTraceContext() {
        return this.b;
    }

    @Override // defpackage.vke
    public final void writeHeaders(bda bdaVar, boolean z) {
        bqc.checkNotNull(bdaVar, "headers");
        this.d = true;
        e().writeHeaders(bdaVar, z);
    }
}
