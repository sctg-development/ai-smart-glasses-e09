package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class mt0<T, R> implements v76<T>, s5d<R> {
    public final oof<? super R> a;
    public vof b;
    public s5d<T> c;
    public boolean d;
    public int e;

    public mt0(oof<? super R> oofVar) {
        this.a = oofVar;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        ez4.throwIfFatal(th);
        this.b.cancel();
        onError(th);
    }

    @Override // defpackage.vof
    public void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.fxe
    public void clear() {
        this.c.clear();
    }

    public final int d(int i) {
        s5d<T> s5dVar = this.c;
        if (s5dVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = s5dVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.fxe
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        if (this.d) {
            exd.onError(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public final void onSubscribe(vof vofVar) {
        if (cpf.validate(this.b, vofVar)) {
            this.b = vofVar;
            if (vofVar instanceof s5d) {
                this.c = (s5d) vofVar;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        this.b.request(j);
    }

    @Override // defpackage.fxe
    public final boolean offer(R r, R r2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
