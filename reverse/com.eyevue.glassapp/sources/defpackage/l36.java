package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class l36<T> extends n1<T, T> {
    public final long c;

    public static final class a<T> extends AtomicLong implements v76<T>, vof {
        private static final long serialVersionUID = 2288246011222124525L;
        public final oof<? super T> a;
        public long b;
        public vof c;

        public a(oof<? super T> oofVar, long j) {
            this.a = oofVar;
            this.b = j;
            lazySet(j);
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
        public void onError(Throwable th) {
            if (this.b <= 0) {
                exd.onError(th);
            } else {
                this.b = 0L;
                this.a.onError(th);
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

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                if (this.b == 0) {
                    vofVar.cancel();
                    ps4.complete(this.a);
                } else {
                    this.c = vofVar;
                    this.a.onSubscribe(this);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            long j2;
            long j3;
            if (cpf.validate(j)) {
                do {
                    j2 = get();
                    if (j2 == 0) {
                        return;
                    } else {
                        j3 = j2 <= j ? j2 : j;
                    }
                } while (!compareAndSet(j2, j2 - j3));
                this.c.request(j3);
            }
        }
    }

    public l36(ww5<T> ww5Var, long j) {
        super(ww5Var);
        this.c = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
