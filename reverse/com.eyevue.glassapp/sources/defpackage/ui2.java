package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ui2<R> extends he2 {
    public final sqf<R> a;
    public final im6<? super R, ? extends zh2> b;
    public final tu2<? super R> c;
    public final boolean d;

    public static final class a<R> extends AtomicReference<Object> implements mh2, o84 {
        private static final long serialVersionUID = -674404550052917487L;
        public final mh2 a;
        public final tu2<? super R> b;
        public final boolean c;
        public o84 d;

        public a(mh2 actual, R resource, tu2<? super R> disposer, boolean eager) {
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

        @Override // defpackage.mh2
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

        @Override // defpackage.mh2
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

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public ui2(sqf<R> resourceSupplier, im6<? super R, ? extends zh2> completableFunction, tu2<? super R> disposer, boolean eager) {
        this.a = resourceSupplier;
        this.b = completableFunction;
        this.c = disposer;
        this.d = eager;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        try {
            R r = this.a.get();
            try {
                zh2 zh2VarApply = this.b.apply(r);
                Objects.requireNonNull(zh2VarApply, "The completableFunction returned a null CompletableSource");
                zh2VarApply.subscribe(new a(observer, r, this.c, this.d));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(r);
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
                    this.c.accept(r);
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
