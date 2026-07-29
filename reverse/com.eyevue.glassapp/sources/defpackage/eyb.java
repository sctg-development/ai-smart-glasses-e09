package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class eyb<T, R> extends lxb<R> {
    public final lxb<? extends T> a;
    public final sqf<R> b;
    public final ez0<R, ? super T, R> c;

    public static final class a<T, R> extends iw3<T, R> {
        private static final long serialVersionUID = 8200530050639449080L;
        public final ez0<R, ? super T, R> N;
        public R Q;
        public boolean X;

        public a(oof<? super R> subscriber, R initialValue, ez0<R, ? super T, R> reducer) {
            super(subscriber);
            this.Q = initialValue;
            this.N = reducer;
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
            R r = this.Q;
            this.Q = null;
            complete(r);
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
                R rApply = this.N.apply(this.Q, t);
                Objects.requireNonNull(rApply, "The reducer returned a null value");
                this.Q = rApply;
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

    public eyb(lxb<? extends T> source, sqf<R> initialSupplier, ez0<R, ? super T, R> reducer) {
        this.a = source;
        this.b = initialSupplier;
        this.c = reducer;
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
    public void subscribe(oof<? super R>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super Object>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                try {
                    R r = this.b.get();
                    Objects.requireNonNull(r, "The initialSupplier returned a null value");
                    oofVarArr[i] = new a(oofVarArrOnSubscribe[i], r, this.c);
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
