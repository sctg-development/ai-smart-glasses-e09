package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x1f<T, R> extends AtomicLong implements v76<T>, vof {
    public static final long e = Long.MIN_VALUE;
    public static final long f = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    public final oof<? super R> a;
    public vof b;
    public R c;
    public long d;

    public x1f(oof<? super R> oofVar) {
        this.a = oofVar;
    }

    public final void a(R r) {
        long j = this.d;
        if (j != 0) {
            xm0.produced(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                b(r);
                return;
            }
            if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(ij1.b);
                this.a.onNext(r);
                this.a.onComplete();
                return;
            } else {
                this.c = r;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.c = null;
                }
            }
        }
    }

    public void b(R r) {
    }

    public void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.validate(this.b, vofVar)) {
            this.b = vofVar;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public final void request(long j) {
        long j2;
        if (cpf.validate(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, ij1.b)) {
                        this.a.onNext(this.c);
                        this.a.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, xm0.addCap(j2, j)));
            this.b.request(j);
        }
    }
}
