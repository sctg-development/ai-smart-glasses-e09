package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c96<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final boolean f;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        public vof C;
        public volatile boolean F;
        public Throwable H;
        public volatile boolean L;
        public volatile boolean M;
        public long N;
        public boolean Q;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final boolean e;
        public final AtomicReference<T> f = new AtomicReference<>();
        public final AtomicLong m = new AtomicLong();

        public a(oof<? super T> downstream, long timeout, TimeUnit unit, e6e.c worker, boolean emitLast) {
            this.a = downstream;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
            this.e = emitLast;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f;
            AtomicLong atomicLong = this.m;
            oof<? super T> oofVar = this.a;
            int iAddAndGet = 1;
            while (!this.L) {
                boolean z = this.F;
                if (z && this.H != null) {
                    atomicReference.lazySet(null);
                    oofVar.onError(this.H);
                    this.d.dispose();
                    return;
                }
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    if (z2 || !this.e) {
                        atomicReference.lazySet(null);
                        oofVar.onComplete();
                    } else {
                        T andSet = atomicReference.getAndSet(null);
                        long j = this.N;
                        if (j != atomicLong.get()) {
                            this.N = j + 1;
                            oofVar.onNext(andSet);
                            oofVar.onComplete();
                        } else {
                            oofVar.onError(new qfa("Could not emit final value due to lack of requests"));
                        }
                    }
                    this.d.dispose();
                    return;
                }
                if (z2) {
                    if (this.M) {
                        this.Q = false;
                        this.M = false;
                    }
                } else if (!this.Q || this.M) {
                    T andSet2 = atomicReference.getAndSet(null);
                    long j2 = this.N;
                    if (j2 == atomicLong.get()) {
                        this.C.cancel();
                        oofVar.onError(new qfa("Could not emit value due to lack of requests"));
                        this.d.dispose();
                        return;
                    } else {
                        oofVar.onNext(andSet2);
                        this.N = j2 + 1;
                        this.M = false;
                        this.Q = true;
                        this.d.schedule(this, this.b, this.c);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.L = true;
            this.C.cancel();
            this.d.dispose();
            if (getAndIncrement() == 0) {
                this.f.lazySet(null);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.F = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.H = t;
            this.F = true;
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.f.set(t);
            a();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.C, s)) {
                this.C = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.m, n);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.M = true;
            a();
        }
    }

    public c96(vw5<T> source, long timeout, TimeUnit unit, e6e scheduler, boolean emitLast) {
        super(source);
        this.c = timeout;
        this.d = unit;
        this.e = scheduler;
        this.f = emitLast;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e.createWorker(), this.f));
    }
}
