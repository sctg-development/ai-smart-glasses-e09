package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class xx5<T, U> extends m1<T, U> {
    public final sqf<? extends U> c;
    public final az0<? super U, ? super T> d;

    public static final class a<T, U> extends kw3<U> implements u76<T> {
        private static final long serialVersionUID = -3589550218733891694L;
        public final az0<? super U, ? super T> L;
        public final U M;
        public vof N;
        public boolean Q;

        public a(oof<? super U> actual, U u, az0<? super U, ? super T> collector) {
            super(actual);
            this.L = collector;
            this.M = u;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.N.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            this.Q = true;
            complete(this.M);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.Q) {
                dxd.onError(t);
            } else {
                this.Q = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q) {
                return;
            }
            try {
                this.L.accept(this.M, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.N.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.N, s)) {
                this.N = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public xx5(vw5<T> source, sqf<? extends U> initialSupplier, az0<? super U, ? super T> collector) {
        super(source);
        this.c = initialSupplier;
        this.d = collector;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        try {
            U u = this.c.get();
            Objects.requireNonNull(u, "The initial value supplied is null");
            this.b.subscribe((u76) new a(s, u, this.d));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
