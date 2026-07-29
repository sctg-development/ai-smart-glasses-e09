package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ti2<R> extends ie2 {
    public final Callable<R> a;
    public final fm6<? super R, ? extends ai2> b;
    public final su2<? super R> c;
    public final boolean d;

    public static final class a<R> extends AtomicReference<Object> implements nh2, p84 {
        private static final long serialVersionUID = -674404550052917487L;
        public final nh2 a;
        public final su2<? super R> b;
        public final boolean c;
        public p84 d;

        public a(nh2 nh2Var, R r, su2<? super R> su2Var, boolean z) {
            super(r);
            this.a = nh2Var;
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

        @Override // defpackage.nh2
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

        @Override // defpackage.nh2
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

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ti2(Callable<R> callable, fm6<? super R, ? extends ai2> fm6Var, su2<? super R> su2Var, boolean z) {
        this.a = callable;
        this.b = fm6Var;
        this.c = su2Var;
        this.d = z;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        try {
            R rCall = this.a.call();
            try {
                ((ai2) d3b.requireNonNull(this.b.apply(rCall), "The completableFunction returned a null CompletableSource")).subscribe(new a(nh2Var, rCall, this.c, this.d));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                if (this.d) {
                    try {
                        this.c.accept(rCall);
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        vr4.error(new zm2(th, th2), nh2Var);
                        return;
                    }
                }
                vr4.error(th, nh2Var);
                if (this.d) {
                    return;
                }
                try {
                    this.c.accept(rCall);
                } catch (Throwable th3) {
                    ez4.throwIfFatal(th3);
                    exd.onError(th3);
                }
            }
        } catch (Throwable th4) {
            ez4.throwIfFatal(th4);
            vr4.error(th4, nh2Var);
        }
    }
}
