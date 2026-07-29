package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class n16<T, R> extends vw5<R> {
    public final vw5<T> b;
    public final im6<? super T, ? extends Stream<? extends R>> c;
    public final int d;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -5127032662980523968L;
        public AutoCloseable C;
        public volatile boolean F;
        public volatile boolean H;
        public long M;
        public int N;
        public int Q;
        public final oof<? super R> a;
        public final im6<? super T, ? extends Stream<? extends R>> b;
        public final int c;
        public exe<T> e;
        public vof f;
        public Iterator<? extends R> m;
        public final AtomicLong d = new AtomicLong();
        public final mb0 L = new mb0();

        public a(oof<? super R> downstream, im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
            this.a = downstream;
            this.b = mapper;
            this.c = prefetch;
        }

        public void a() throws Exception {
            this.m = null;
            AutoCloseable autoCloseable = this.C;
            this.C = null;
            if (autoCloseable != null) {
                autoCloseable.close();
            }
        }

        public void b() {
            try {
                a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v2 */
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            exe<T> exeVar = this.e;
            mb0 mb0Var = this.L;
            Iterator<? extends R> it = this.m;
            long j = this.d.get();
            long j2 = this.M;
            int i = this.c;
            int i2 = i - (i >> 2);
            int i3 = 0;
            ?? r12 = 1;
            boolean z = this.Q != 1;
            long j3 = j2;
            int iAddAndGet = 1;
            long j4 = j;
            Iterator<? extends R> it2 = it;
            while (true) {
                if (this.F) {
                    exeVar.clear();
                    b();
                } else {
                    boolean z2 = this.H;
                    if (mb0Var.get() != null) {
                        oofVar.onError(mb0Var.get());
                        this.F = r12;
                    } else if (it2 == null) {
                        try {
                            T tPoll = exeVar.poll();
                            ?? r16 = tPoll == null ? r12 : i3;
                            if (z2 && r16 != 0) {
                                oofVar.onComplete();
                                this.F = r12;
                            } else if (r16 == 0) {
                                if (z) {
                                    int i4 = this.N + r12;
                                    this.N = i4;
                                    if (i4 == i2) {
                                        this.N = i3;
                                        this.f.request(i2);
                                    }
                                }
                                try {
                                    Stream<? extends R> streamApply = this.b.apply(tPoll);
                                    Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                                    Stream<? extends R> stream = streamApply;
                                    it2 = stream.iterator();
                                    if (it2.hasNext()) {
                                        this.m = it2;
                                        this.C = stream;
                                    } else {
                                        it2 = null;
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    d(oofVar, th);
                                }
                            }
                            if (it2 == null && j3 != j4) {
                                try {
                                    Object obj = (R) it2.next();
                                    Objects.requireNonNull(obj, "The Stream.Iterator returned a null value");
                                    if (!this.F) {
                                        oofVar.onNext(obj);
                                        j3++;
                                        if (!this.F) {
                                            try {
                                                if (!it2.hasNext()) {
                                                    try {
                                                        a();
                                                        it2 = null;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        it2 = null;
                                                        fz4.throwIfFatal(th);
                                                        d(oofVar, th);
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    fz4.throwIfFatal(th4);
                                    d(oofVar, th4);
                                }
                            }
                        } catch (Throwable th5) {
                            fz4.throwIfFatal(th5);
                            d(oofVar, th5);
                        }
                    } else if (it2 == null) {
                    }
                    i3 = 0;
                    r12 = 1;
                }
                this.M = j3;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                j4 = this.d.get();
                i3 = 0;
                r12 = 1;
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.F = true;
            this.f.cancel();
            c();
        }

        public void d(oof<?> downstream, Throwable ex) {
            if (!this.L.compareAndSet(null, ex)) {
                dxd.onError(ex);
                return;
            }
            this.f.cancel();
            this.F = true;
            downstream.onError(ex);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            c();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (!this.L.compareAndSet(null, t)) {
                dxd.onError(t);
            } else {
                this.H = true;
                c();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q == 2 || this.e.offer(t)) {
                c();
            } else {
                this.f.cancel();
                onError(new qfa("Queue full?!"));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(@iya vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.Q = iRequestFusion;
                        this.e = r5dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.Q = iRequestFusion;
                        this.e = r5dVar;
                        this.a.onSubscribe(this);
                        s.request(this.c);
                        return;
                    }
                }
                this.e = new rcf(this.c);
                this.a.onSubscribe(this);
                s.request(this.c);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                c();
            }
        }
    }

    public n16(vw5<T> source, im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        this.b = source;
        this.c = mapper;
        this.d = prefetch;
    }

    public static <T, R> oof<T> subscribe(oof<? super R> downstream, im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
        return new a(downstream, mapper, prefetch);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> oofVar) {
        Stream<? extends R> stream;
        vw5<T> vw5Var = this.b;
        if (!(vw5Var instanceof sqf)) {
            vw5Var.subscribe(subscribe(oofVar, this.c, this.d));
            return;
        }
        try {
            Object obj = ((sqf) vw5Var).get();
            if (obj != null) {
                Stream<? extends R> streamApply = this.c.apply(obj);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                stream = streamApply;
            } else {
                stream = null;
            }
            if (stream != null) {
                g26.subscribeStream(oofVar, stream);
            } else {
                os4.complete(oofVar);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, oofVar);
        }
    }
}
