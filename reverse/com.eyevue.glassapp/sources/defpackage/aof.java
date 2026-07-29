package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class aof extends as1 {

    @nkh
    public static final fhf g;

    @nkh
    public static final fhf h;
    public static final ge5 i;
    public final bz7 a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final fm1 d;
    public final AtomicReference<qx7> e;
    public final m02.e f = new a();

    public class a implements m02.e {
        public a() {
        }

        @Override // m02.e
        public d22 newStream(hea<?, ?> heaVar, bm1 bm1Var, bda bdaVar, ax2 ax2Var) {
            g22 g22VarK = aof.this.a.K();
            if (g22VarK == null) {
                g22VarK = aof.i;
            }
            f22[] clientStreamTracers = b07.getClientStreamTracers(bm1Var, bdaVar, 0, false);
            ax2 ax2VarAttach = ax2Var.attach();
            try {
                return g22VarK.newStream(heaVar, bdaVar, bm1Var, clientStreamTracers);
            } finally {
                ax2Var.detach(ax2VarAttach);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [RequestT, ResponseT] */
    public class b<RequestT, ResponseT> extends l02<RequestT, ResponseT> {
        public final /* synthetic */ Executor a;

        public class a implements Runnable {
            public final /* synthetic */ l02.a a;

            public a(l02.a aVar) {
                this.a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.onClose(aof.h, new bda());
            }
        }

        public b(Executor executor) {
            this.a = executor;
        }

        @Override // defpackage.l02
        public void cancel(String str, Throwable th) {
        }

        @Override // defpackage.l02
        public void halfClose() {
        }

        @Override // defpackage.l02
        public void request(int i) {
        }

        @Override // defpackage.l02
        public void sendMessage(RequestT requestt) {
        }

        @Override // defpackage.l02
        public void start(l02.a<ResponseT> aVar, bda bdaVar) {
            this.a.execute(new a(aVar));
        }
    }

    static {
        fhf fhfVar = fhf.t;
        fhf fhfVarWithDescription = fhfVar.withDescription("Subchannel is NOT READY");
        g = fhfVarWithDescription;
        h = fhfVar.withDescription("wait-for-ready RPC is not supported on Subchannel.asChannel()");
        i = new ge5(fhfVarWithDescription, e22.a.MISCARRIED);
    }

    public aof(bz7 bz7Var, Executor executor, ScheduledExecutorService scheduledExecutorService, fm1 fm1Var, AtomicReference<qx7> atomicReference) {
        this.a = (bz7) bqc.checkNotNull(bz7Var, "subchannel");
        this.b = (Executor) bqc.checkNotNull(executor, "executor");
        this.c = (ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "deadlineCancellationExecutor");
        this.d = (fm1) bqc.checkNotNull(fm1Var, "callsTracer");
        this.e = (AtomicReference) bqc.checkNotNull(atomicReference, "configSelector");
    }

    @Override // defpackage.as1
    public String authority() {
        return this.a.H();
    }

    @Override // defpackage.as1
    public <RequestT, ResponseT> l02<RequestT, ResponseT> newCall(hea<RequestT, ResponseT> heaVar, bm1 bm1Var) {
        Executor executor = bm1Var.getExecutor() == null ? this.b : bm1Var.getExecutor();
        return bm1Var.isWaitForReady() ? new b(executor) : new m02(heaVar, executor, bm1Var.withOption(b07.I, Boolean.TRUE), this.f, this.c, this.d, this.e.get());
    }
}
