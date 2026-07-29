package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class xdb<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final int e;
    public final boolean f;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = -5677354903406201275L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public final ucf<Object> e;
        public final boolean f;
        public p84 m;

        public a(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
            this.e = new ucf<>(i);
            this.f = z;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super T> vgbVar = this.a;
            ucf<Object> ucfVar = this.e;
            boolean z = this.f;
            TimeUnit timeUnit = this.c;
            d6e d6eVar = this.d;
            long j = this.b;
            int iAddAndGet = 1;
            while (!this.C) {
                boolean z2 = this.F;
                Long l = (Long) ucfVar.peek();
                boolean z3 = l == null;
                long jNow = d6eVar.now(timeUnit);
                if (!z3 && l.longValue() > jNow - j) {
                    z3 = true;
                }
                if (z2) {
                    if (!z) {
                        Throwable th = this.H;
                        if (th != null) {
                            this.e.clear();
                            vgbVar.onError(th);
                            return;
                        } else if (z3) {
                            vgbVar.onComplete();
                            return;
                        }
                    } else if (z3) {
                        Throwable th2 = this.H;
                        if (th2 != null) {
                            vgbVar.onError(th2);
                            return;
                        } else {
                            vgbVar.onComplete();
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
                    ucfVar.poll();
                    vgbVar.onNext(ucfVar.poll());
                }
            }
            this.e.clear();
        }

        @Override // defpackage.p84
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.F = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.H = th;
            this.F = true;
            a();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.e.offer(Long.valueOf(this.d.now(this.c)), t);
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.m, p84Var)) {
                this.m = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public xdb(eeb<T> eebVar, long j, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = i;
        this.f = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d, this.e, this.f));
    }
}
