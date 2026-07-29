package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class o8b<T, R> extends w3<T, R> {
    public final im6<? super T, ? extends Iterable<? extends R>> b;

    public static final class a<T, R> implements wgb<T>, o84 {
        public final wgb<? super R> a;
        public final im6<? super T, ? extends Iterable<? extends R>> b;
        public o84 c;

        public a(wgb<? super R> actual, im6<? super T, ? extends Iterable<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            o84 o84Var = this.c;
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                return;
            }
            this.c = c94Var;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            o84 o84Var = this.c;
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                dxd.onError(e);
            } else {
                this.c = c94Var;
                this.a.onError(e);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.c == c94.DISPOSED) {
                return;
            }
            try {
                wgb<? super R> wgbVar = this.a;
                for (R r : this.b.apply(t)) {
                    try {
                        try {
                            Objects.requireNonNull(r, "The iterator returned a null value");
                            wgbVar.onNext(r);
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            this.c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        this.c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                fz4.throwIfFatal(th3);
                this.c.dispose();
                onError(th3);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public o8b(deb<T> source, im6<? super T, ? extends Iterable<? extends R>> mapper) {
        super(source);
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
