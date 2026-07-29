package defpackage;

import androidx.core.app.NotificationCompat;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class qjb extends p4 {
    public final String f;
    public final b g;
    public final a h;
    public final brg i;
    public final cc0 j;

    public class a implements p4.a {
        public a() {
        }

        @Override // p4.a
        public void cancel(fhf fhfVar) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpServerStream$Sink.cancel");
            try {
                synchronized (qjb.this.g.u) {
                    try {
                        qjb.this.g.cancel(rw4.CANCEL, fhfVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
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

        @Override // p4.a
        public void writeFrame(vyh vyhVar, boolean z, int i) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpServerStream$Sink.writeFrame");
            try {
                Buffer bufferA = ((dkb) vyhVar).a();
                int size = (int) bufferA.size();
                if (size > 0) {
                    qjb.this.c(size);
                }
                synchronized (qjb.this.g.u) {
                    qjb.this.g.sendBuffer(bufferA, z);
                    qjb.this.i.reportMessageSent(i);
                }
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

        @Override // p4.a
        public void writeHeaders(bda bdaVar, boolean z) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpServerStream$Sink.writeHeaders");
            try {
                List<w57> listCreateResponseHeaders = b67.createResponseHeaders(bdaVar);
                synchronized (qjb.this.g.u) {
                    try {
                        qjb.this.g.sendHeaders(listCreateResponseHeaders);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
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

        @Override // p4.a
        public void writeTrailers(bda bdaVar, boolean z, fhf fhfVar) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpServerStream$Sink.writeTrailers");
            try {
                List<w57> listCreateResponseTrailers = b67.createResponseTrailers(bdaVar, z);
                synchronized (qjb.this.g.u) {
                    try {
                        qjb.this.g.sendTrailers(listCreateResponseTrailers);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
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
    }

    public static class b extends p4.b implements qrb.b, yjb.f {

        @i07("lock")
        public boolean A;
        public final rwf B;
        public final qrb.c C;

        @i07("lock")
        public final yjb r;
        public final int s;
        public final int t;
        public final Object u;

        @i07("lock")
        public boolean v;

        @i07("lock")
        public int w;

        @i07("lock")
        public int x;

        @i07("lock")
        public final zy4 y;

        @i07("lock")
        public final qrb z;

        public b(yjb yjbVar, int i, int i2, chf chfVar, Object obj, zy4 zy4Var, qrb qrbVar, int i3, brg brgVar, String str) {
            super(i2, chfVar, brgVar);
            this.v = false;
            this.r = (yjb) bqc.checkNotNull(yjbVar, NotificationCompat.CATEGORY_TRANSPORT);
            this.s = i;
            this.u = bqc.checkNotNull(obj, "lock");
            this.y = zy4Var;
            this.z = qrbVar;
            this.w = i3;
            this.x = i3;
            this.t = i3;
            this.B = u6c.createTag(str);
            this.C = qrbVar.createState(this, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void cancel(rw4 rw4Var, fhf fhfVar) {
            if (this.v) {
                return;
            }
            this.v = true;
            this.y.rstStream(this.s, rw4Var);
            transportReportStatus(fhfVar);
            this.r.S(this.s, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void sendBuffer(Buffer buffer, boolean z) {
            if (this.v) {
                return;
            }
            this.z.data(false, this.C, buffer, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void sendHeaders(List<w57> list) {
            this.y.synReply(false, this.s, list);
            this.y.flush();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void sendTrailers(final List<w57> list) {
            this.z.notifyWhenNoPendingData(this.C, new Runnable() { // from class: rjb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$sendTrailers$0(list);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: sendTrailersAfterFlowControlled, reason: merged with bridge method [inline-methods] */
        public void lambda$sendTrailers$0(List<w57> list) {
            synchronized (this.u) {
                try {
                    this.y.synReply(true, this.s, list);
                    if (!this.A) {
                        this.y.rstStream(this.s, rw4.NO_ERROR);
                    }
                    this.r.S(this.s, true);
                    complete();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // cca.b
        @i07("lock")
        public void bytesRead(int i) {
            int i2 = this.x - i;
            this.x = i2;
            float f = i2;
            int i3 = this.t;
            if (f <= i3 * 0.5f) {
                int i4 = i3 - i2;
                this.w += i4;
                this.x = i2 + i4;
                this.y.windowUpdate(this.s, i4);
                this.y.flush();
            }
        }

        @Override // cca.b
        @i07("lock")
        public void deframeFailed(Throwable th) {
            cancel(rw4.INTERNAL_ERROR, fhf.fromThrowable(th));
        }

        @Override // yjb.f
        public qrb.c getOutboundFlowState() {
            return this.C;
        }

        @Override // yjb.f
        public boolean hasReceivedEndOfStream() {
            boolean z;
            synchronized (this.u) {
                z = this.A;
            }
            return z;
        }

        @Override // yjb.f
        public void inboundDataReceived(Buffer buffer, int i, int i2, boolean z) {
            synchronized (this.u) {
                try {
                    u6c.event("OkHttpServerTransport$FrameHandler.data", this.B);
                    if (z) {
                        this.A = true;
                    }
                    this.w -= i + i2;
                    this.x -= i2;
                    super.inboundDataReceived(new ijb(buffer), z);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // yjb.f
        public void inboundRstReceived(fhf fhfVar) {
            u6c.event("OkHttpServerTransport$FrameHandler.rstStream", this.B);
            transportReportStatus(fhfVar);
        }

        @Override // yjb.f
        public int inboundWindowAvailable() {
            int i;
            synchronized (this.u) {
                i = this.w;
            }
            return i;
        }

        @Override // j40.d
        @i07("lock")
        public void runOnTransportThread(Runnable runnable) {
            synchronized (this.u) {
                runnable.run();
            }
        }
    }

    public qjb(b bVar, cc0 cc0Var, String str, chf chfVar, brg brgVar) {
        super(new ekb(), chfVar);
        this.h = new a();
        this.g = (b) bqc.checkNotNull(bVar, androidx.media3.exoplayer.offline.a.n);
        this.j = (cc0) bqc.checkNotNull(cc0Var, "transportAttrs");
        this.f = str;
        this.i = (brg) bqc.checkNotNull(brgVar, "transportTracer");
    }

    @Override // defpackage.p4, defpackage.vke
    public cc0 getAttributes() {
        return this.j;
    }

    @Override // defpackage.p4, defpackage.vke
    public String getAuthority() {
        return this.f;
    }

    @Override // defpackage.p4
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a e() {
        return this.h;
    }

    @Override // defpackage.p4
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b d() {
        return this.g;
    }

    @Override // defpackage.vke
    public int streamId() {
        return this.g.s;
    }
}
