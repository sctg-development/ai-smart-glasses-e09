package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class ut9<T, R> extends vw5<R> {
    public final nw9<T> b;
    public final im6<? super T, ? extends Iterable<? extends R>> c;

    public static final class a<T, R> extends pt0<R> implements yv9<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        public final oof<? super R> a;
        public final im6<? super T, ? extends Iterable<? extends R>> b;
        public final AtomicLong c = new AtomicLong();
        public o84 d;
        public volatile Iterator<? extends R> e;
        public volatile boolean f;
        public boolean m;

        public a(oof<? super R> actual, im6<? super T, ? extends Iterable<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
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
                        fz4.throwIfFatal(th);
                        oofVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    oofVar.onError(th2);
                    return;
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.f = true;
            this.d.dispose();
            this.d = c94.DISPOSED;
        }

        @Override // defpackage.exe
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
                            R next = it.next();
                            Objects.requireNonNull(next, "The iterator returned a null value");
                            oofVar.onNext(next);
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
                                fz4.throwIfFatal(th);
                                oofVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            oofVar.onError(th2);
                            return;
                        }
                    }
                    if (j2 != 0) {
                        wm0.produced(this.c, j2);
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

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.e == null;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.d = c94.DISPOSED;
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                Iterator<? extends R> it = this.b.apply(value).iterator();
                if (!it.hasNext()) {
                    this.a.onComplete();
                } else {
                    this.e = it;
                    drain();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public R poll() {
            Iterator<? extends R> it = this.e;
            if (it == null) {
                return null;
            }
            R next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.e = null;
            }
            return next;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.c, n);
                drain();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            this.m = true;
            return 2;
        }
    }

    public ut9(nw9<T> source, im6<? super T, ? extends Iterable<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new a(s, this.c));
    }
}
