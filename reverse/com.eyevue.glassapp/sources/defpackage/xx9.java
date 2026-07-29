package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xx9<T, D> extends fr9<T> {
    public final sqf<? extends D> a;
    public final im6<? super D, ? extends nw9<? extends T>> b;
    public final tu2<? super D> c;
    public final boolean d;

    public static final class a<T, D> extends AtomicReference<Object> implements yv9<T>, o84 {
        private static final long serialVersionUID = -674404550052917487L;
        public final yv9<? super T> a;
        public final tu2<? super D> b;
        public final boolean c;
        public o84 d;

        public a(yv9<? super T> actual, D resource, tu2<? super D> disposer, boolean eager) {
            super(resource);
            this.a = actual;
            this.b = disposer;
            this.c = eager;
        }

        public void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.c) {
                a();
                this.d.dispose();
                this.d = c94.DISPOSED;
            } else {
                this.d.dispose();
                this.d = c94.DISPOSED;
                a();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.d = c94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            }
            this.a.onComplete();
            if (this.c) {
                return;
            }
            a();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.d = c94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    e = new an2(e, th);
                }
            }
            this.a.onError(e);
            if (this.c) {
                return;
            }
            a();
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.d = c94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            }
            this.a.onSuccess(value);
            if (this.c) {
                return;
            }
            a();
        }
    }

    public xx9(sqf<? extends D> resourceSupplier, im6<? super D, ? extends nw9<? extends T>> sourceSupplier, tu2<? super D> resourceDisposer, boolean eager) {
        this.a = resourceSupplier;
        this.b = sourceSupplier;
        this.c = resourceDisposer;
        this.d = eager;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        try {
            D d = this.a.get();
            try {
                nw9<? extends T> nw9VarApply = this.b.apply(d);
                Objects.requireNonNull(nw9VarApply, "The sourceSupplier returned a null MaybeSource");
                nw9VarApply.subscribe(new a(observer, d, this.c, this.d));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(d);
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        ur4.error(new an2(th, th2), observer);
                        return;
                    }
                }
                ur4.error(th, observer);
                if (this.d) {
                    return;
                }
                try {
                    this.c.accept(d);
                } catch (Throwable th3) {
                    fz4.throwIfFatal(th3);
                    dxd.onError(th3);
                }
            }
        } catch (Throwable th4) {
            fz4.throwIfFatal(th4);
            ur4.error(th4, observer);
        }
    }
}
