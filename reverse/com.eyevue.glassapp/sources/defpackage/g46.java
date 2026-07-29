package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class g46<T> extends m1<T, T> {
    public final int c;
    public final boolean d;
    public final boolean e;
    public final k8 f;

    public static final class a<T> extends pt0<T> implements u76<T> {
        private static final long serialVersionUID = -2514538129242366402L;
        public Throwable C;
        public final AtomicLong F = new AtomicLong();
        public boolean H;
        public final oof<? super T> a;
        public final ywe<T> b;
        public final boolean c;
        public final k8 d;
        public vof e;
        public volatile boolean f;
        public volatile boolean m;

        public a(oof<? super T> actual, int bufferSize, boolean unbounded, boolean delayError, k8 onOverflow) {
            this.a = actual;
            this.d = onOverflow;
            this.c = delayError;
            this.b = unbounded ? new tcf<>(bufferSize) : new rcf<>(bufferSize);
        }

        public boolean a(boolean d, boolean empty, oof<? super T> a) {
            if (this.f) {
                this.b.clear();
                return true;
            }
            if (!d) {
                return false;
            }
            if (this.c) {
                if (!empty) {
                    return false;
                }
                Throwable th = this.C;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                return true;
            }
            Throwable th2 = this.C;
            if (th2 != null) {
                this.b.clear();
                a.onError(th2);
                return true;
            }
            if (!empty) {
                return false;
            }
            a.onComplete();
            return true;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.e.cancel();
            if (this.H || getAndIncrement() != 0) {
                return;
            }
            this.b.clear();
        }

        @Override // defpackage.exe
        public void clear() {
            this.b.clear();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                ywe<T> yweVar = this.b;
                oof<? super T> oofVar = this.a;
                int iAddAndGet = 1;
                while (!a(this.m, yweVar.isEmpty(), oofVar)) {
                    long j = this.F.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.m;
                        T tPoll = yweVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, oofVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(tPoll);
                        j2++;
                    }
                    if (j2 == j && a(this.m, yweVar.isEmpty(), oofVar)) {
                        return;
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.F.addAndGet(-j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.b.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.m = true;
            if (this.H) {
                this.a.onComplete();
            } else {
                drain();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.C = t;
            this.m = true;
            if (this.H) {
                this.a.onError(t);
            } else {
                drain();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b.offer(t)) {
                if (this.H) {
                    this.a.onNext(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            this.e.cancel();
            qfa qfaVar = new qfa("Buffer is full");
            try {
                this.d.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                qfaVar.initCause(th);
            }
            onError(qfaVar);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return this.b.poll();
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (this.H || !bpf.validate(n)) {
                return;
            }
            wm0.add(this.F, n);
            drain();
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            this.H = true;
            return 2;
        }
    }

    public g46(vw5<T> source, int bufferSize, boolean unbounded, boolean delayError, k8 onOverflow) {
        super(source);
        this.c = bufferSize;
        this.d = unbounded;
        this.e = delayError;
        this.f = onOverflow;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e, this.f));
    }
}
