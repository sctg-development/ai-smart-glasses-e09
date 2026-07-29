package defpackage;

import java.io.IOException;
import java.net.Socket;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes6.dex */
public final class ga0 implements Sink {

    @i1b
    public Sink F;

    @i1b
    public Socket H;
    public boolean L;
    public int M;

    @i07("lock")
    public int N;
    public final vje c;
    public final zy4.a d;
    public final int e;
    public final Object a = new Object();
    public final Buffer b = new Buffer();

    @i07("lock")
    public boolean f = false;

    @i07("lock")
    public boolean m = false;
    public boolean C = false;

    public class a extends e {
        public final du8 b;

        public a() {
            super(ga0.this, null);
            this.b = u6c.linkOut();
        }

        @Override // ga0.e
        public void doRun() throws IOException {
            int i;
            Buffer buffer = new Buffer();
            oyf oyfVarTraceTask = u6c.traceTask("WriteRunnable.runWrite");
            try {
                u6c.linkIn(this.b);
                synchronized (ga0.this.a) {
                    buffer.write(ga0.this.b, ga0.this.b.completeSegmentByteCount());
                    ga0.this.f = false;
                    i = ga0.this.N;
                }
                ga0.this.F.write(buffer, buffer.size());
                synchronized (ga0.this.a) {
                    ga0.e(ga0.this, i);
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
    }

    public class b extends e {
        public final du8 b;

        public b() {
            super(ga0.this, null);
            this.b = u6c.linkOut();
        }

        @Override // ga0.e
        public void doRun() throws IOException {
            Buffer buffer = new Buffer();
            oyf oyfVarTraceTask = u6c.traceTask("WriteRunnable.runFlush");
            try {
                u6c.linkIn(this.b);
                synchronized (ga0.this.a) {
                    buffer.write(ga0.this.b, ga0.this.b.size());
                    ga0.this.m = false;
                }
                ga0.this.F.write(buffer, buffer.size());
                ga0.this.F.flush();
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

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ga0.this.F != null && ga0.this.b.size() > 0) {
                    ga0.this.F.write(ga0.this.b, ga0.this.b.size());
                }
            } catch (IOException e) {
                ga0.this.d.onException(e);
            }
            ga0.this.b.close();
            try {
                if (ga0.this.F != null) {
                    ga0.this.F.close();
                }
            } catch (IOException e2) {
                ga0.this.d.onException(e2);
            }
            try {
                if (ga0.this.H != null) {
                    ga0.this.H.close();
                }
            } catch (IOException e3) {
                ga0.this.d.onException(e3);
            }
        }
    }

    public class d extends ag6 {
        public d(gj6 gj6Var) {
            super(gj6Var);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void ackSettings(aoe aoeVar) throws IOException {
            ga0.j(ga0.this);
            super.ackSettings(aoeVar);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void ping(boolean z, int i, int i2) throws IOException {
            if (z) {
                ga0.j(ga0.this);
            }
            super.ping(z, i, i2);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void rstStream(int i, rw4 rw4Var) throws IOException {
            ga0.j(ga0.this);
            super.rstStream(i, rw4Var);
        }
    }

    public abstract class e implements Runnable {
        private e() {
        }

        public abstract void doRun() throws IOException;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (ga0.this.F == null) {
                    throw new IOException("Unable to perform write due to unavailable sink.");
                }
                doRun();
            } catch (Exception e) {
                ga0.this.d.onException(e);
            }
        }

        public /* synthetic */ e(ga0 ga0Var, a aVar) {
            this();
        }
    }

    private ga0(vje vjeVar, zy4.a aVar, int i) {
        this.c = (vje) bqc.checkNotNull(vjeVar, "executor");
        this.d = (zy4.a) bqc.checkNotNull(aVar, "exceptionHandler");
        this.e = i;
    }

    public static /* synthetic */ int e(ga0 ga0Var, int i) {
        int i2 = ga0Var.N - i;
        ga0Var.N = i2;
        return i2;
    }

    public static /* synthetic */ int j(ga0 ga0Var) {
        int i = ga0Var.M;
        ga0Var.M = i + 1;
        return i;
    }

    public static ga0 m(vje vjeVar, zy4.a aVar, int i) {
        return new ga0(vjeVar, aVar, i);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.C) {
            return;
        }
        this.C = true;
        this.c.execute(new c());
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (this.C) {
            throw new IOException("closed");
        }
        oyf oyfVarTraceTask = u6c.traceTask("AsyncSink.flush");
        try {
            synchronized (this.a) {
                if (this.m) {
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } else {
                    this.m = true;
                    this.c.execute(new b());
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                }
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

    public void k(Sink sink, Socket socket) {
        bqc.checkState(this.F == null, "AsyncSink's becomeConnected should only be called once.");
        this.F = (Sink) bqc.checkNotNull(sink, "sink");
        this.H = (Socket) bqc.checkNotNull(socket, "socket");
    }

    public gj6 l(gj6 gj6Var) {
        return new d(gj6Var);
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        bqc.checkNotNull(buffer, "source");
        if (this.C) {
            throw new IOException("closed");
        }
        oyf oyfVarTraceTask = u6c.traceTask("AsyncSink.write");
        try {
            synchronized (this.a) {
                try {
                    this.b.write(buffer, j);
                    int i = this.N + this.M;
                    this.N = i;
                    boolean z = false;
                    this.M = 0;
                    if (this.L || i <= this.e) {
                        if (!this.f && !this.m && this.b.completeSegmentByteCount() > 0) {
                            this.f = true;
                        }
                        if (oyfVarTraceTask != null) {
                            oyfVarTraceTask.close();
                            return;
                        }
                        return;
                    }
                    this.L = true;
                    z = true;
                    if (!z) {
                        this.c.execute(new a());
                        if (oyfVarTraceTask != null) {
                            oyfVarTraceTask.close();
                            return;
                        }
                        return;
                    }
                    try {
                        this.H.close();
                    } catch (IOException e2) {
                        this.d.onException(e2);
                    }
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    throw th;
                }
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
