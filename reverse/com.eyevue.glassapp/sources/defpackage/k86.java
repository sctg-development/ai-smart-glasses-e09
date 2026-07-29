package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class k86<T> extends m1<T, T> {
    public final long c;

    public static final class a<T> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = 2288246011222124525L;
        public final oof<? super T> a;
        public long b;
        public vof c;

        public a(oof<? super T> actual, long remaining) {
            this.a = actual;
            this.b = remaining;
            lazySet(remaining);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.b > 0) {
                this.b = 0L;
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.b <= 0) {
                dxd.onError(t);
            } else {
                this.b = 0L;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.b;
            if (j > 0) {
                long j2 = j - 1;
                this.b = j2;
                this.a.onNext(t);
                if (j2 == 0) {
                    this.c.cancel();
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                if (this.b == 0) {
                    s.cancel();
                    os4.complete(this.a);
                } else {
                    this.c = s;
                    this.a.onSubscribe(this);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            long j;
            long jMin;
            if (bpf.validate(n)) {
                do {
                    j = get();
                    if (j == 0) {
                        return;
                    } else {
                        jMin = Math.min(j, n);
                    }
                } while (!compareAndSet(j, j - jMin));
                this.c.request(jMin);
            }
        }
    }

    public k86(vw5<T> source, long n) {
        super(source);
        this.c = n;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
