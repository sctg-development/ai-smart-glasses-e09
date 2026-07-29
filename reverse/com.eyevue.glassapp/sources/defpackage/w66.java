package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class w66<T> extends pxe<Boolean> implements mo6<Boolean> {
    public final p1d<? extends T> a;
    public final p1d<? extends T> b;
    public final iz0<? super T, ? super T> c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements p84, u66.b {
        private static final long serialVersionUID = -6178010334400373240L;
        public final m1f<? super Boolean> a;
        public final iz0<? super T, ? super T> b;
        public final u66.c<T> c;
        public final u66.c<T> d;
        public final nb0 e = new nb0();
        public T f;
        public T m;

        public a(m1f<? super Boolean> m1fVar, int i, iz0<? super T, ? super T> iz0Var) {
            this.a = m1fVar;
            this.b = iz0Var;
            this.c = new u66.c<>(this, i);
            this.d = new u66.c<>(this, i);
        }

        public void a() {
            this.c.cancel();
            this.c.a();
            this.d.cancel();
            this.d.a();
        }

        public void b(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
            p1dVar.subscribe(this.c);
            p1dVar2.subscribe(this.d);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.d.cancel();
            if (getAndIncrement() == 0) {
                this.c.a();
                this.d.a();
            }
        }

        @Override // u66.b
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                fxe<T> fxeVar = this.c.e;
                fxe<T> fxeVar2 = this.d.e;
                if (fxeVar != null && fxeVar2 != null) {
                    while (true) {
                        if (isDisposed()) {
                            this.c.a();
                            this.d.a();
                            return;
                        }
                        if (this.e.get() != null) {
                            a();
                            this.a.onError(this.e.terminate());
                            return;
                        }
                        boolean z = this.c.f;
                        T tPoll = this.f;
                        if (tPoll == null) {
                            try {
                                tPoll = fxeVar.poll();
                                this.f = tPoll;
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                a();
                                this.e.addThrowable(th);
                                this.a.onError(this.e.terminate());
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.d.f;
                        T tPoll2 = this.m;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = fxeVar2.poll();
                                this.m = tPoll2;
                            } catch (Throwable th2) {
                                ez4.throwIfFatal(th2);
                                a();
                                this.e.addThrowable(th2);
                                this.a.onError(this.e.terminate());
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
                            ez4.throwIfFatal(th3);
                            a();
                            this.e.addThrowable(th3);
                            this.a.onError(this.e.terminate());
                            return;
                        }
                    }
                } else if (isDisposed()) {
                    this.c.a();
                    this.d.a();
                    return;
                } else if (this.e.get() != null) {
                    a();
                    this.a.onError(this.e.terminate());
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // u66.b
        public void innerError(Throwable th) {
            if (this.e.addThrowable(th)) {
                drain();
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == cpf.CANCELLED;
        }
    }

    public w66(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, iz0<? super T, ? super T> iz0Var, int i) {
        this.a = p1dVar;
        this.b = p1dVar2;
        this.c = iz0Var;
        this.d = i;
    }

    @Override // defpackage.mo6
    public ww5<Boolean> fuseToFlowable() {
        return exd.onAssembly(new u66(this.a, this.b, this.c, this.d));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        a aVar = new a(m1fVar, this.d, this.c);
        m1fVar.onSubscribe(aVar);
        aVar.b(this.a, this.b);
    }
}
