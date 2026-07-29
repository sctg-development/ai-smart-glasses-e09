package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class q86<T> extends m1<T, T> {
    public final boolean C;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final e6e f;
    public final int m;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -5677354903406201275L;
        public vof C;
        public final AtomicLong F = new AtomicLong();
        public volatile boolean H;
        public volatile boolean L;
        public Throwable M;
        public final oof<? super T> a;
        public final long b;
        public final long c;
        public final TimeUnit d;
        public final e6e e;
        public final tcf<Object> f;
        public final boolean m;

        public a(oof<? super T> actual, long count, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = count;
            this.c = time;
            this.d = unit;
            this.e = scheduler;
            this.f = new tcf<>(bufferSize);
            this.m = delayError;
        }

        public boolean a(boolean empty, oof<? super T> a, boolean delayError) {
            if (this.H) {
                this.f.clear();
                return true;
            }
            if (delayError) {
                if (!empty) {
                    return false;
                }
                Throwable th = this.M;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                return true;
            }
            Throwable th2 = this.M;
            if (th2 != null) {
                this.f.clear();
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
            tcf<Object> tcfVar = this.f;
            boolean z = this.m;
            int iAddAndGet = 1;
            do {
                if (this.L) {
                    if (a(tcfVar.isEmpty(), oofVar, z)) {
                        return;
                    }
                    long j = this.F.get();
                    long j2 = 0;
                    while (true) {
                        if (a(tcfVar.peek() == null, oofVar, z)) {
                            return;
                        }
                        if (j == j2) {
                            if (j2 == 0) {
                                break;
                            }
                            wm0.produced(this.F, j2);
                            break;
                        } else {
                            tcfVar.poll();
                            oofVar.onNext(tcfVar.poll());
                            j2++;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void c(long now, tcf<Object> q) {
            long j = this.c;
            long j2 = this.b;
            boolean z = j2 == Long.MAX_VALUE;
            while (!q.isEmpty()) {
                if (((Long) q.peek()).longValue() >= now - j && (z || (q.size() >> 1) <= j2)) {
                    return;
                }
                q.poll();
                q.poll();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.C.cancel();
            if (getAndIncrement() == 0) {
                this.f.clear();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            c(this.e.now(this.d), this.f);
            this.L = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.m) {
                c(this.e.now(this.d), this.f);
            }
            this.M = t;
            this.L = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            tcf<Object> tcfVar = this.f;
            long jNow = this.e.now(this.d);
            tcfVar.offer(Long.valueOf(jNow), t);
            c(jNow, tcfVar);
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
                wm0.add(this.F, n);
                b();
            }
        }
    }

    public q86(vw5<T> source, long count, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
        super(source);
        this.c = count;
        this.d = time;
        this.e = unit;
        this.f = scheduler;
        this.m = bufferSize;
        this.C = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e, this.f, this.m, this.C));
    }
}
