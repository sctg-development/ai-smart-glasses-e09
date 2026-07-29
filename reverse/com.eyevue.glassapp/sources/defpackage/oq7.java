package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class oq7<T> extends AtomicReference<vof> implements u76<T>, vof {
    private static final long serialVersionUID = 22876611072430776L;
    public final qq7<T> a;
    public final int b;
    public final int c;
    public volatile exe<T> d;
    public volatile boolean e;
    public long f;
    public int m;

    public oq7(qq7<T> parent, int prefetch) {
        this.a = parent;
        this.b = prefetch;
        this.c = prefetch - (prefetch >> 2);
    }

    @Override // defpackage.vof
    public void cancel() {
        bpf.cancel(this);
    }

    public boolean isDone() {
        return this.e;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.a.innerComplete(this);
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        this.a.innerError(this, t);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.m == 0) {
            this.a.innerNext(this, t);
        } else {
            this.a.drain();
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.setOnce(this, s)) {
            if (s instanceof r5d) {
                r5d r5dVar = (r5d) s;
                int iRequestFusion = r5dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.m = iRequestFusion;
                    this.d = r5dVar;
                    this.e = true;
                    this.a.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.m = iRequestFusion;
                    this.d = r5dVar;
                    n4d.request(s, this.b);
                    return;
                }
            }
            this.d = n4d.createQueue(this.b);
            n4d.request(s, this.b);
        }
    }

    public exe<T> queue() {
        return this.d;
    }

    @Override // defpackage.vof
    public void request(long n) {
        if (this.m != 1) {
            long j = this.f + n;
            if (j < this.c) {
                this.f = j;
            } else {
                this.f = 0L;
                get().request(j);
            }
        }
    }

    public void setDone() {
        this.e = true;
    }
}
