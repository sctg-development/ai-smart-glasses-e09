package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class j26<T, S> extends vw5<T> {
    public final sqf<S> b;
    public final ez0<S, jq4<T>, S> c;
    public final tu2<? super S> d;

    public static final class a<T, S> extends AtomicLong implements jq4<T>, vof {
        private static final long serialVersionUID = 7565982551505011832L;
        public final oof<? super T> a;
        public final ez0<S, ? super jq4<T>, S> b;
        public final tu2<? super S> c;
        public S d;
        public volatile boolean e;
        public boolean f;
        public boolean m;

        public a(oof<? super T> actual, ez0<S, ? super jq4<T>, S> generator, tu2<? super S> disposeState, S initialState) {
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

        @Override // defpackage.vof
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            if (wm0.add(this, 1L) == 0) {
                S s = this.d;
                this.d = null;
                dispose(s);
            }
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

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n) && wm0.add(this, n) == 0) {
                S sApply = this.d;
                ez0<S, ? super jq4<T>, S> ez0Var = this.b;
                do {
                    long j = 0;
                    while (true) {
                        if (j == n) {
                            n = get();
                            if (j == n) {
                                break;
                            }
                        } else {
                            if (this.e) {
                                this.d = null;
                                dispose(sApply);
                                return;
                            }
                            this.m = false;
                            try {
                                sApply = ez0Var.apply(sApply, this);
                                if (this.f) {
                                    this.e = true;
                                    this.d = null;
                                    dispose(sApply);
                                    return;
                                }
                                j++;
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                this.e = true;
                                this.d = null;
                                onError(th);
                                dispose(sApply);
                                return;
                            }
                        }
                    }
                    this.d = sApply;
                    n = addAndGet(-j);
                } while (n != 0);
            }
        }
    }

    public j26(sqf<S> stateSupplier, ez0<S, jq4<T>, S> generator, tu2<? super S> disposeState) {
        this.b = stateSupplier;
        this.c = generator;
        this.d = disposeState;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            s.onSubscribe(new a(s, this.c, this.d, this.b.get()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
