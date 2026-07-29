package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i3f<T, U> extends pxe<T> {
    public final Callable<U> a;
    public final fm6<? super U, ? extends o2f<? extends T>> b;
    public final su2<? super U> c;
    public final boolean d;

    public static final class a<T, U> extends AtomicReference<Object> implements m1f<T>, p84 {
        private static final long serialVersionUID = -5331524057054083935L;
        public final m1f<? super T> a;
        public final su2<? super U> b;
        public final boolean c;
        public p84 d;

        public a(m1f<? super T> m1fVar, U u, boolean z, su2<? super U> su2Var) {
            super(u);
            this.a = m1fVar;
            this.c = z;
            this.b = su2Var;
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

        @Override // defpackage.m1f, defpackage.nh2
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

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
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

    public i3f(Callable<U> callable, fm6<? super U, ? extends o2f<? extends T>> fm6Var, su2<? super U> su2Var, boolean z) {
        this.a = callable;
        this.b = fm6Var;
        this.c = su2Var;
        this.d = z;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        try {
            U uCall = this.a.call();
            try {
                ((o2f) d3b.requireNonNull(this.b.apply(uCall), "The singleFunction returned a null SingleSource")).subscribe(new a(m1fVar, uCall, this.d, this.c));
            } catch (Throwable th) {
                th = th;
                ez4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(uCall);
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        th = new zm2(th, th2);
                    }
                }
                vr4.error(th, m1fVar);
                if (this.d) {
                    return;
                }
                try {
                    this.c.accept(uCall);
                } catch (Throwable th3) {
                    ez4.throwIfFatal(th3);
                    exd.onError(th3);
                }
            }
        } catch (Throwable th4) {
            ez4.throwIfFatal(th4);
            vr4.error(th4, m1fVar);
        }
    }
}
