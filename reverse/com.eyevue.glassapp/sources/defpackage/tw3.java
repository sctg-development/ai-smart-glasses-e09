package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class tw3 implements pe9 {
    public final Executor c;
    public final xsf d;
    public Runnable e;
    public Runnable f;
    public Runnable g;
    public pe9.a h;

    @i07("lock")
    public fhf j;

    @i07("lock")
    @i1b
    public xy8.k k;

    @i07("lock")
    public long l;
    public final jy7 a = jy7.allocate((Class<?>) tw3.class, (String) null);
    public final Object b = new Object();

    @i07("lock")
    @tya
    public Collection<e> i = new LinkedHashSet();

    public class a implements Runnable {
        public final /* synthetic */ pe9.a a;

        public a(pe9.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.transportInUse(true);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ pe9.a a;

        public b(pe9.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.transportInUse(false);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ pe9.a a;

        public c(pe9.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.transportTerminated();
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ fhf a;

        public d(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            tw3.this.h.transportShutdown(this.a);
        }
    }

    public class e extends uw3 {
        public final xy8.h k;
        public final ax2 l;
        public final f22[] m;

        public /* synthetic */ e(tw3 tw3Var, xy8.h hVar, f22[] f22VarArr, a aVar) {
            this(hVar, f22VarArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable createRealStream(g22 g22Var) {
            ax2 ax2VarAttach = this.l.attach();
            try {
                return e(g22Var.newStream(this.k.getMethodDescriptor(), this.k.getHeaders(), this.k.getCallOptions(), this.m));
            } finally {
                this.l.detach(ax2VarAttach);
            }
        }

        @Override // defpackage.uw3, defpackage.d22
        public void appendTimeoutInsight(fs7 fs7Var) {
            if (this.k.getCallOptions().isWaitForReady()) {
                fs7Var.append("wait_for_ready");
            }
            super.appendTimeoutInsight(fs7Var);
        }

        @Override // defpackage.uw3, defpackage.d22
        public void cancel(fhf fhfVar) {
            super.cancel(fhfVar);
            synchronized (tw3.this.b) {
                try {
                    if (tw3.this.g != null) {
                        boolean zRemove = tw3.this.i.remove(this);
                        if (!tw3.this.hasPendingStreams() && zRemove) {
                            tw3.this.d.executeLater(tw3.this.f);
                            if (tw3.this.j != null) {
                                tw3.this.d.executeLater(tw3.this.g);
                                tw3.this.g = null;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            tw3.this.d.drain();
        }

        @Override // defpackage.uw3
        public void d(fhf fhfVar) {
            for (f22 f22Var : this.m) {
                f22Var.streamClosed(fhfVar);
            }
        }

        private e(xy8.h hVar, f22[] f22VarArr) {
            this.l = ax2.current();
            this.k = hVar;
            this.m = f22VarArr;
        }
    }

    public tw3(Executor executor, xsf xsfVar) {
        this.c = executor;
        this.d = xsfVar;
    }

    @i07("lock")
    private e createPendingStream(xy8.h hVar, f22[] f22VarArr) {
        e eVar = new e(this, hVar, f22VarArr, null);
        this.i.add(eVar);
        if (i() == 1) {
            this.d.executeLater(this.e);
        }
        for (f22 f22Var : f22VarArr) {
            f22Var.createPendingStream();
        }
        return eVar;
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.a;
    }

    @Override // defpackage.ey7
    public lx8<kx7.l> getStats() {
        xne xneVarCreate = xne.create();
        xneVarCreate.set(null);
        return xneVarCreate;
    }

    public final boolean hasPendingStreams() {
        boolean z;
        synchronized (this.b) {
            z = !this.i.isEmpty();
        }
        return z;
    }

    @nkh
    public final int i() {
        int size;
        synchronized (this.b) {
            size = this.i.size();
        }
        return size;
    }

    public final void j(@i1b xy8.k kVar) {
        Runnable runnable;
        synchronized (this.b) {
            this.k = kVar;
            this.l++;
            if (kVar != null && hasPendingStreams()) {
                ArrayList<e> arrayList = new ArrayList(this.i);
                ArrayList arrayList2 = new ArrayList();
                for (e eVar : arrayList) {
                    xy8.g gVarPickSubchannel = kVar.pickSubchannel(eVar.k);
                    bm1 callOptions = eVar.k.getCallOptions();
                    g22 g22VarC = b07.c(gVarPickSubchannel, callOptions.isWaitForReady());
                    if (g22VarC != null) {
                        Executor executor = this.c;
                        if (callOptions.getExecutor() != null) {
                            executor = callOptions.getExecutor();
                        }
                        Runnable runnableCreateRealStream = eVar.createRealStream(g22VarC);
                        if (runnableCreateRealStream != null) {
                            executor.execute(runnableCreateRealStream);
                        }
                        arrayList2.add(eVar);
                    }
                }
                synchronized (this.b) {
                    try {
                        if (hasPendingStreams()) {
                            this.i.removeAll(arrayList2);
                            if (this.i.isEmpty()) {
                                this.i = new LinkedHashSet();
                            }
                            if (!hasPendingStreams()) {
                                this.d.executeLater(this.f);
                                if (this.j != null && (runnable = this.g) != null) {
                                    this.d.executeLater(runnable);
                                    this.g = null;
                                }
                            }
                            this.d.drain();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // defpackage.g22
    public final d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
        d22 fe5Var;
        try {
            pec pecVar = new pec(heaVar, bdaVar, bm1Var);
            xy8.k kVar = null;
            long j = -1;
            while (true) {
                synchronized (this.b) {
                    if (this.j == null) {
                        xy8.k kVar2 = this.k;
                        if (kVar2 != null) {
                            if (kVar != null && j == this.l) {
                                fe5Var = createPendingStream(pecVar, f22VarArr);
                                break;
                            }
                            j = this.l;
                            g22 g22VarC = b07.c(kVar2.pickSubchannel(pecVar), bm1Var.isWaitForReady());
                            if (g22VarC != null) {
                                fe5Var = g22VarC.newStream(pecVar.getMethodDescriptor(), pecVar.getHeaders(), pecVar.getCallOptions(), f22VarArr);
                                break;
                            }
                            kVar = kVar2;
                        } else {
                            fe5Var = createPendingStream(pecVar, f22VarArr);
                            break;
                        }
                    } else {
                        fe5Var = new fe5(this.j, f22VarArr);
                        break;
                    }
                }
            }
            this.d.drain();
            return fe5Var;
        } catch (Throwable th) {
            this.d.drain();
            throw th;
        }
    }

    @Override // defpackage.g22
    public final void ping(g22.a aVar, Executor executor) {
        throw new UnsupportedOperationException("This method is not expected to be called");
    }

    @Override // defpackage.pe9
    public final void shutdown(fhf fhfVar) {
        Runnable runnable;
        synchronized (this.b) {
            try {
                if (this.j != null) {
                    return;
                }
                this.j = fhfVar;
                this.d.executeLater(new d(fhfVar));
                if (!hasPendingStreams() && (runnable = this.g) != null) {
                    this.d.executeLater(runnable);
                    this.g = null;
                }
                this.d.drain();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pe9
    public final void shutdownNow(fhf fhfVar) {
        Collection<e> collection;
        Runnable runnable;
        shutdown(fhfVar);
        synchronized (this.b) {
            try {
                collection = this.i;
                runnable = this.g;
                this.g = null;
                if (!collection.isEmpty()) {
                    this.i = Collections.emptyList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (runnable != null) {
            for (e eVar : collection) {
                Runnable runnableE = eVar.e(new fe5(fhfVar, e22.a.REFUSED, eVar.m));
                if (runnableE != null) {
                    runnableE.run();
                }
            }
            this.d.execute(runnable);
        }
    }

    @Override // defpackage.pe9
    public final Runnable start(pe9.a aVar) {
        this.h = aVar;
        this.e = new a(aVar);
        this.f = new b(aVar);
        this.g = new c(aVar);
        return null;
    }
}
