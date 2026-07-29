package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class m76<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final int f;
    public final boolean m;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -5677354903406201275L;
        public final AtomicLong C = new AtomicLong();
        public volatile boolean F;
        public volatile boolean H;
        public Throwable L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final tcf<Object> e;
        public final boolean f;
        public vof m;

        public a(oof<? super T> actual, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = time;
            this.c = unit;
            this.d = scheduler;
            this.e = new tcf<>(bufferSize);
            this.f = delayError;
        }

        public boolean a(boolean d, boolean empty, oof<? super T> a, boolean delayError) {
            if (this.F) {
                this.e.clear();
                return true;
            }
            if (!d) {
                return false;
            }
            if (delayError) {
                if (!empty) {
                    return false;
                }
                Throwable th = this.L;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                return true;
            }
            Throwable th2 = this.L;
            if (th2 != null) {
                this.e.clear();
                a.onError(th2);
                return true;
            }
            if (!empty) {
                return false;
            }
            a.onComplete();
            return true;
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            tcf<Object> tcfVar = this.e;
            boolean z = this.f;
            TimeUnit timeUnit = this.c;
            e6e e6eVar = this.d;
            long j = this.b;
            int iAddAndGet = 1;
            do {
                long j2 = this.C.get();
                long j3 = 0;
                while (j3 != j2) {
                    boolean z2 = this.H;
                    Long l = (Long) tcfVar.peek();
                    boolean z3 = l == null;
                    boolean z4 = (z3 || l.longValue() <= e6eVar.now(timeUnit) - j) ? z3 : true;
                    if (a(z2, z4, oofVar, z)) {
                        return;
                    }
                    if (z4) {
                        break;
                    }
                    tcfVar.poll();
                    oofVar.onNext(tcfVar.poll());
                    j3++;
                }
                if (j3 != 0) {
                    wm0.produced(this.C, j3);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.m.cancel();
            if (getAndIncrement() == 0) {
                this.e.clear();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.L = t;
            this.H = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.e.offer(Long.valueOf(this.d.now(this.c)), t);
            b();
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
                wm0.add(this.C, n);
                b();
            }
        }
    }

    public m76(vw5<T> source, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
        super(source);
        this.c = time;
        this.d = unit;
        this.e = scheduler;
        this.f = bufferSize;
        this.m = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e, this.f, this.m));
    }
}
