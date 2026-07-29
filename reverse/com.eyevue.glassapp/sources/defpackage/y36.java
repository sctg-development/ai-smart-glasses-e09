package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y36<T> extends m1<T, T> {
    public final nw9<? extends T> c;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof {
        public static final int X = 1;
        public static final int Y = 2;
        private static final long serialVersionUID = -4592979584110982903L;
        public volatile ywe<T> C;
        public T F;
        public volatile boolean H;
        public volatile boolean L;
        public volatile int M;
        public long N;
        public int Q;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final C0786a<T> c = new C0786a<>(this);
        public final mb0 d = new mb0();
        public final AtomicLong e = new AtomicLong();
        public final int f;
        public final int m;

        /* JADX INFO: renamed from: y36$a$a, reason: collision with other inner class name */
        public static final class C0786a<T> extends AtomicReference<o84> implements yv9<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<T> a;

            public C0786a(a<T> parent) {
                this.a = parent;
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.d();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.e(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(T t) {
                this.a.f(t);
            }
        }

        public a(oof<? super T> downstream) {
            this.a = downstream;
            int iBufferSize = vw5.bufferSize();
            this.f = iBufferSize;
            this.m = iBufferSize - (iBufferSize >> 2);
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            oof<? super T> oofVar = this.a;
            long j = this.N;
            int i = this.Q;
            int i2 = this.m;
            int i3 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.e.get();
                while (j != j2) {
                    if (this.H) {
                        this.F = null;
                        this.C = null;
                        return;
                    }
                    if (this.d.get() != null) {
                        this.F = null;
                        this.C = null;
                        this.d.tryTerminateConsumer(this.a);
                        return;
                    }
                    int i4 = this.M;
                    if (i4 == i3) {
                        T t = this.F;
                        this.F = null;
                        this.M = 2;
                        oofVar.onNext(t);
                        j++;
                    } else {
                        boolean z = this.L;
                        ywe<T> yweVar = this.C;
                        a06 a06VarPoll = yweVar != null ? yweVar.poll() : null;
                        boolean z2 = a06VarPoll == null;
                        if (z && z2 && i4 == 2) {
                            this.C = null;
                            oofVar.onComplete();
                            return;
                        } else {
                            if (z2) {
                                break;
                            }
                            oofVar.onNext(a06VarPoll);
                            j++;
                            i++;
                            if (i == i2) {
                                this.b.get().request(i2);
                                i = 0;
                            }
                            i3 = 1;
                        }
                    }
                }
                if (j == j2) {
                    if (this.H) {
                        this.F = null;
                        this.C = null;
                        return;
                    }
                    if (this.d.get() != null) {
                        this.F = null;
                        this.C = null;
                        this.d.tryTerminateConsumer(this.a);
                        return;
                    }
                    boolean z3 = this.L;
                    ywe<T> yweVar2 = this.C;
                    boolean z4 = yweVar2 == null || yweVar2.isEmpty();
                    if (z3 && z4 && this.M == 2) {
                        this.C = null;
                        oofVar.onComplete();
                        return;
                    }
                }
                this.N = j;
                this.Q = i;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i3 = 1;
                }
            }
        }

        public ywe<T> c() {
            ywe<T> yweVar = this.C;
            if (yweVar != null) {
                return yweVar;
            }
            rcf rcfVar = new rcf(vw5.bufferSize());
            this.C = rcfVar;
            return rcfVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            bpf.cancel(this.b);
            c94.dispose(this.c);
            this.d.tryTerminateAndReport();
            if (getAndIncrement() == 0) {
                this.C = null;
                this.F = null;
            }
        }

        public void d() {
            this.M = 2;
            a();
        }

        public void e(Throwable ex) {
            if (this.d.tryAddThrowableOrReport(ex)) {
                bpf.cancel(this.b);
                a();
            }
        }

        public void f(T value) {
            if (compareAndSet(0, 1)) {
                long j = this.N;
                if (this.e.get() != j) {
                    this.N = j + 1;
                    this.a.onNext(value);
                    this.M = 2;
                } else {
                    this.F = value;
                    this.M = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.F = value;
                this.M = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable ex) {
            if (this.d.tryAddThrowableOrReport(ex)) {
                c94.dispose(this.c);
                a();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.N;
                if (this.e.get() != j) {
                    ywe<T> yweVar = this.C;
                    if (yweVar == null || yweVar.isEmpty()) {
                        this.N = j + 1;
                        this.a.onNext(t);
                        int i = this.Q + 1;
                        if (i == this.m) {
                            this.Q = 0;
                            this.b.get().request(i);
                        } else {
                            this.Q = i;
                        }
                    } else {
                        yweVar.offer(t);
                    }
                } else {
                    c().offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this.b, s, this.f);
        }

        @Override // defpackage.vof
        public void request(long n) {
            wm0.add(this.e, n);
            a();
        }
    }

    public y36(vw5<T> source, nw9<? extends T> other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> subscriber) {
        a aVar = new a(subscriber);
        subscriber.onSubscribe(aVar);
        this.b.subscribe((u76) aVar);
        this.c.subscribe(aVar.c);
    }
}
