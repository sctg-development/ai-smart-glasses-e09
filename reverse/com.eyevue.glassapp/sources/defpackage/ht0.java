package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ht0<T, R> implements cq2<T>, r5d<R> {
    public final cq2<? super R> a;
    public vof b;
    public r5d<T> c;
    public boolean d;
    public int e;

    public ht0(cq2<? super R> downstream) {
        this.a = downstream;
    }

    public void a() {
    }

    public boolean b() {
        return true;
    }

    public final void c(Throwable t) {
        fz4.throwIfFatal(t);
        this.b.cancel();
        onError(t);
    }

    @Override // defpackage.vof
    public void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.exe
    public void clear() {
        this.c.clear();
    }

    public final int d(int mode) {
        r5d<T> r5dVar = this.c;
        if (r5dVar == null || (mode & 4) != 0) {
            return 0;
        }
        int iRequestFusion = r5dVar.requestFusion(mode);
        if (iRequestFusion != 0) {
            this.e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.exe
    public final boolean offer(R e) {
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
    public void onError(Throwable t) {
        if (this.d) {
            dxd.onError(t);
        } else {
            this.d = true;
            this.a.onError(t);
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (bpf.validate(this.b, s)) {
            this.b = s;
            if (s instanceof r5d) {
                this.c = (r5d) s;
            }
            if (b()) {
                this.a.onSubscribe(this);
                a();
            }
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        this.b.request(n);
    }

    @Override // defpackage.exe
    public final boolean offer(R v1, R v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
