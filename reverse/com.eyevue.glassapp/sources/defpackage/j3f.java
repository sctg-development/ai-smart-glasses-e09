package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j3f<T, U> extends oxe<T> {
    public final sqf<U> a;
    public final im6<? super U, ? extends n2f<? extends T>> b;
    public final tu2<? super U> c;
    public final boolean d;

    public static final class a<T, U> extends AtomicReference<Object> implements l1f<T>, o84 {
        private static final long serialVersionUID = -5331524057054083935L;
        public final l1f<? super T> a;
        public final tu2<? super U> b;
        public final boolean c;
        public o84 d;

        public a(l1f<? super T> actual, U resource, boolean eager, tu2<? super U> disposer) {
            super(resource);
            this.a = actual;
            this.c = eager;
            this.b = disposer;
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

        @Override // defpackage.l1f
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

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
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

    public j3f(sqf<U> resourceSupplier, im6<? super U, ? extends n2f<? extends T>> singleFunction, tu2<? super U> disposer, boolean eager) {
        this.a = resourceSupplier;
        this.b = singleFunction;
        this.c = disposer;
        this.d = eager;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        try {
            U u = this.a.get();
            try {
                n2f<? extends T> n2fVarApply = this.b.apply(u);
                Objects.requireNonNull(n2fVarApply, "The singleFunction returned a null SingleSource");
                n2fVarApply.subscribe(new a(observer, u, this.d, this.c));
            } catch (Throwable th) {
                th = th;
                fz4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(u);
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        th = new an2(th, th2);
                    }
                }
                ur4.error(th, observer);
                if (this.d) {
                    return;
                }
                try {
                    this.c.accept(u);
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
