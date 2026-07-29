package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class n8b<T, R> extends x3<T, R> {
    public final fm6<? super T, ? extends Iterable<? extends R>> b;

    public static final class a<T, R> implements vgb<T>, p84 {
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends Iterable<? extends R>> b;
        public p84 c;

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            this.c = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            p84 p84Var = this.c;
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var) {
                return;
            }
            this.c = d94Var;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            p84 p84Var = this.c;
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var) {
                exd.onError(th);
            } else {
                this.c = d94Var;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.c == d94.DISPOSED) {
                return;
            }
            try {
                Iterator<? extends R> it = this.b.apply(t).iterator();
                vgb<? super R> vgbVar = this.a;
                while (it.hasNext()) {
                    try {
                        try {
                            vgbVar.onNext((Object) d3b.requireNonNull(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            this.c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        this.c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                this.c.dispose();
                onError(th3);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public n8b(eeb<T> eebVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
