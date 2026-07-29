package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class dda extends zl1.a {
    public final g22 a;
    public final hea<?, ?> b;
    public final bda c;
    public final bm1 d;
    public final a f;
    public final f22[] g;

    @i07("lock")
    @i1b
    public d22 i;
    public boolean j;
    public uw3 k;
    public final Object h = new Object();
    public final ax2 e = ax2.current();

    public interface a {
        void onComplete();
    }

    public dda(g22 g22Var, hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, a aVar, f22[] f22VarArr) {
        this.a = g22Var;
        this.b = heaVar;
        this.c = bdaVar;
        this.d = bm1Var;
        this.f = aVar;
        this.g = f22VarArr;
    }

    private void finalizeWith(d22 d22Var) {
        boolean z;
        bqc.checkState(!this.j, "already finalized");
        this.j = true;
        synchronized (this.h) {
            try {
                if (this.i == null) {
                    this.i = d22Var;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f.onComplete();
            return;
        }
        bqc.checkState(this.k != null, "delayedStream is null");
        Runnable runnableE = this.k.e(d22Var);
        if (runnableE != null) {
            runnableE.run();
        }
        this.f.onComplete();
    }

    public d22 a() {
        synchronized (this.h) {
            try {
                d22 d22Var = this.i;
                if (d22Var != null) {
                    return d22Var;
                }
                uw3 uw3Var = new uw3();
                this.k = uw3Var;
                this.i = uw3Var;
                return uw3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // zl1.a
    public void apply(bda bdaVar) {
        bqc.checkState(!this.j, "apply() or fail() already called");
        bqc.checkNotNull(bdaVar, "headers");
        this.c.merge(bdaVar);
        ax2 ax2VarAttach = this.e.attach();
        try {
            d22 d22VarNewStream = this.a.newStream(this.b, this.c, this.d, this.g);
            this.e.detach(ax2VarAttach);
            finalizeWith(d22VarNewStream);
        } catch (Throwable th) {
            this.e.detach(ax2VarAttach);
            throw th;
        }
    }

    @Override // zl1.a
    public void fail(fhf fhfVar) {
        bqc.checkArgument(!fhfVar.isOk(), "Cannot fail with OK status");
        bqc.checkState(!this.j, "apply() or fail() already called");
        finalizeWith(new fe5(b07.replaceInappropriateControlPlaneStatus(fhfVar), this.g));
    }
}
