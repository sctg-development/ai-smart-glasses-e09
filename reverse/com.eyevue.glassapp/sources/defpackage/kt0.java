package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class kt0<T, R> implements vgb<T>, k4d<R> {
    public final vgb<? super R> a;
    public p84 b;
    public k4d<T> c;
    public boolean d;
    public int e;

    public kt0(vgb<? super R> vgbVar) {
        this.a = vgbVar;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable th) {
        ez4.throwIfFatal(th);
        this.b.dispose();
        onError(th);
    }

    public void clear() {
        this.c.clear();
    }

    public final int d(int i) {
        k4d<T> k4dVar = this.c;
        if (k4dVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = k4dVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // defpackage.p84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.fxe
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        if (this.d) {
            exd.onError(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public final void onSubscribe(p84 p84Var) {
        if (d94.validate(this.b, p84Var)) {
            this.b = p84Var;
            if (p84Var instanceof k4d) {
                this.c = (k4d) p84Var;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    @Override // defpackage.fxe
    public final boolean offer(R r, R r2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
