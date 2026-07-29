package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class la6<T, U, V> extends n1<T, V> {
    public final Iterable<U> c;
    public final fz0<? super T, ? super U, ? extends V> d;

    public static final class a<T, U, V> implements v76<T>, vof {
        public final oof<? super V> a;
        public final Iterator<U> b;
        public final fz0<? super T, ? super U, ? extends V> c;
        public vof d;
        public boolean e;

        public a(oof<? super V> oofVar, Iterator<U> it, fz0<? super T, ? super U, ? extends V> fz0Var) {
            this.a = oofVar;
            this.b = it;
            this.c = fz0Var;
        }

        public void a(Throwable th) {
            ez4.throwIfFatal(th);
            this.e = true;
            this.d.cancel();
            this.a.onError(th);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                try {
                    this.a.onNext(d3b.requireNonNull(this.c.apply(t, d3b.requireNonNull(this.b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.b.hasNext()) {
                            return;
                        }
                        this.e = true;
                        this.d.cancel();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        a(th);
                    }
                } catch (Throwable th2) {
                    a(th2);
                }
            } catch (Throwable th3) {
                a(th3);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }
    }

    public la6(ww5<T> ww5Var, Iterable<U> iterable, fz0<? super T, ? super U, ? extends V> fz0Var) {
        super(ww5Var);
        this.c = iterable;
        this.d = fz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super V> oofVar) {
        try {
            Iterator it = (Iterator) d3b.requireNonNull(this.c.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.b.subscribe((v76) new a(oofVar, it, this.d));
                } else {
                    ps4.complete(oofVar);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                ps4.error(th, oofVar);
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            ps4.error(th2, oofVar);
        }
    }
}
