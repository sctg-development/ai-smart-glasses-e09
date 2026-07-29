package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class v96<T> extends n1<T, ww5<T>> {
    public final long c;
    public final long d;
    public final int e;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = -2365647875069161133L;
        public final oof<? super ww5<T>> a;
        public final long b;
        public final AtomicBoolean c;
        public final int d;
        public long e;
        public vof f;
        public f1h<T> m;

        public a(oof<? super ww5<T>> oofVar, long j, int i) {
            super(1);
            this.a = oofVar;
            this.b = j;
            this.c = new AtomicBoolean();
            this.d = i;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.c.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            f1h<T> f1hVar = this.m;
            if (f1hVar != null) {
                this.m = null;
                f1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            f1h<T> f1hVar = this.m;
            if (f1hVar != null) {
                this.m = null;
                f1hVar.onError(th);
            }
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.e;
            f1h<T> f1hVarCreate = this.m;
            if (j == 0) {
                getAndIncrement();
                f1hVarCreate = f1h.create(this.d, this);
                this.m = f1hVarCreate;
                this.a.onNext(f1hVarCreate);
            }
            long j2 = j + 1;
            f1hVarCreate.onNext(t);
            if (j2 != this.b) {
                this.e = j2;
                return;
            }
            this.e = 0L;
            this.m = null;
            f1hVarCreate.onComplete();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                this.f.request(xm0.multiplyCap(this.b, j));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f.cancel();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = 2428527070996323976L;
        public final AtomicLong C;
        public final AtomicInteger F;
        public final int H;
        public long L;
        public long M;
        public vof N;
        public volatile boolean Q;
        public Throwable X;
        public volatile boolean Y;
        public final oof<? super ww5<T>> a;
        public final ucf<f1h<T>> b;
        public final long c;
        public final long d;
        public final ArrayDeque<f1h<T>> e;
        public final AtomicBoolean f;
        public final AtomicBoolean m;

        public b(oof<? super ww5<T>> oofVar, long j, long j2, int i) {
            super(1);
            this.a = oofVar;
            this.c = j;
            this.d = j2;
            this.b = new ucf<>(i);
            this.e = new ArrayDeque<>();
            this.f = new AtomicBoolean();
            this.m = new AtomicBoolean();
            this.C = new AtomicLong();
            this.F = new AtomicInteger();
            this.H = i;
        }

        public boolean a(boolean z, boolean z2, oof<?> oofVar, ucf<?> ucfVar) {
            if (this.Y) {
                ucfVar.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.X;
            if (th != null) {
                ucfVar.clear();
                oofVar.onError(th);
                return true;
            }
            if (!z2) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        public void b() {
            if (this.F.getAndIncrement() != 0) {
                return;
            }
            oof<? super ww5<T>> oofVar = this.a;
            ucf<f1h<T>> ucfVar = this.b;
            int iAddAndGet = 1;
            do {
                long j = this.C.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.Q;
                    f1h<T> f1hVarPoll = ucfVar.poll();
                    boolean z2 = f1hVarPoll == null;
                    if (a(z, z2, oofVar, ucfVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(f1hVarPoll);
                    j2++;
                }
                if (j2 == j && a(this.Q, ucfVar.isEmpty(), oofVar, ucfVar)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.C.addAndGet(-j2);
                }
                iAddAndGet = this.F.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.Y = true;
            if (this.f.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            Iterator<f1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.e.clear();
            this.Q = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.Q) {
                exd.onError(th);
                return;
            }
            Iterator<f1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.e.clear();
            this.X = th;
            this.Q = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q) {
                return;
            }
            long j = this.L;
            if (j == 0 && !this.Y) {
                getAndIncrement();
                f1h<T> f1hVarCreate = f1h.create(this.H, this);
                this.e.offer(f1hVarCreate);
                this.b.offer(f1hVarCreate);
                b();
            }
            long j2 = j + 1;
            Iterator<f1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            long j3 = this.M + 1;
            if (j3 == this.c) {
                this.M = j3 - this.d;
                f1h<T> f1hVarPoll = this.e.poll();
                if (f1hVarPoll != null) {
                    f1hVarPoll.onComplete();
                }
            } else {
                this.M = j3;
            }
            if (j2 == this.d) {
                this.L = 0L;
            } else {
                this.L = j2;
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.N, vofVar)) {
                this.N = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.C, j);
                if (this.m.get() || !this.m.compareAndSet(false, true)) {
                    this.N.request(xm0.multiplyCap(this.d, j));
                } else {
                    this.N.request(xm0.addCap(this.c, xm0.multiplyCap(this.d, j - 1)));
                }
                b();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.N.cancel();
            }
        }
    }

    public static final class c<T> extends AtomicInteger implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = -8792836352386833856L;
        public vof C;
        public f1h<T> F;
        public final oof<? super ww5<T>> a;
        public final long b;
        public final long c;
        public final AtomicBoolean d;
        public final AtomicBoolean e;
        public final int f;
        public long m;

        public c(oof<? super ww5<T>> oofVar, long j, long j2, int i) {
            super(1);
            this.a = oofVar;
            this.b = j;
            this.c = j2;
            this.d = new AtomicBoolean();
            this.e = new AtomicBoolean();
            this.f = i;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            f1h<T> f1hVar = this.F;
            if (f1hVar != null) {
                this.F = null;
                f1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            f1h<T> f1hVar = this.F;
            if (f1hVar != null) {
                this.F = null;
                f1hVar.onError(th);
            }
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.m;
            f1h<T> f1hVarCreate = this.F;
            if (j == 0) {
                getAndIncrement();
                f1hVarCreate = f1h.create(this.f, this);
                this.F = f1hVarCreate;
                this.a.onNext(f1hVarCreate);
            }
            long j2 = j + 1;
            if (f1hVarCreate != null) {
                f1hVarCreate.onNext(t);
            }
            if (j2 == this.b) {
                this.F = null;
                f1hVarCreate.onComplete();
            }
            if (j2 == this.c) {
                this.m = 0L;
            } else {
                this.m = j2;
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.C, vofVar)) {
                this.C = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                if (this.e.get() || !this.e.compareAndSet(false, true)) {
                    this.C.request(xm0.multiplyCap(this.c, j));
                } else {
                    this.C.request(xm0.addCap(xm0.multiplyCap(this.b, j), xm0.multiplyCap(this.c - this.b, j - 1)));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.C.cancel();
            }
        }
    }

    public v96(ww5<T> ww5Var, long j, long j2, int i) {
        super(ww5Var);
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super ww5<T>> oofVar) {
        long j = this.d;
        long j2 = this.c;
        if (j == j2) {
            this.b.subscribe((v76) new a(oofVar, this.c, this.e));
        } else if (j > j2) {
            this.b.subscribe((v76) new c(oofVar, this.c, this.d, this.e));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c, this.d, this.e));
        }
    }
}
