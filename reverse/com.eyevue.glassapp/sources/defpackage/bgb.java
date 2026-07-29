package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class bgb<T, D> extends c4b<T> {
    public final sqf<? extends D> a;
    public final im6<? super D, ? extends deb<? extends T>> b;
    public final tu2<? super D> c;
    public final boolean d;

    public static final class a<T, D> extends AtomicBoolean implements wgb<T>, o84 {
        private static final long serialVersionUID = 5904473792286235046L;
        public final wgb<? super T> a;
        public final D b;
        public final tu2<? super D> c;
        public final boolean d;
        public o84 e;

        public a(wgb<? super T> actual, D resource, tu2<? super D> disposer, boolean eager) {
            this.a = actual;
            this.b = resource;
            this.c = disposer;
            this.d = eager;
        }

        public void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d) {
                a();
                this.e.dispose();
                this.e = c94.DISPOSED;
            } else {
                this.e.dispose();
                this.e = c94.DISPOSED;
                a();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable th) {
            if (!this.d) {
                this.a.onError(th);
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    th = new an2(th, th2);
                }
            }
            this.a.onError(th);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public bgb(sqf<? extends D> resourceSupplier, im6<? super D, ? extends deb<? extends T>> sourceSupplier, tu2<? super D> disposer, boolean eager) {
        this.a = resourceSupplier;
        this.b = sourceSupplier;
        this.c = disposer;
        this.d = eager;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            D d = this.a.get();
            try {
                deb<? extends T> debVarApply = this.b.apply(d);
                Objects.requireNonNull(debVarApply, "The sourceSupplier returned a null ObservableSource");
                debVarApply.subscribe(new a(observer, d, this.c, this.d));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                try {
                    this.c.accept(d);
                    ur4.error(th, observer);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    ur4.error(new an2(th, th2), observer);
                }
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            ur4.error(th3, observer);
        }
    }
}
