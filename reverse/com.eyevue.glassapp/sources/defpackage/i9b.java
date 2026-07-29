package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i9b<T, S> extends c4b<T> {
    public final sqf<S> a;
    public final ez0<S, jq4<T>, S> b;
    public final tu2<? super S> c;

    public i9b(sqf<S> stateSupplier, ez0<S, jq4<T>, S> generator, tu2<? super S> disposeState) {
        this.a = stateSupplier;
        this.b = generator;
        this.c = disposeState;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            a aVar = new a(observer, this.b, this.c, this.a.get());
            observer.onSubscribe(aVar);
            aVar.run();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }

    public static final class a<T, S> implements jq4<T>, o84 {
        public final wgb<? super T> a;
        public final ez0<S, ? super jq4<T>, S> b;
        public final tu2<? super S> c;
        public S d;
        public volatile boolean e;
        public boolean f;
        public boolean m;

        public a(wgb<? super T> actual, ez0<S, ? super jq4<T>, S> generator, tu2<? super S> disposeState, S initialState) {
            this.a = actual;
            this.b = generator;
            this.c = disposeState;
            this.d = initialState;
        }

        private void dispose(S s) {
            try {
                this.c.accept(s);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.jq4
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.a.onComplete();
        }

        @Override // defpackage.jq4
        public void onError(Throwable t) {
            if (this.f) {
                dxd.onError(t);
                return;
            }
            if (t == null) {
                t = bz4.createNullPointerException("onError called with a null Throwable.");
            }
            this.f = true;
            this.a.onError(t);
        }

        @Override // defpackage.jq4
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            if (this.m) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(bz4.createNullPointerException("onNext called with a null value."));
            } else {
                this.m = true;
                this.a.onNext(t);
            }
        }

        public void run() {
            S sApply = this.d;
            if (this.e) {
                this.d = null;
                dispose(sApply);
                return;
            }
            ez0<S, ? super jq4<T>, S> ez0Var = this.b;
            while (!this.e) {
                this.m = false;
                try {
                    sApply = ez0Var.apply(sApply, this);
                    if (this.f) {
                        this.e = true;
                        this.d = null;
                        dispose(sApply);
                        return;
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.d = null;
                    this.e = true;
                    onError(th);
                    dispose(sApply);
                    return;
                }
            }
            this.d = null;
            dispose(sApply);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e = true;
        }
    }
}
