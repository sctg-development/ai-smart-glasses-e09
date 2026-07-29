package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class nob extends he9 implements ey7<kx7.b> {
    public static final Logger q = Logger.getLogger(nob.class.getName());
    public bz7 a;
    public j5 b;
    public xy8.k c;
    public final jy7 d;
    public final String e;
    public final tw3 f;
    public final kx7 g;
    public final m3b<? extends Executor> h;
    public final Executor i;
    public final ScheduledExecutorService j;
    public volatile boolean l;
    public final fm1 m;
    public final vs1 n;
    public final jbg o;
    public final CountDownLatch k = new CountDownLatch(1);
    public final m02.e p = new a();

    public class a implements m02.e {
        public a() {
        }

        @Override // m02.e
        public d22 newStream(hea<?, ?> heaVar, bm1 bm1Var, bda bdaVar, ax2 ax2Var) {
            f22[] clientStreamTracers = b07.getClientStreamTracers(bm1Var, bdaVar, 0, false);
            ax2 ax2VarAttach = ax2Var.attach();
            try {
                return nob.this.f.newStream(heaVar, bdaVar, bm1Var, clientStreamTracers);
            } finally {
                ax2Var.detach(ax2VarAttach);
            }
        }
    }

    public final class b extends xy8.k {
        public final xy8.g a;
        public final /* synthetic */ zs2 b;

        public b(zs2 zs2Var) {
            this.b = zs2Var;
            this.a = xy8.g.withError(zs2Var.getStatus());
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a;
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) b.class).add("errorResult", this.a).toString();
        }
    }

    public final class c extends xy8.k {
        public final xy8.g a;

        public c() {
            this.a = xy8.g.withSubchannel(nob.this.b);
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a;
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) c.class).add("result", this.a).toString();
        }
    }

    public class d implements pe9.a {
        public d() {
        }

        @Override // pe9.a
        public cc0 filterTransport(cc0 cc0Var) {
            return cc0Var;
        }

        @Override // pe9.a
        public void transportInUse(boolean z) {
        }

        @Override // pe9.a
        public void transportReady() {
        }

        @Override // pe9.a
        public void transportShutdown(fhf fhfVar) {
        }

        @Override // pe9.a
        public void transportTerminated() {
            nob.this.b.shutdown();
        }
    }

    public class e extends j5 {
        public final /* synthetic */ bz7 a;

        public e(bz7 bz7Var) {
            this.a = bz7Var;
        }

        @Override // defpackage.j5
        public ey7<kx7.b> a() {
            return this.a;
        }

        @Override // xy8.j
        public List<nw4> getAllAddresses() {
            return this.a.G();
        }

        @Override // xy8.j
        public cc0 getAttributes() {
            return cc0.c;
        }

        @Override // xy8.j
        public Object getInternalSubchannel() {
            return this.a;
        }

        @Override // xy8.j
        public void requestConnection() {
            this.a.obtainActiveTransport();
        }

        @Override // xy8.j
        public void shutdown() {
            this.a.shutdown(fhf.t.withDescription("OobChannel is shutdown"));
        }
    }

    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ys2.values().length];
            a = iArr;
            try {
                iArr[ys2.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ys2.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ys2.TRANSIENT_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public nob(String str, m3b<? extends Executor> m3bVar, ScheduledExecutorService scheduledExecutorService, xsf xsfVar, fm1 fm1Var, vs1 vs1Var, kx7 kx7Var, jbg jbgVar) {
        this.e = (String) bqc.checkNotNull(str, "authority");
        this.d = jy7.allocate((Class<?>) nob.class, str);
        this.h = (m3b) bqc.checkNotNull(m3bVar, "executorPool");
        Executor executor = (Executor) bqc.checkNotNull(m3bVar.getObject(), "executor");
        this.i = executor;
        this.j = (ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "deadlineCancellationExecutor");
        tw3 tw3Var = new tw3(executor, xsfVar);
        this.f = tw3Var;
        this.g = (kx7) bqc.checkNotNull(kx7Var);
        tw3Var.start(new d());
        this.m = fm1Var;
        this.n = (vs1) bqc.checkNotNull(vs1Var, "channelTracer");
        this.o = (jbg) bqc.checkNotNull(jbgVar, "timeProvider");
    }

    @Override // defpackage.as1
    public String authority() {
        return this.e;
    }

    @Override // defpackage.he9
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.k.await(j, timeUnit);
    }

    public bz7 c() {
        return this.a;
    }

    @nkh
    public xy8.j d() {
        return this.b;
    }

    public void e(zs2 zs2Var) {
        this.n.e(new kx7.c.b.a().setDescription("Entering " + zs2Var.getState() + " state").setSeverity(kx7.c.b.EnumC0479b.CT_INFO).setTimestampNanos(this.o.currentTimeNanos()).build());
        int i = f.a[zs2Var.getState().ordinal()];
        if (i == 1 || i == 2) {
            this.f.j(this.c);
        } else {
            if (i != 3) {
                return;
            }
            this.f.j(new b(zs2Var));
        }
    }

    public void f() {
        this.g.removeSubchannel(this);
        this.h.returnObject(this.i);
        this.k.countDown();
    }

    public void g(bz7 bz7Var) {
        q.log(Level.FINE, "[{0}] Created with [{1}]", new Object[]{this, bz7Var});
        this.a = bz7Var;
        this.b = new e(bz7Var);
        c cVar = new c();
        this.c = cVar;
        this.f.j(cVar);
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.d;
    }

    @Override // defpackage.he9
    public ys2 getState(boolean z) {
        bz7 bz7Var = this.a;
        return bz7Var == null ? ys2.IDLE : bz7Var.J();
    }

    @Override // defpackage.ey7
    public lx8<kx7.b> getStats() {
        xne xneVarCreate = xne.create();
        kx7.b.a aVar = new kx7.b.a();
        this.m.a(aVar);
        this.n.g(aVar);
        aVar.setTarget(this.e).setState(this.a.J()).setSubchannels(Collections.singletonList(this.a));
        xneVarCreate.set(aVar.build());
        return xneVarCreate;
    }

    public void h(List<nw4> list) {
        this.a.updateAddresses(list);
    }

    @Override // defpackage.he9
    public boolean isShutdown() {
        return this.l;
    }

    @Override // defpackage.he9
    public boolean isTerminated() {
        return this.k.getCount() == 0;
    }

    @Override // defpackage.as1
    public <RequestT, ResponseT> l02<RequestT, ResponseT> newCall(hea<RequestT, ResponseT> heaVar, bm1 bm1Var) {
        return new m02(heaVar, bm1Var.getExecutor() == null ? this.i : bm1Var.getExecutor(), bm1Var, this.p, this.j, this.m, null);
    }

    @Override // defpackage.he9
    public void resetConnectBackoff() {
        this.a.L();
    }

    @Override // defpackage.he9
    public he9 shutdown() {
        this.l = true;
        this.f.shutdown(fhf.t.withDescription("OobChannel.shutdown() called"));
        return this;
    }

    @Override // defpackage.he9
    public he9 shutdownNow() {
        this.l = true;
        this.f.shutdownNow(fhf.t.withDescription("OobChannel.shutdownNow() called"));
        return this;
    }

    public String toString() {
        return tia.toStringHelper(this).add("logId", this.d.getId()).add("authority", this.e).toString();
    }
}
