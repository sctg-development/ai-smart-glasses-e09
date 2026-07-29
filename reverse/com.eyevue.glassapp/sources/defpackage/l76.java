package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class l76<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final int f;
    public final boolean m;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -5677354903406201275L;
        public final AtomicLong C = new AtomicLong();
        public volatile boolean F;
        public volatile boolean H;
        public Throwable L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public final ucf<Object> e;
        public final boolean f;
        public vof m;

        public a(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
            this.e = new ucf<>(i);
            this.f = z;
        }

        public boolean a(boolean z, boolean z2, oof<? super T> oofVar, boolean z3) {
            if (this.F) {
                this.e.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.L;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.L;
            if (th2 != null) {
                this.e.clear();
                oofVar.onError(th2);
                return true;
            }
            if (!z2) {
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
            ucf<Object> ucfVar = this.e;
            boolean z = this.f;
            TimeUnit timeUnit = this.c;
            d6e d6eVar = this.d;
            long j = this.b;
            int iAddAndGet = 1;
            do {
                long j2 = this.C.get();
                long j3 = 0;
                while (j3 != j2) {
                    boolean z2 = this.H;
                    Long l = (Long) ucfVar.peek();
                    boolean z3 = l == null;
                    boolean z4 = (z3 || l.longValue() <= d6eVar.now(timeUnit) - j) ? z3 : true;
                    if (a(z2, z4, oofVar, z)) {
                        return;
                    }
                    if (z4) {
                        break;
                    }
                    ucfVar.poll();
                    oofVar.onNext(ucfVar.poll());
                    j3++;
                }
                if (j3 != 0) {
                    xm0.produced(this.C, j3);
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
        public void onError(Throwable th) {
            this.L = th;
            this.H = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.e.offer(Long.valueOf(this.d.now(this.c)), t);
            b();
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
                xm0.add(this.C, j);
                b();
            }
        }
    }

    public l76(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar, int i, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = i;
        this.m = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e, this.f, this.m));
    }
}
