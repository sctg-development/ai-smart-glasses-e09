package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class i46<T> extends m1<T, T> {
    public final long c;
    public final k8 d;
    public final an0 e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[an0.values().length];
            a = iArr;
            try {
                iArr[an0.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[an0.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = 3240706908776709697L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public final oof<? super T> a;
        public final k8 b;
        public final an0 c;
        public final long d;
        public final AtomicLong e = new AtomicLong();
        public final Deque<T> f = new ArrayDeque();
        public vof m;

        public b(oof<? super T> actual, k8 onOverflow, an0 strategy, long bufferSize) {
            this.a = actual;
            this.b = onOverflow;
            this.c = strategy;
            this.d = bufferSize;
        }

        public void a(Deque<T> dq) {
            synchronized (dq) {
                dq.clear();
            }
        }

        public void b() {
            boolean zIsEmpty;
            T tPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Deque<T> deque = this.f;
            oof<? super T> oofVar = this.a;
            int iAddAndGet = 1;
            do {
                long j = this.e.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.C) {
                        a(deque);
                        return;
                    }
                    boolean z = this.F;
                    synchronized (deque) {
                        tPoll = deque.poll();
                    }
                    boolean z2 = tPoll == null;
                    if (z) {
                        Throwable th = this.H;
                        if (th != null) {
                            a(deque);
                            oofVar.onError(th);
                            return;
                        } else if (z2) {
                            oofVar.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(tPoll);
                    j2++;
                }
                if (j2 == j) {
                    if (this.C) {
                        a(deque);
                        return;
                    }
                    boolean z3 = this.F;
                    synchronized (deque) {
                        zIsEmpty = deque.isEmpty();
                    }
                    if (z3) {
                        Throwable th2 = this.H;
                        if (th2 != null) {
                            a(deque);
                            oofVar.onError(th2);
                            return;
                        } else if (zIsEmpty) {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.e, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.C = true;
            this.m.cancel();
            if (getAndIncrement() == 0) {
                a(this.f);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.F = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.F) {
                dxd.onError(t);
                return;
            }
            this.H = t;
            this.F = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            boolean z;
            boolean z2;
            if (this.F) {
                return;
            }
            Deque<T> deque = this.f;
            synchronized (deque) {
                try {
                    z = false;
                    if (deque.size() == this.d) {
                        int i = a.a[this.c.ordinal()];
                        z2 = true;
                        if (i == 1) {
                            deque.pollLast();
                            deque.offer(t);
                        } else if (i == 2) {
                            deque.poll();
                            deque.offer(t);
                        }
                        z2 = false;
                        z = true;
                    } else {
                        deque.offer(t);
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                if (!z2) {
                    b();
                    return;
                } else {
                    this.m.cancel();
                    onError(new qfa());
                    return;
                }
            }
            k8 k8Var = this.b;
            if (k8Var != null) {
                try {
                    k8Var.run();
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    this.m.cancel();
                    onError(th2);
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.m, s)) {
                this.m = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.e, n);
                b();
            }
        }
    }

    public i46(vw5<T> source, long bufferSize, k8 onOverflow, an0 strategy) {
        super(source);
        this.c = bufferSize;
        this.d = onOverflow;
        this.e = strategy;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new b(s, this.d, this.e, this.c));
    }
}
