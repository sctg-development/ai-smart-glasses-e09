package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class i26<T, S> extends ww5<T> {
    public final Callable<S> b;
    public final fz0<S, kq4<T>, S> c;
    public final su2<? super S> d;

    public static final class a<T, S> extends AtomicLong implements kq4<T>, vof {
        private static final long serialVersionUID = 7565982551505011832L;
        public final oof<? super T> a;
        public final fz0<S, ? super kq4<T>, S> b;
        public final su2<? super S> c;
        public S d;
        public volatile boolean e;
        public boolean f;
        public boolean m;

        public a(oof<? super T> oofVar, fz0<S, ? super kq4<T>, S> fz0Var, su2<? super S> su2Var, S s) {
            this.a = oofVar;
            this.b = fz0Var;
            this.c = su2Var;
            this.d = s;
        }

        private void dispose(S s) {
            try {
                this.c.accept(s);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            if (xm0.add(this, 1L) == 0) {
                S s = this.d;
                this.d = null;
                dispose(s);
            }
        }

        @Override // defpackage.kq4
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.a.onComplete();
        }

        @Override // defpackage.kq4
        public void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f = true;
            this.a.onError(th);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            if (this.m) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.m = true;
                this.a.onNext(t);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j) && xm0.add(this, j) == 0) {
                S sApply = this.d;
                fz0<S, ? super kq4<T>, S> fz0Var = this.b;
                do {
                    long j2 = 0;
                    while (true) {
                        if (j2 == j) {
                            j = get();
                            if (j2 == j) {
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
                                sApply = fz0Var.apply(sApply, this);
                                if (this.f) {
                                    this.e = true;
                                    this.d = null;
                                    dispose(sApply);
                                    return;
                                }
                                j2++;
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.e = true;
                                this.d = null;
                                onError(th);
                                dispose(sApply);
                                return;
                            }
                        }
                    }
                    this.d = sApply;
                    j = addAndGet(-j2);
                } while (j != 0);
            }
        }
    }

    public i26(Callable<S> callable, fz0<S, kq4<T>, S> fz0Var, su2<? super S> su2Var) {
        this.b = callable;
        this.c = fz0Var;
        this.d = su2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            oofVar.onSubscribe(new a(oofVar, this.c, this.d, this.b.call()));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
