package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w1f<T, R> extends AtomicLong implements u76<T>, vof {
    public static final long e = Long.MIN_VALUE;
    public static final long f = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    public final oof<? super R> a;
    public vof b;
    public R c;
    public long d;

    public w1f(oof<? super R> downstream) {
        this.a = downstream;
    }

    public final void a(R n) {
        long j = this.d;
        if (j != 0) {
            wm0.produced(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                b(n);
                return;
            }
            if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(ij1.b);
                this.a.onNext(n);
                this.a.onComplete();
                return;
            } else {
                this.c = n;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.c = null;
                }
            }
        }
    }

    public void b(R n) {
    }

    public void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.validate(this.b, s)) {
            this.b = s;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public final void request(long j) {
        long j2;
        if (bpf.validate(j)) {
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
            } while (!compareAndSet(j2, wm0.addCap(j2, j)));
            this.b.request(j);
        }
    }
}
