package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Closeable;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public final class dfa implements w8g {

    @i07("lock")
    public boolean C;

    @i07("lock")
    public boolean H;
    public final cca.b a;
    public final j40 b;
    public final h c;
    public final j40.d d;
    public final cca e;
    public final g f = new g();
    public final Object m = new Object();

    @i07("lock")
    public final Queue<i> F = new ArrayDeque();

    public class a implements Runnable {
        public final /* synthetic */ du8 a;

        public a(du8 du8Var) {
            this.a = du8Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            oyf oyfVarTraceTask = u6c.traceTask("MigratingThreadDeframer.messageAvailable");
            try {
                u6c.linkIn(this.a);
                dfa.this.a.messagesAvailable(dfa.this.f);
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

    public class b implements i {
        public b() {
        }

        @Override // dfa.i
        public void run(boolean z) {
            dfa.this.e.close();
        }
    }

    public class c implements i {
        public c() {
        }

        @Override // dfa.i
        public void run(boolean z) {
            dfa.this.e.closeWhenComplete();
        }
    }

    public class d implements i, Closeable {
        public final /* synthetic */ z8d a;

        public d(z8d z8dVar) {
            this.a = z8dVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // dfa.i
        public void run(boolean z) {
            oyf oyfVarTraceTask = u6c.traceTask("MigratingThreadDeframer.deframe");
            try {
                if (z) {
                    dfa.this.e.deframe(this.a);
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                        return;
                    }
                    return;
                }
                try {
                    dfa.this.e.deframe(this.a);
                } catch (Throwable th) {
                    dfa.this.b.deframeFailed(th);
                    dfa.this.e.close();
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

    public class e implements i {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // dfa.i
        public void run(boolean z) {
            if (!z) {
                dfa.this.request(this.a);
                return;
            }
            try {
                dfa.this.e.request(this.a);
            } catch (Throwable th) {
                dfa.this.b.deframeFailed(th);
                dfa.this.e.close();
            }
            if (dfa.this.e.a()) {
                return;
            }
            synchronized (dfa.this.m) {
                u6c.event("MigratingThreadDeframer.deframerOnApplicationThread");
                dfa.this.c.setDelegate(dfa.this.b);
                dfa.this.C = false;
            }
        }
    }

    public class f implements i {
        public final /* synthetic */ int a;

        public class a implements Runnable {
            public final /* synthetic */ du8 a;

            public a(du8 du8Var) {
                this.a = du8Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                oyf oyfVarTraceTask = u6c.traceTask("MigratingThreadDeframer.request");
                try {
                    u6c.linkIn(this.a);
                    f fVar = f.this;
                    dfa.this.requestFromTransportThread(fVar.a);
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

        public f(int i) {
            this.a = i;
        }

        @Override // dfa.i
        public void run(boolean z) {
            if (z) {
                dfa.this.d.runOnTransportThread(new a(u6c.linkOut()));
                return;
            }
            try {
                oyf oyfVarTraceTask = u6c.traceTask("MigratingThreadDeframer.request");
                try {
                    dfa.this.e.request(this.a);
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
                dfa.this.b.deframeFailed(th3);
                dfa.this.e.close();
            }
        }
    }

    public class g implements pif.a, Closeable {
        public g() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            i iVar;
            while (true) {
                synchronized (dfa.this.m) {
                    do {
                        try {
                            iVar = (i) dfa.this.F.poll();
                            if (iVar == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } while (!(iVar instanceof Closeable));
                    if (iVar == null) {
                        dfa.this.H = false;
                        return;
                    }
                }
                b07.closeQuietly((Closeable) iVar);
            }
        }

        @Override // pif.a
        public InputStream next() {
            i iVar;
            while (true) {
                InputStream inputStreamMessageReadQueuePoll = dfa.this.b.messageReadQueuePoll();
                if (inputStreamMessageReadQueuePoll != null) {
                    return inputStreamMessageReadQueuePoll;
                }
                synchronized (dfa.this.m) {
                    try {
                        iVar = (i) dfa.this.F.poll();
                        if (iVar == null) {
                            if (dfa.this.e.a()) {
                                u6c.event("MigratingThreadDeframer.deframerOnTransportThread");
                                dfa.this.c.setDelegate(dfa.this.a);
                                dfa.this.C = true;
                            }
                            dfa.this.H = false;
                            return null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iVar.run(false);
            }
        }
    }

    public static class h extends tf6 {
        public cca.b a;

        public h(cca.b bVar) {
            setDelegate(bVar);
        }

        @Override // defpackage.tf6
        public cca.b a() {
            return this.a;
        }

        public void setDelegate(cca.b bVar) {
            this.a = (cca.b) bqc.checkNotNull(bVar, "delegate");
        }
    }

    public interface i {
        void run(boolean z);
    }

    public dfa(cca.b bVar, j40.d dVar, cca ccaVar) {
        vcf vcfVar = new vcf((cca.b) bqc.checkNotNull(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
        this.a = vcfVar;
        this.d = (j40.d) bqc.checkNotNull(dVar, "transportExecutor");
        j40 j40Var = new j40(vcfVar, dVar);
        this.b = j40Var;
        h hVar = new h(j40Var);
        this.c = hVar;
        ccaVar.b(hVar);
        this.e = ccaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFromTransportThread(int i2) {
        runWhereAppropriate(new e(i2));
    }

    private boolean runWhereAppropriate(i iVar) {
        return runWhereAppropriate(iVar, true);
    }

    @Override // defpackage.nw3, java.lang.AutoCloseable
    public void close() {
        if (runWhereAppropriate(new b())) {
            return;
        }
        this.e.c();
    }

    @Override // defpackage.nw3
    public void closeWhenComplete() {
        runWhereAppropriate(new c());
    }

    @Override // defpackage.nw3
    public void deframe(z8d z8dVar) {
        runWhereAppropriate(new d(z8dVar));
    }

    @Override // defpackage.w8g, defpackage.nw3
    public void request(int i2) {
        runWhereAppropriate(new f(i2), false);
    }

    @Override // defpackage.nw3
    public void setDecompressor(fk3 fk3Var) {
        this.e.setDecompressor(fk3Var);
    }

    @Override // defpackage.nw3
    public void setFullStreamDecompressor(j17 j17Var) {
        this.e.setFullStreamDecompressor(j17Var);
    }

    @Override // defpackage.nw3
    public void setMaxInboundMessageSize(int i2) {
        this.e.setMaxInboundMessageSize(i2);
    }

    private boolean runWhereAppropriate(i iVar, boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.m) {
            try {
                z2 = this.C;
                z3 = this.H;
                if (!z2) {
                    this.F.offer(iVar);
                    this.H = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            iVar.run(true);
            return true;
        }
        if (z3) {
            return false;
        }
        if (!z) {
            this.d.runOnTransportThread(new a(u6c.linkOut()));
            return false;
        }
        oyf oyfVarTraceTask = u6c.traceTask("MigratingThreadDeframer.messageAvailable");
        try {
            this.a.messagesAvailable(this.f);
            if (oyfVarTraceTask == null) {
                return false;
            }
            oyfVarTraceTask.close();
            return false;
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
