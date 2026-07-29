package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class t96<T, D> extends ww5<T> {
    public final Callable<? extends D> b;
    public final fm6<? super D, ? extends p1d<? extends T>> c;
    public final su2<? super D> d;
    public final boolean e;

    public static final class a<T, D> extends AtomicBoolean implements v76<T>, vof {
        private static final long serialVersionUID = 5904473792286235046L;
        public final oof<? super T> a;
        public final D b;
        public final su2<? super D> c;
        public final boolean d;
        public vof e;

        public a(oof<? super T> oofVar, D d, su2<? super D> su2Var, boolean z) {
            this.a = oofVar;
            this.b = d;
            this.c = su2Var;
            this.d = z;
        }

        public void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            a();
            this.e.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
                this.e.cancel();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            }
            this.e.cancel();
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.d) {
                this.a.onError(th);
                this.e.cancel();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th2) {
                    th = th2;
                    ez4.throwIfFatal(th);
                }
            }
            th = null;
            this.e.cancel();
            if (th != null) {
                this.a.onError(new zm2(th, th));
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.e.request(j);
        }
    }

    public t96(Callable<? extends D> callable, fm6<? super D, ? extends p1d<? extends T>> fm6Var, su2<? super D> su2Var, boolean z) {
        this.b = callable;
        this.c = fm6Var;
        this.d = su2Var;
        this.e = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            D dCall = this.b.call();
            try {
                ((p1d) d3b.requireNonNull(this.c.apply(dCall), "The sourceSupplier returned a null Publisher")).subscribe(new a(oofVar, dCall, this.d, this.e));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                try {
                    this.d.accept(dCall);
                    ps4.error(th, oofVar);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    ps4.error(new zm2(th, th2), oofVar);
                }
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            ps4.error(th3, oofVar);
        }
    }
}
