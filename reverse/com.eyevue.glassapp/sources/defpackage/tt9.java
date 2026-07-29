package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class tt9<T, R> extends ww5<R> {
    public final ow9<T> b;
    public final fm6<? super T, ? extends Iterable<? extends R>> c;

    public static final class a<T, R> extends qt0<R> implements zv9<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends Iterable<? extends R>> b;
        public final AtomicLong c = new AtomicLong();
        public p84 d;
        public volatile Iterator<? extends R> e;
        public volatile boolean f;
        public boolean m;

        public a(oof<? super R> oofVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        public void a(oof<? super R> oofVar, Iterator<? extends R> it) {
            while (!this.f) {
                try {
                    oofVar.onNext(it.next());
                    if (this.f) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            oofVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        oofVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    oofVar.onError(th2);
                    return;
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.f = true;
            this.d.dispose();
            this.d = d94.DISPOSED;
        }

        @Override // defpackage.fxe
        public void clear() {
            this.e = null;
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            Iterator<? extends R> it = this.e;
            if (this.m && it != null) {
                oofVar.onNext(null);
                oofVar.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j = this.c.get();
                    if (j == Long.MAX_VALUE) {
                        a(oofVar, it);
                        return;
                    }
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.f) {
                            return;
                        }
                        try {
                            oofVar.onNext((Object) d3b.requireNonNull(it.next(), "The iterator returned a null value"));
                            if (this.f) {
                                return;
                            }
                            j2++;
                            try {
                                if (!it.hasNext()) {
                                    oofVar.onComplete();
                                    return;
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                oofVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            oofVar.onError(th2);
                            return;
                        }
                    }
                    if (j2 != 0) {
                        xm0.produced(this.c, j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.e;
                }
            }
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.e == null;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                Iterator<? extends R> it = this.b.apply(t).iterator();
                if (!it.hasNext()) {
                    this.a.onComplete();
                } else {
                    this.e = it;
                    drain();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public R poll() throws Exception {
            Iterator<? extends R> it = this.e;
            if (it == null) {
                return null;
            }
            R r = (R) d3b.requireNonNull(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.e = null;
            }
            return r;
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.c, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.m = true;
            return 2;
        }
    }

    public tt9(ow9<T> ow9Var, fm6<? super T, ? extends Iterable<? extends R>> fm6Var) {
        this.b = ow9Var;
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe(new a(oofVar, this.c));
    }
}
