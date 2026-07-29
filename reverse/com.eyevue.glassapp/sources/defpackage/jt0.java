package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jt0<T, R> implements wgb<T>, j4d<R> {
    public final wgb<? super R> a;
    public o84 b;
    public j4d<T> c;
    public boolean d;
    public int e;

    public jt0(wgb<? super R> downstream) {
        this.a = downstream;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable t) {
        fz4.throwIfFatal(t);
        this.b.dispose();
        onError(t);
    }

    public void clear() {
        this.c.clear();
    }

    public final int d(int mode) {
        j4d<T> j4dVar = this.c;
        if (j4dVar == null || (mode & 4) != 0) {
            return 0;
        }
        int iRequestFusion = j4dVar.requestFusion(mode);
        if (iRequestFusion != 0) {
            this.e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // defpackage.o84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.exe
    public final boolean offer(R e) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        if (this.d) {
            dxd.onError(t);
        } else {
            this.d = true;
            this.a.onError(t);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(o84 d) {
        if (c94.validate(this.b, d)) {
            this.b = d;
            if (d instanceof j4d) {
                this.c = (j4d) d;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    @Override // defpackage.exe
    public final boolean offer(R v1, R v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
