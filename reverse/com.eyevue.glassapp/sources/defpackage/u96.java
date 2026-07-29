package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class u96<T, D> extends vw5<T> {
    public final sqf<? extends D> b;
    public final im6<? super D, ? extends p1d<? extends T>> c;
    public final tu2<? super D> d;
    public final boolean e;

    public static final class a<T, D> extends AtomicBoolean implements u76<T>, vof {
        private static final long serialVersionUID = 5904473792286235046L;
        public final oof<? super T> a;
        public final D b;
        public final tu2<? super D> c;
        public final boolean d;
        public vof e;

        public a(oof<? super T> actual, D resource, tu2<? super D> disposer, boolean eager) {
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

        @Override // defpackage.vof
        public void cancel() {
            if (this.d) {
                a();
                this.e.cancel();
                this.e = bpf.CANCELLED;
            } else {
                this.e.cancel();
                this.e = bpf.CANCELLED;
                a();
            }
        }

        @Override // defpackage.oof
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

        @Override // defpackage.oof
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
                    th = th2;
                    fz4.throwIfFatal(th);
                }
            }
            th = null;
            if (th != null) {
                this.a.onError(new an2(th, th));
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.e.request(n);
        }
    }

    public u96(sqf<? extends D> resourceSupplier, im6<? super D, ? extends p1d<? extends T>> sourceSupplier, tu2<? super D> disposer, boolean eager) {
        this.b = resourceSupplier;
        this.c = sourceSupplier;
        this.d = disposer;
        this.e = eager;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            D d = this.b.get();
            try {
                p1d<? extends T> p1dVarApply = this.c.apply(d);
                Objects.requireNonNull(p1dVarApply, "The sourceSupplier returned a null Publisher");
                p1dVarApply.subscribe(new a(s, d, this.d, this.e));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                try {
                    this.d.accept(d);
                    os4.error(th, s);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    os4.error(new an2(th, th2), s);
                }
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            os4.error(th3, s);
        }
    }
}
