package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class u66<T> extends ww5<Boolean> {
    public final p1d<? extends T> b;
    public final p1d<? extends T> c;
    public final iz0<? super T, ? super T> d;
    public final int e;

    public static final class a<T> extends lw3<Boolean> implements b {
        private static final long serialVersionUID = -6178010334400373240L;
        public final iz0<? super T, ? super T> L;
        public final c<T> M;
        public final c<T> N;
        public final nb0 Q;
        public final AtomicInteger X;
        public T Y;
        public T Z;

        public a(oof<? super Boolean> oofVar, int i, iz0<? super T, ? super T> iz0Var) {
            super(oofVar);
            this.L = iz0Var;
            this.X = new AtomicInteger();
            this.M = new c<>(this, i);
            this.N = new c<>(this, i);
            this.Q = new nb0();
        }

        public void a() {
            this.M.cancel();
            this.M.a();
            this.N.cancel();
            this.N.a();
        }

        public void b(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2) {
            p1dVar.subscribe(this.M);
            p1dVar2.subscribe(this.N);
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
            this.N.cancel();
            if (this.X.getAndIncrement() == 0) {
                this.M.a();
                this.N.a();
            }
        }

        @Override // u66.b
        public void drain() {
            if (this.X.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                fxe<T> fxeVar = this.M.e;
                fxe<T> fxeVar2 = this.N.e;
                if (fxeVar != null && fxeVar2 != null) {
                    while (true) {
                        if (isCancelled()) {
                            this.M.a();
                            this.N.a();
                            return;
                        }
                        if (this.Q.get() != null) {
                            a();
                            this.a.onError(this.Q.terminate());
                            return;
                        }
                        boolean z = this.M.f;
                        T tPoll = this.Y;
                        if (tPoll == null) {
                            try {
                                tPoll = fxeVar.poll();
                                this.Y = tPoll;
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                a();
                                this.Q.addThrowable(th);
                                this.a.onError(this.Q.terminate());
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.N.f;
                        T tPoll2 = this.Z;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = fxeVar2.poll();
                                this.Z = tPoll2;
                            } catch (Throwable th2) {
                                ez4.throwIfFatal(th2);
                                a();
                                this.Q.addThrowable(th2);
                                this.a.onError(this.Q.terminate());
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
                            ez4.throwIfFatal(th3);
                            a();
                            this.Q.addThrowable(th3);
                            this.a.onError(this.Q.terminate());
                            return;
                        }
                    }
                } else if (isCancelled()) {
                    this.M.a();
                    this.N.a();
                    return;
                } else if (this.Q.get() != null) {
                    a();
                    this.a.onError(this.Q.terminate());
                    return;
                }
                iAddAndGet = this.X.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // u66.b
        public void innerError(Throwable th) {
            if (this.Q.addThrowable(th)) {
                drain();
            } else {
                exd.onError(th);
            }
        }
    }

    public interface b {
        void drain();

        void innerError(Throwable th);
    }

    public static final class c<T> extends AtomicReference<vof> implements v76<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        public final b a;
        public final int b;
        public final int c;
        public long d;
        public volatile fxe<T> e;
        public volatile boolean f;
        public int m;

        public c(b bVar, int i) {
            this.a = bVar;
            this.c = i - (i >> 2);
            this.b = i;
        }

        public void a() {
            fxe<T> fxeVar = this.e;
            if (fxeVar != null) {
                fxeVar.clear();
            }
        }

        public void cancel() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            this.a.drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.innerError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 0 || this.e.offer(t)) {
                this.a.drain();
            } else {
                onError(new rfa());
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.e = s5dVar;
                        this.f = true;
                        this.a.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.e = s5dVar;
                        vofVar.request(this.b);
                        return;
                    }
                }
                this.e = new scf(this.b);
                vofVar.request(this.b);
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

    public u66(p1d<? extends T> p1dVar, p1d<? extends T> p1dVar2, iz0<? super T, ? super T> iz0Var, int i) {
        this.b = p1dVar;
        this.c = p1dVar2;
        this.d = iz0Var;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Boolean> oofVar) {
        a aVar = new a(oofVar, this.e, this.d);
        oofVar.onSubscribe(aVar);
        aVar.b(this.b, this.c);
    }
}
