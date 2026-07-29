package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class v66<T> extends vw5<Boolean> {
    public final p1d<? extends T> b;
    public final p1d<? extends T> c;
    public final hz0<? super T, ? super T> d;
    public final int e;

    public static final class a<T> extends kw3<Boolean> implements b {
        private static final long serialVersionUID = -6178010334400373240L;
        public final hz0<? super T, ? super T> L;
        public final c<T> M;
        public final c<T> N;
        public final mb0 Q;
        public final AtomicInteger X;
        public T Y;
        public T Z;

        public a(oof<? super Boolean> actual, int prefetch, hz0<? super T, ? super T> comparer) {
            super(actual);
            this.L = comparer;
            this.X = new AtomicInteger();
            this.M = new c<>(this, prefetch);
            this.N = new c<>(this, prefetch);
            this.Q = new mb0();
        }

        public void a() {
            this.M.cancel();
            this.M.a();
            this.N.cancel();
            this.N.a();
        }

        public void b(p1d<? extends T> source1, p1d<? extends T> source2) {
            source1.subscribe(this.M);
            source2.subscribe(this.N);
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
            this.N.cancel();
            this.Q.tryTerminateAndReport();
            if (this.X.getAndIncrement() == 0) {
                this.M.a();
                this.N.a();
            }
        }

        @Override // v66.b
        public void drain() {
            if (this.X.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                exe<T> exeVar = this.M.e;
                exe<T> exeVar2 = this.N.e;
                if (exeVar != null && exeVar2 != null) {
                    while (true) {
                        if (isCancelled()) {
                            this.M.a();
                            this.N.a();
                            return;
                        }
                        if (this.Q.get() != null) {
                            a();
                            this.Q.tryTerminateConsumer(this.a);
                            return;
                        }
                        boolean z = this.M.f;
                        T tPoll = this.Y;
                        if (tPoll == null) {
                            try {
                                tPoll = exeVar.poll();
                                this.Y = tPoll;
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                a();
                                this.Q.tryAddThrowableOrReport(th);
                                this.Q.tryTerminateConsumer(this.a);
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.N.f;
                        T tPoll2 = this.Z;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = exeVar2.poll();
                                this.Z = tPoll2;
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                a();
                                this.Q.tryAddThrowableOrReport(th2);
                                this.Q.tryTerminateConsumer(this.a);
                                return;
                            }
                        }
                        boolean z4 = tPoll2 == null;
                        if (z && z3 && z2 && z4) {
                            complete(Boolean.TRUE);
                            return;
                        }
                        if (z && z3 && z2 != z4) {
                            a();
                            complete(Boolean.FALSE);
                            return;
                        }
                        if (z2 || z4) {
                            break;
                        }
                        try {
                            if (!this.L.test(tPoll, tPoll2)) {
                                a();
                                complete(Boolean.FALSE);
                                return;
                            } else {
                                this.Y = null;
                                this.Z = null;
                                this.M.request();
                                this.N.request();
                            }
                        } catch (Throwable th3) {
                            fz4.throwIfFatal(th3);
                            a();
                            this.Q.tryAddThrowableOrReport(th3);
                            this.Q.tryTerminateConsumer(this.a);
                            return;
                        }
                    }
                } else if (isCancelled()) {
                    this.M.a();
                    this.N.a();
                    return;
                } else if (this.Q.get() != null) {
                    a();
                    this.Q.tryTerminateConsumer(this.a);
                    return;
                }
                iAddAndGet = this.X.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // v66.b
        public void innerError(Throwable t) {
            if (this.Q.tryAddThrowableOrReport(t)) {
                drain();
            }
        }
    }

    public interface b {
        void drain();

        void innerError(Throwable ex);
    }

    public static final class c<T> extends AtomicReference<vof> implements u76<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        public final b a;
        public final int b;
        public final int c;
        public long d;
        public volatile exe<T> e;
        public volatile boolean f;
        public int m;

        public c(b parent, int prefetch) {
            this.a = parent;
            this.c = prefetch - (prefetch >> 2);
            this.b = prefetch;
        }

        public void a() {
            exe<T> exeVar = this.e;
            if (exeVar != null) {
                exeVar.clear();
            }
        }

        public void cancel() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            this.a.drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.innerError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 0 || this.e.offer(t)) {
                this.a.drain();
            } else {
                onError(new qfa());
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.e = r5dVar;
                        this.f = true;
                        this.a.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.e = r5dVar;
                        s.request(this.b);
                        return;
                    }
                }
                this.e = new rcf(this.b);
                s.request(this.b);
            }
        }

        public void request() {
            if (this.m != 1) {
                long j = this.d + 1;
                if (j < this.c) {
                    this.d = j;
                } else {
                    this.d = 0L;
                    get().request(j);
                }
            }
        }
    }

    public v66(p1d<? extends T> first, p1d<? extends T> second, hz0<? super T, ? super T> comparer, int prefetch) {
        this.b = first;
        this.c = second;
        this.d = comparer;
        this.e = prefetch;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Boolean> s) {
        a aVar = new a(s, this.e, this.d);
        s.onSubscribe(aVar);
        aVar.b(this.b, this.c);
    }
}
