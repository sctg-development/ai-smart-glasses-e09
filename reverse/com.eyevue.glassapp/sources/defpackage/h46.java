package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class h46<T> extends n1<T, T> {
    public final long c;
    public final j8 d;
    public final bn0 e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bn0.values().length];
            a = iArr;
            try {
                iArr[bn0.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bn0.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = 3240706908776709697L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public final oof<? super T> a;
        public final j8 b;
        public final bn0 c;
        public final long d;
        public final AtomicLong e = new AtomicLong();
        public final Deque<T> f = new ArrayDeque();
        public vof m;

        public b(oof<? super T> oofVar, j8 j8Var, bn0 bn0Var, long j) {
            this.a = oofVar;
            this.b = j8Var;
            this.c = bn0Var;
            this.d = j;
        }

        public void a(Deque<T> deque) {
            synchronized (deque) {
                deque.clear();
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
                    xm0.produced(this.e, j2);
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
        public void onError(Throwable th) {
            if (this.F) {
                exd.onError(th);
                return;
            }
            this.H = th;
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
                    onError(new rfa());
                    return;
                }
            }
            j8 j8Var = this.b;
            if (j8Var != null) {
                try {
                    j8Var.run();
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.m.cancel();
                    onError(th2);
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.m, vofVar)) {
                this.m = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.e, j);
                b();
            }
        }
    }

    public h46(ww5<T> ww5Var, long j, j8 j8Var, bn0 bn0Var) {
        super(ww5Var);
        this.c = j;
        this.d = j8Var;
        this.e = bn0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new b(oofVar, this.d, this.e, this.c));
    }
}
