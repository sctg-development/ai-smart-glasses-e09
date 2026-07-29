package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class x66<T> extends oxe<Boolean> implements lo6<Boolean> {
    public final p1d<? extends T> a;
    public final p1d<? extends T> b;
    public final hz0<? super T, ? super T> c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements o84, v66.b {
        private static final long serialVersionUID = -6178010334400373240L;
        public final l1f<? super Boolean> a;
        public final hz0<? super T, ? super T> b;
        public final v66.c<T> c;
        public final v66.c<T> d;
        public final mb0 e = new mb0();
        public T f;
        public T m;

        public a(l1f<? super Boolean> actual, int prefetch, hz0<? super T, ? super T> comparer) {
            this.a = actual;
            this.b = comparer;
            this.c = new v66.c<>(this, prefetch);
            this.d = new v66.c<>(this, prefetch);
        }

        public void a() {
            this.c.cancel();
            this.c.a();
            this.d.cancel();
            this.d.a();
        }

        public void b(p1d<? extends T> source1, p1d<? extends T> source2) {
            source1.subscribe(this.c);
            source2.subscribe(this.d);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.cancel();
            this.d.cancel();
            this.e.tryTerminateAndReport();
            if (getAndIncrement() == 0) {
                this.c.a();
                this.d.a();
            }
        }

        @Override // v66.b
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                exe<T> exeVar = this.c.e;
                exe<T> exeVar2 = this.d.e;
                if (exeVar != null && exeVar2 != null) {
                    while (true) {
                        if (isDisposed()) {
                            this.c.a();
                            this.d.a();
                            return;
                        }
                        if (this.e.get() != null) {
                            a();
                            this.e.tryTerminateConsumer(this.a);
                            return;
                        }
                        boolean z = this.c.f;
                        T tPoll = this.f;
                        if (tPoll == null) {
                            try {
                                tPoll = exeVar.poll();
                                this.f = tPoll;
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                a();
                                this.e.tryAddThrowableOrReport(th);
                                this.e.tryTerminateConsumer(this.a);
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.d.f;
                        T tPoll2 = this.m;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = exeVar2.poll();
                                this.m = tPoll2;
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                a();
                                this.e.tryAddThrowableOrReport(th2);
                                this.e.tryTerminateConsumer(this.a);
                                return;
                            }
                        }
                        boolean z4 = tPoll2 == null;
                        if (z && z3 && z2 && z4) {
                            this.a.onSuccess(Boolean.TRUE);
                            return;
                        }
                        if (z && z3 && z2 != z4) {
                            a();
                            this.a.onSuccess(Boolean.FALSE);
                            return;
                        }
                        if (z2 || z4) {
                            break;
                        }
                        try {
                            if (!this.b.test(tPoll, tPoll2)) {
                                a();
                                this.a.onSuccess(Boolean.FALSE);
                                return;
                            } else {
                                this.f = null;
                                this.m = null;
                                this.c.request();
                                this.d.request();
                            }
                        } catch (Throwable th3) {
                            fz4.throwIfFatal(th3);
                            a();
                            this.e.tryAddThrowableOrReport(th3);
                            this.e.tryTerminateConsumer(this.a);
                            return;
                        }
                    }
                } else if (isDisposed()) {
                    this.c.a();
                    this.d.a();
                    return;
                } else if (this.e.get() != null) {
                    a();
                    this.e.tryTerminateConsumer(this.a);
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // v66.b
        public void innerError(Throwable t) {
            if (this.e.tryAddThrowableOrReport(t)) {
                drain();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get() == bpf.CANCELLED;
        }
    }

    public x66(p1d<? extends T> first, p1d<? extends T> second, hz0<? super T, ? super T> comparer, int prefetch) {
        this.a = first;
        this.b = second;
        this.c = comparer;
        this.d = prefetch;
    }

    @Override // defpackage.lo6
    public vw5<Boolean> fuseToFlowable() {
        return dxd.onAssembly(new v66(this.a, this.b, this.c, this.d));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        a aVar = new a(observer, this.d, this.c);
        observer.onSubscribe(aVar);
        aVar.b(this.a, this.b);
    }
}
