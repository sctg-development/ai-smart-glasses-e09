package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class j46<T> extends n1<T, T> implements su2<T> {
    public final su2<? super T> c;

    public static final class a<T> extends AtomicLong implements v76<T>, vof {
        private static final long serialVersionUID = -6246093802440953054L;
        public final oof<? super T> a;
        public final su2<? super T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> oofVar, su2<? super T> su2Var) {
            this.a = oofVar;
            this.b = su2Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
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

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (get() != 0) {
                this.a.onNext(t);
                xm0.produced(this, 1L);
                return;
            }
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }
    }

    public j46(ww5<T> ww5Var) {
        super(ww5Var);
        this.c = this;
    }

    @Override // defpackage.su2
    public void accept(T t) {
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }

    public j46(ww5<T> ww5Var, su2<? super T> su2Var) {
        super(ww5Var);
        this.c = su2Var;
    }
}
