package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pq7<T> extends AtomicReference<vof> implements v76<T>, vof {
    private static final long serialVersionUID = 22876611072430776L;
    public final rq7<T> a;
    public final int b;
    public final int c;
    public volatile fxe<T> d;
    public volatile boolean e;
    public long f;
    public int m;

    public pq7(rq7<T> rq7Var, int i) {
        this.a = rq7Var;
        this.b = i;
        this.c = i - (i >> 2);
    }

    @Override // defpackage.vof
    public void cancel() {
        cpf.cancel(this);
    }

    public boolean isDone() {
        return this.e;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.a.innerComplete(this);
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        this.a.innerError(this, th);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.m == 0) {
            this.a.innerNext(this, t);
        } else {
            this.a.drain();
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.setOnce(this, vofVar)) {
            if (vofVar instanceof s5d) {
                s5d s5dVar = (s5d) vofVar;
                int iRequestFusion = s5dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.m = iRequestFusion;
                    this.d = s5dVar;
                    this.e = true;
                    this.a.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.m = iRequestFusion;
                    this.d = s5dVar;
                    o4d.request(vofVar, this.b);
                    return;
                }
            }
            this.d = o4d.createQueue(this.b);
            o4d.request(vofVar, this.b);
        }
    }

    public fxe<T> queue() {
        return this.d;
    }

    @Override // defpackage.vof
    public void request(long j) {
        if (this.m != 1) {
            long j2 = this.f + j;
            if (j2 < this.c) {
                this.f = j2;
            } else {
                this.f = 0L;
                get().request(j2);
            }
        }
    }

    public void requestOne() {
        if (this.m != 1) {
            long j = this.f + 1;
            if (j != this.c) {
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
