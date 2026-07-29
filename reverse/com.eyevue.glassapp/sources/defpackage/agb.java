package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class agb<T, D> extends Observable<T> {
    public final Callable<? extends D> a;
    public final fm6<? super D, ? extends eeb<? extends T>> b;
    public final su2<? super D> c;
    public final boolean d;

    public static final class a<T, D> extends AtomicBoolean implements vgb<T>, p84 {
        private static final long serialVersionUID = 5904473792286235046L;
        public final vgb<? super T> a;
        public final D b;
        public final su2<? super D> c;
        public final boolean d;
        public p84 e;

        public a(vgb<? super T> vgbVar, D d, su2<? super D> su2Var, boolean z) {
            this.a = vgbVar;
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

        @Override // defpackage.p84
        public void dispose() {
            a();
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
                this.e.dispose();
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
            this.e.dispose();
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d) {
                this.a.onError(th);
                this.e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.c.accept(this.b);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    th = new zm2(th, th2);
                }
            }
            this.e.dispose();
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public agb(Callable<? extends D> callable, fm6<? super D, ? extends eeb<? extends T>> fm6Var, su2<? super D> su2Var, boolean z) {
        this.a = callable;
        this.b = fm6Var;
        this.c = su2Var;
        this.d = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            D dCall = this.a.call();
            try {
                ((eeb) d3b.requireNonNull(this.b.apply(dCall), "The sourceSupplier returned a null ObservableSource")).subscribe(new a(vgbVar, dCall, this.c, this.d));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                try {
                    this.c.accept(dCall);
                    vr4.error(th, vgbVar);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    vr4.error(new zm2(th, th2), vgbVar);
                }
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            vr4.error(th3, vgbVar);
        }
    }
}
