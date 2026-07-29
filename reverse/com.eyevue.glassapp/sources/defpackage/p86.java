package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class p86<T> extends n1<T, T> {
    public final boolean C;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final d6e f;
    public final int m;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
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
        public final d6e e;
        public final ucf<Object> f;
        public final boolean m;

        public a(oof<? super T> oofVar, long j, long j2, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
            this.a = oofVar;
            this.b = j;
            this.c = j2;
            this.d = timeUnit;
            this.e = d6eVar;
            this.f = new ucf<>(i);
            this.m = z;
        }

        public boolean a(boolean z, oof<? super T> oofVar, boolean z2) {
            if (this.H) {
                this.f.clear();
                return true;
            }
            if (z2) {
                if (!z) {
                    return false;
                }
                Throwable th = this.M;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.M;
            if (th2 != null) {
                this.f.clear();
                oofVar.onError(th2);
                return true;
            }
            if (!z) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            ucf<Object> ucfVar = this.f;
            boolean z = this.m;
            int iAddAndGet = 1;
            do {
                if (this.L) {
                    if (a(ucfVar.isEmpty(), oofVar, z)) {
                        return;
                    }
                    long j = this.F.get();
                    long j2 = 0;
                    while (true) {
                        if (a(ucfVar.peek() == null, oofVar, z)) {
                            return;
                        }
                        if (j == j2) {
                            if (j2 == 0) {
                                break;
                            }
                            xm0.produced(this.F, j2);
                            break;
                        } else {
                            ucfVar.poll();
                            oofVar.onNext(ucfVar.poll());
                            j2++;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void c(long j, ucf<Object> ucfVar) {
            long j2 = this.c;
            long j3 = this.b;
            boolean z = j3 == Long.MAX_VALUE;
            while (!ucfVar.isEmpty()) {
                if (((Long) ucfVar.peek()).longValue() >= j - j2 && (z || (ucfVar.size() >> 1) <= j3)) {
                    return;
                }
                ucfVar.poll();
                ucfVar.poll();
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
        public void onError(Throwable th) {
            if (this.m) {
                c(this.e.now(this.d), this.f);
            }
            this.M = th;
            this.L = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            ucf<Object> ucfVar = this.f;
            long jNow = this.e.now(this.d);
            ucfVar.offer(Long.valueOf(jNow), t);
            c(jNow, ucfVar);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.C, vofVar)) {
                this.C = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.F, j);
                b();
            }
        }
    }

    public p86(ww5<T> ww5Var, long j, long j2, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.f = d6eVar;
        this.m = i;
        this.C = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e, this.f, this.m, this.C));
    }
}
