package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wx9<T, D> extends gr9<T> {
    public final Callable<? extends D> a;
    public final fm6<? super D, ? extends ow9<? extends T>> b;
    public final su2<? super D> c;
    public final boolean d;

    public static final class a<T, D> extends AtomicReference<Object> implements zv9<T>, p84 {
        private static final long serialVersionUID = -674404550052917487L;
        public final zv9<? super T> a;
        public final su2<? super D> b;
        public final boolean c;
        public p84 d;

        public a(zv9<? super T> zv9Var, D d, su2<? super D> su2Var, boolean z) {
            super(d);
            this.a = zv9Var;
            this.b = su2Var;
            this.c = z;
        }

        public void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
            this.d = d94.DISPOSED;
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.d = d94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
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

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d = d94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    th = new zm2(th, th2);
                }
            }
            this.a.onError(th);
            if (this.c) {
                return;
            }
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.d = d94.DISPOSED;
            if (this.c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.b.accept(andSet);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            }
            this.a.onSuccess(t);
            if (this.c) {
                return;
            }
            a();
        }
    }

    public wx9(Callable<? extends D> callable, fm6<? super D, ? extends ow9<? extends T>> fm6Var, su2<? super D> su2Var, boolean z) {
        this.a = callable;
        this.b = fm6Var;
        this.c = su2Var;
        this.d = z;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        try {
            D dCall = this.a.call();
            try {
                ((ow9) d3b.requireNonNull(this.b.apply(dCall), "The sourceSupplier returned a null MaybeSource")).subscribe(new a(zv9Var, dCall, this.c, this.d));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(dCall);
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        vr4.error(new zm2(th, th2), zv9Var);
                        return;
                    }
                }
                vr4.error(th, zv9Var);
                if (this.d) {
                    return;
                }
                try {
                    this.c.accept(dCall);
                } catch (Throwable th3) {
                    ez4.throwIfFatal(th3);
                    exd.onError(th3);
                }
            }
        } catch (Throwable th4) {
            ez4.throwIfFatal(th4);
            vr4.error(th4, zv9Var);
        }
    }
}
