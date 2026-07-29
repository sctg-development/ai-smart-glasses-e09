package defpackage;

import java.io.EOFException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class ejb extends q0 {
    public static final Buffer p = new Buffer();
    public static final int q = -1;
    public final hea<?, ?> h;
    public final String i;
    public final chf j;
    public String k;
    public final b l;
    public final a m;
    public final cc0 n;
    public boolean o;

    public class a implements q0.b {
        public a() {
        }

        @Override // q0.b
        public void cancel(fhf fhfVar) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpClientStream$Sink.cancel");
            try {
                synchronized (ejb.this.l.A) {
                    try {
                        ejb.this.l.cancel(fhfVar, true, null);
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

        /* JADX WARN: Bottom block not found for handler: all -> 0x000d */
        @Override // q0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void writeFrame(defpackage.vyh r4, boolean r5, boolean r6, int r7) {
            /*
                r3 = this;
                java.lang.String r0 = "OkHttpClientStream$Sink.writeFrame"
                oyf r0 = defpackage.u6c.traceTask(r0)
                if (r4 != 0) goto Lf
                okio.Buffer r4 = defpackage.ejb.r()     // Catch: java.lang.Throwable -> Ld
                goto L21
            Ld:
                r4 = move-exception
                goto L48
            Lf:
                dkb r4 = (defpackage.dkb) r4     // Catch: java.lang.Throwable -> Ld
                okio.Buffer r4 = r4.a()     // Catch: java.lang.Throwable -> Ld
                long r1 = r4.size()     // Catch: java.lang.Throwable -> Ld
                int r1 = (int) r1     // Catch: java.lang.Throwable -> Ld
                if (r1 <= 0) goto L21
                ejb r2 = defpackage.ejb.this     // Catch: java.lang.Throwable -> Ld
                defpackage.ejb.s(r2, r1)     // Catch: java.lang.Throwable -> Ld
            L21:
                ejb r1 = defpackage.ejb.this     // Catch: java.lang.Throwable -> Ld
                ejb$b r1 = defpackage.ejb.q(r1)     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r1 = ejb.b.A(r1)     // Catch: java.lang.Throwable -> Ld
                monitor-enter(r1)     // Catch: java.lang.Throwable -> Ld
                ejb r2 = defpackage.ejb.this     // Catch: java.lang.Throwable -> L45
                ejb$b r2 = defpackage.ejb.q(r2)     // Catch: java.lang.Throwable -> L45
                ejb.b.C(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L45
                ejb r4 = defpackage.ejb.this     // Catch: java.lang.Throwable -> L45
                brg r4 = defpackage.ejb.t(r4)     // Catch: java.lang.Throwable -> L45
                r4.reportMessageSent(r7)     // Catch: java.lang.Throwable -> L45
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L44
                r0.close()
            L44:
                return
            L45:
                r4 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L45
                throw r4     // Catch: java.lang.Throwable -> Ld
            L48:
                if (r0 == 0) goto L52
                r0.close()     // Catch: java.lang.Throwable -> L4e
                goto L52
            L4e:
                r5 = move-exception
                r4.addSuppressed(r5)
            L52:
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ejb.a.writeFrame(vyh, boolean, boolean, int):void");
        }

        @Override // q0.b
        public void writeHeaders(bda bdaVar, byte[] bArr) {
            oyf oyfVarTraceTask = u6c.traceTask("OkHttpClientStream$Sink.writeHeaders");
            try {
                String str = rc4.b + ejb.this.h.getFullMethodName();
                if (bArr != null) {
                    ejb.this.o = true;
                    str = str + "?" + dp0.base64().encode(bArr);
                }
                synchronized (ejb.this.l.A) {
                    try {
                        ejb.this.l.streamReady(bdaVar, str);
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

    public class b extends da7 implements qrb.b {
        public final Object A;

        @i07("lock")
        public List<w57> B;

        @i07("lock")
        public Buffer C;
        public boolean D;
        public boolean E;

        @i07("lock")
        public boolean F;

        @i07("lock")
        public int G;

        @i07("lock")
        public int H;

        @i07("lock")
        public final zy4 I;

        @i07("lock")
        public final qrb J;

        @i07("lock")
        public final fjb K;

        @i07("lock")
        public boolean L;
        public final rwf M;

        @i07("lock")
        public qrb.c N;
        public int O;
        public final int z;

        public b(int i, chf chfVar, Object obj, zy4 zy4Var, qrb qrbVar, fjb fjbVar, int i2, String str) {
            super(i, chfVar, ejb.this.g());
            this.C = new Buffer();
            this.D = false;
            this.E = false;
            this.F = false;
            this.L = true;
            this.O = -1;
            this.A = bqc.checkNotNull(obj, "lock");
            this.I = zy4Var;
            this.J = qrbVar;
            this.K = fjbVar;
            this.G = i2;
            this.H = i2;
            this.z = i2;
            this.M = u6c.createTag(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void cancel(fhf fhfVar, boolean z, bda bdaVar) throws EOFException {
            if (this.F) {
                return;
            }
            this.F = true;
            if (!this.L) {
                this.K.J(E(), fhfVar, e22.a.PROCESSED, z, rw4.CANCEL, bdaVar);
                return;
            }
            this.K.S(ejb.this);
            this.B = null;
            this.C.clear();
            this.L = false;
            if (bdaVar == null) {
                bdaVar = new bda();
            }
            transportReportStatus(fhfVar, true, bdaVar);
        }

        @i07("lock")
        private void onEndOfStream() {
            if (u()) {
                this.K.J(E(), null, e22.a.PROCESSED, false, null, null);
            } else {
                this.K.J(E(), null, e22.a.PROCESSED, false, rw4.CANCEL, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void sendBuffer(Buffer buffer, boolean z, boolean z2) {
            if (this.F) {
                return;
            }
            if (!this.L) {
                bqc.checkState(E() != -1, "streamId should be set");
                this.J.data(z, this.N, buffer, z2);
            } else {
                this.C.write(buffer, (int) buffer.size());
                this.D |= z;
                this.E |= z2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @i07("lock")
        public void streamReady(bda bdaVar, String str) {
            this.B = b67.createRequestHeaders(bdaVar, str, ejb.this.k, ejb.this.i, ejb.this.o, this.K.Q());
            this.K.U(ejb.this);
        }

        public int E() {
            return this.O;
        }

        public rwf F() {
            return this.M;
        }

        @Override // cca.b
        @i07("lock")
        public void bytesRead(int i) {
            int i2 = this.H - i;
            this.H = i2;
            float f = i2;
            int i3 = this.z;
            if (f <= i3 * 0.5f) {
                int i4 = i3 - i2;
                this.G += i4;
                this.H = i2 + i4;
                this.I.windowUpdate(E(), i4);
            }
        }

        @Override // cca.b
        @i07("lock")
        public void deframeFailed(Throwable th) throws EOFException {
            w(fhf.fromThrowable(th), true, new bda());
        }

        @Override // defpackage.da7, q0.c, cca.b
        @i07("lock")
        public void deframerClosed(boolean z) {
            onEndOfStream();
            super.deframerClosed(z);
        }

        public qrb.c getOutboundFlowState() {
            qrb.c cVar;
            synchronized (this.A) {
                cVar = this.N;
            }
            return cVar;
        }

        @Override // g5.a
        @i07("lock")
        public void onStreamAllocated() {
            super.onStreamAllocated();
            g().reportLocalStreamStarted();
        }

        @Override // j40.d
        @i07("lock")
        public void runOnTransportThread(Runnable runnable) {
            synchronized (this.A) {
                runnable.run();
            }
        }

        @i07("lock")
        public void start(int i) {
            bqc.checkState(this.O == -1, "the stream has been started with id %s", i);
            this.O = i;
            this.N = this.J.createState(this, i);
            ejb.this.l.onStreamAllocated();
            if (this.L) {
                this.I.synStream(ejb.this.o, false, this.O, 0, this.B);
                ejb.this.j.clientOutboundHeaders();
                this.B = null;
                if (this.C.size() > 0) {
                    this.J.data(this.D, this.N, this.C, this.E);
                }
                this.L = false;
            }
        }

        @i07("lock")
        public void transportDataReceived(Buffer buffer, boolean z, int i) throws Throwable {
            int size = this.G - (((int) buffer.size()) + i);
            this.G = size;
            this.H -= i;
            if (size >= 0) {
                super.x(new ijb(buffer), z);
            } else {
                this.I.rstStream(E(), rw4.FLOW_CONTROL_ERROR);
                this.K.J(E(), fhf.s.withDescription("Received data size exceeded our receiving window size"), e22.a.PROCESSED, false, null, null);
            }
        }

        @i07("lock")
        public void transportHeadersReceived(List<w57> list, boolean z) {
            if (z) {
                z(k9h.convertTrailers(list));
            } else {
                y(k9h.convertHeaders(list));
            }
        }

        @Override // defpackage.da7
        @i07("lock")
        public void w(fhf fhfVar, boolean z, bda bdaVar) throws EOFException {
            cancel(fhfVar, z, bdaVar);
        }
    }

    public ejb(hea<?, ?> heaVar, bda bdaVar, zy4 zy4Var, fjb fjbVar, qrb qrbVar, Object obj, int i, int i2, String str, String str2, chf chfVar, brg brgVar, bm1 bm1Var, boolean z) {
        super(new ekb(), chfVar, brgVar, bdaVar, bm1Var, z && heaVar.isSafe());
        this.m = new a();
        this.o = false;
        this.j = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        this.h = heaVar;
        this.k = str;
        this.i = str2;
        this.n = fjbVar.getAttributes();
        this.l = new b(i, chfVar, obj, zy4Var, qrbVar, fjbVar, i2, heaVar.getFullMethodName());
    }

    @Override // defpackage.d22
    public cc0 getAttributes() {
        return this.n;
    }

    public hea.d getType() {
        return this.h.getType();
    }

    @Override // defpackage.q0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a e() {
        return this.m;
    }

    @Override // defpackage.d22
    public void setAuthority(String str) {
        this.k = (String) bqc.checkNotNull(str, "authority");
    }

    @Override // defpackage.q0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public b d() {
        return this.l;
    }

    public boolean v() {
        return this.o;
    }
}
