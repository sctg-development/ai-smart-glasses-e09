package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ydb<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final int e;
    public final boolean f;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = -5677354903406201275L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final tcf<Object> e;
        public final boolean f;
        public o84 m;

        public a(wgb<? super T> actual, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = time;
            this.c = unit;
            this.d = scheduler;
            this.e = new tcf<>(bufferSize);
            this.f = delayError;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = this.a;
            tcf<Object> tcfVar = this.e;
            boolean z = this.f;
            TimeUnit timeUnit = this.c;
            e6e e6eVar = this.d;
            long j = this.b;
            int iAddAndGet = 1;
            while (!this.C) {
                boolean z2 = this.F;
                Long l = (Long) tcfVar.peek();
                boolean z3 = l == null;
                long jNow = e6eVar.now(timeUnit);
                if (!z3 && l.longValue() > jNow - j) {
                    z3 = true;
                }
                if (z2) {
                    if (!z) {
                        Throwable th = this.H;
                        if (th != null) {
                            this.e.clear();
                            wgbVar.onError(th);
                            return;
                        } else if (z3) {
                            wgbVar.onComplete();
                            return;
                        }
                    } else if (z3) {
                        Throwable th2 = this.H;
                        if (th2 != null) {
                            wgbVar.onError(th2);
                            return;
                        } else {
                            wgbVar.onComplete();
                            return;
                        }
                    }
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    tcfVar.poll();
                    wgbVar.onNext(tcfVar.poll());
                }
            }
            this.e.clear();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.C) {
                return;
            }
            this.C = true;
            this.m.dispose();
            if (getAndIncrement() == 0) {
                this.e.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.F = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.H = t;
            this.F = true;
            a();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.e.offer(Long.valueOf(this.d.now(this.c)), t);
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.m, d)) {
                this.m = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public ydb(deb<T> source, long time, TimeUnit unit, e6e scheduler, int bufferSize, boolean delayError) {
        super(source);
        this.b = time;
        this.c = unit;
        this.d = scheduler;
        this.e = bufferSize;
        this.f = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d, this.e, this.f));
    }
}
