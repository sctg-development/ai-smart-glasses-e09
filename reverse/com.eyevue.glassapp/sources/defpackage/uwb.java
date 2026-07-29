package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class uwb<T, C> extends lxb<C> {
    public final lxb<? extends T> a;
    public final sqf<? extends C> b;
    public final az0<? super C, ? super T> c;

    public static final class a<T, C> extends iw3<T, C> {
        private static final long serialVersionUID = -4767392946044436228L;
        public final az0<? super C, ? super T> N;
        public C Q;
        public boolean X;

        public a(oof<? super C> subscriber, C initialValue, az0<? super C, ? super T> collector) {
            super(subscriber);
            this.Q = initialValue;
            this.N = collector;
        }

        @Override // defpackage.iw3, defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.iw3, defpackage.oof
        public void onComplete() {
            if (this.X) {
                return;
            }
            this.X = true;
            C c = this.Q;
            this.Q = null;
            complete(c);
        }

        @Override // defpackage.iw3, defpackage.oof
        public void onError(Throwable t) {
            if (this.X) {
                dxd.onError(t);
                return;
            }
            this.X = true;
            this.Q = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.X) {
                return;
            }
            try {
                this.N.accept(this.Q, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.iw3, defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.L, s)) {
                this.L = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public uwb(lxb<? extends T> source, sqf<? extends C> initialCollection, az0<? super C, ? super T> collector) {
        this.a = source;
        this.b = initialCollection;
        this.c = collector;
    }

    public void b(oof<?>[] subscribers, Throwable ex) {
        for (oof<?> oofVar : subscribers) {
            os4.error(ex, oofVar);
        }
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super C>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super Object>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                try {
                    C c = this.b.get();
                    Objects.requireNonNull(c, "The initialSupplier returned a null value");
                    oofVarArr[i] = new a(oofVarArrOnSubscribe[i], c, this.c);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    b(oofVarArrOnSubscribe, th);
                    return;
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
