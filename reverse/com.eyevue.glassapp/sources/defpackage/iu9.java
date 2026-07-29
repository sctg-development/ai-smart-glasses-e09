package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class iu9<T, R> extends vw5<R> {
    public final fr9<T> b;
    public final im6<? super T, ? extends Stream<? extends R>> c;

    public static final class a<T, R> extends pt0<R> implements yv9<T>, l1f<T> {
        private static final long serialVersionUID = 7363336003027148283L;
        public volatile boolean C;
        public boolean F;
        public long H;
        public final oof<? super R> a;
        public final im6<? super T, ? extends Stream<? extends R>> b;
        public final AtomicLong c = new AtomicLong();
        public o84 d;
        public volatile Iterator<? extends R> e;
        public AutoCloseable f;
        public boolean m;

        public a(oof<? super R> downstream, im6<? super T, ? extends Stream<? extends R>> mapper) {
            this.a = downstream;
            this.b = mapper;
        }

        public void a(AutoCloseable c) {
            if (c != null) {
                try {
                    c.close();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.C = true;
            this.d.dispose();
            if (this.F) {
                return;
            }
            drain();
        }

        @Override // defpackage.exe
        public void clear() {
            this.e = null;
            AutoCloseable autoCloseable = this.f;
            this.f = null;
            a(autoCloseable);
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            long j = this.H;
            long j2 = this.c.get();
            Iterator<? extends R> it = this.e;
            int iAddAndGet = 1;
            while (true) {
                if (this.C) {
                    clear();
                } else if (this.F) {
                    if (it != null) {
                        oofVar.onNext(null);
                        oofVar.onComplete();
                    }
                } else if (it != null && j != j2) {
                    try {
                        R next = it.next();
                        if (!this.C) {
                            oofVar.onNext(next);
                            j++;
                            if (!this.C) {
                                try {
                                    boolean zHasNext = it.hasNext();
                                    if (!this.C && !zHasNext) {
                                        oofVar.onComplete();
                                        this.C = true;
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    oofVar.onError(th);
                                    this.C = true;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        oofVar.onError(th2);
                        this.C = true;
                    }
                }
                this.H = j;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                j2 = this.c.get();
                if (it == null) {
                    it = this.e;
                }
            }
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            Iterator<? extends R> it = this.e;
            if (it == null) {
                return true;
            }
            if (!this.m || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(@iya Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(@iya T t) {
            try {
                Stream<? extends R> streamApply = this.b.apply(t);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                Stream<? extends R> stream = streamApply;
                Iterator<? extends R> it = stream.iterator();
                if (!it.hasNext()) {
                    this.a.onComplete();
                    a(stream);
                } else {
                    this.e = it;
                    this.f = stream;
                    drain();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public R poll() throws Throwable {
            Iterator<? extends R> it = this.e;
            if (it == null) {
                return null;
            }
            if (!this.m) {
                this.m = true;
            } else if (!it.hasNext()) {
                clear();
                return null;
            }
            return it.next();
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
            this.F = true;
            return 2;
        }
    }

    public iu9(fr9<T> source, im6<? super T, ? extends Stream<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super R> s) {
        this.b.subscribe(new a(s, this.c));
    }
}
