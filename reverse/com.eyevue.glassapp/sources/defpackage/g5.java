package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g5 implements fif {

    public static abstract class a implements i40.h, cca.b {

        @nkh
        public static final int i = 32768;
        public nw3 a;
        public final Object b = new Object();
        public final chf c;
        public final brg d;
        public final cca e;

        @i07("onReadyLock")
        public int f;

        @i07("onReadyLock")
        public boolean g;

        @i07("onReadyLock")
        public boolean h;

        /* JADX INFO: renamed from: g5$a$a, reason: collision with other inner class name */
        public class RunnableC0370a implements Runnable {
            public final /* synthetic */ du8 a;
            public final /* synthetic */ int b;

            public RunnableC0370a(du8 du8Var, int i) {
                this.a = du8Var;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    oyf oyfVarTraceTask = u6c.traceTask("AbstractStream.request");
                    try {
                        u6c.linkIn(this.a);
                        a.this.a.request(this.b);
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
                } catch (Throwable th3) {
                    a.this.deframeFailed(th3);
                }
            }
        }

        public a(int i2, chf chfVar, brg brgVar) {
            this.c = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
            this.d = (brg) bqc.checkNotNull(brgVar, "transportTracer");
            cca ccaVar = new cca(this, l42.b.a, i2, chfVar, brgVar);
            this.e = ccaVar;
            this.a = ccaVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isReady() {
            boolean z;
            synchronized (this.b) {
                try {
                    z = this.g && this.f < 32768 && !this.h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        private void notifyIfReady() {
            boolean zIsReady;
            synchronized (this.b) {
                zIsReady = isReady();
            }
            if (zIsReady) {
                h().onReady();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onSendingBytes(int i2) {
            synchronized (this.b) {
                this.f += i2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestMessagesFromDeframer(int i2) {
            if (!(this.a instanceof w8g)) {
                runOnTransportThread(new RunnableC0370a(u6c.linkOut(), i2));
                return;
            }
            oyf oyfVarTraceTask = u6c.traceTask("AbstractStream.request");
            try {
                this.a.request(i2);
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

        public final void e(boolean z) {
            if (z) {
                this.a.close();
            } else {
                this.a.closeWhenComplete();
            }
        }

        public final void f(z8d z8dVar) {
            try {
                this.a.deframe(z8dVar);
            } catch (Throwable th) {
                deframeFailed(th);
            }
        }

        public brg g() {
            return this.d;
        }

        public final chf getStatsTraceContext() {
            return this.c;
        }

        public abstract pif h();

        public final void i() {
            synchronized (this.b) {
                this.h = true;
            }
        }

        public final void j() {
            this.e.b(this);
            this.a = this.e;
        }

        public final void k(fk3 fk3Var) {
            this.a.setDecompressor(fk3Var);
        }

        public void l(j17 j17Var) {
            this.e.setFullStreamDecompressor(j17Var);
            this.a = new i40(this, this, this.e);
        }

        public final void m(int i2) {
            this.a.setMaxInboundMessageSize(i2);
        }

        @Override // cca.b
        public void messagesAvailable(pif.a aVar) {
            h().messagesAvailable(aVar);
        }

        public final void onSentBytes(int i2) {
            boolean z;
            synchronized (this.b) {
                bqc.checkState(this.g, "onStreamAllocated was not called, but it seems the stream is active");
                int i3 = this.f;
                z = false;
                boolean z2 = i3 < 32768;
                int i4 = i3 - i2;
                this.f = i4;
                boolean z3 = i4 < 32768;
                if (!z2 && z3) {
                    z = true;
                }
            }
            if (z) {
                notifyIfReady();
            }
        }

        public void onStreamAllocated() {
            bqc.checkState(h() != null);
            synchronized (this.b) {
                bqc.checkState(!this.g, "Already allocated");
                this.g = true;
            }
            notifyIfReady();
        }

        @nkh
        public final void requestMessagesFromDeframerForTesting(int i2) {
            requestMessagesFromDeframer(i2);
        }
    }

    public final void a() {
        b().close();
    }

    public abstract lj6 b();

    public final void c(int i) {
        d().onSendingBytes(i);
    }

    public abstract a d();

    @Override // defpackage.fif
    public final void flush() {
        if (b().isClosed()) {
            return;
        }
        b().flush();
    }

    @Override // defpackage.fif
    public boolean isReady() {
        return d().isReady();
    }

    @Override // defpackage.fif
    public void optimizeForDirectExecutor() {
        d().j();
    }

    @Override // defpackage.fif
    public final void request(int i) {
        d().requestMessagesFromDeframer(i);
    }

    @Override // defpackage.fif
    public final void setCompressor(mo2 mo2Var) {
        b().setCompressor((mo2) bqc.checkNotNull(mo2Var, "compressor"));
    }

    @Override // defpackage.fif
    public final void setMessageCompression(boolean z) {
        b().setMessageCompression(z);
    }

    @Override // defpackage.fif
    public final void writeMessage(InputStream inputStream) {
        bqc.checkNotNull(inputStream, ax4.h);
        try {
            if (!b().isClosed()) {
                b().writePayload(inputStream);
            }
        } finally {
            b07.closeQuietly(inputStream);
        }
    }
}
