package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class w96<T> extends m1<T, vw5<T>> {
    public final long c;
    public final long d;
    public final int e;

    public static final class a<T> extends AtomicInteger implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = -2365647875069161133L;
        public final oof<? super vw5<T>> a;
        public final long b;
        public final AtomicBoolean c;
        public final int d;
        public long e;
        public vof f;
        public g1h<T> m;

        public a(oof<? super vw5<T>> actual, long size, int bufferSize) {
            super(1);
            this.a = actual;
            this.b = size;
            this.c = new AtomicBoolean();
            this.d = bufferSize;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.c.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            g1h<T> g1hVar = this.m;
            if (g1hVar != null) {
                this.m = null;
                g1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            g1h<T> g1hVar = this.m;
            if (g1hVar != null) {
                this.m = null;
                g1hVar.onError(t);
            }
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            ca6 ca6Var;
            long j = this.e;
            g1h<T> g1hVarCreate = this.m;
            if (j == 0) {
                getAndIncrement();
                g1hVarCreate = g1h.create(this.d, this);
                this.m = g1hVarCreate;
                ca6Var = new ca6(g1hVarCreate);
                this.a.onNext(ca6Var);
            } else {
                ca6Var = null;
            }
            long j2 = j + 1;
            g1hVarCreate.onNext(t);
            if (j2 == this.b) {
                this.e = 0L;
                this.m = null;
                g1hVarCreate.onComplete();
            } else {
                this.e = j2;
            }
            if (ca6Var == null || !ca6Var.b()) {
                return;
            }
            ca6Var.b.onComplete();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                this.f.request(wm0.multiplyCap(this.b, n));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f.cancel();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements u76<T>, vof, Runnable {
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
        public final oof<? super vw5<T>> a;
        public final tcf<g1h<T>> b;
        public final long c;
        public final long d;
        public final ArrayDeque<g1h<T>> e;
        public final AtomicBoolean f;
        public final AtomicBoolean m;

        public b(oof<? super vw5<T>> actual, long size, long skip, int bufferSize) {
            super(1);
            this.a = actual;
            this.c = size;
            this.d = skip;
            this.b = new tcf<>(bufferSize);
            this.e = new ArrayDeque<>();
            this.f = new AtomicBoolean();
            this.m = new AtomicBoolean();
            this.C = new AtomicLong();
            this.F = new AtomicInteger();
            this.H = bufferSize;
        }

        public boolean a(boolean d, boolean empty, oof<?> a, tcf<?> q) {
            if (!d) {
                return false;
            }
            Throwable th = this.X;
            if (th != null) {
                q.clear();
                a.onError(th);
                return true;
            }
            if (!empty) {
                return false;
            }
            a.onComplete();
            return true;
        }

        public void b() {
            if (this.F.getAndIncrement() != 0) {
                return;
            }
            oof<? super vw5<T>> oofVar = this.a;
            tcf<g1h<T>> tcfVar = this.b;
            int iAddAndGet = 1;
            while (true) {
                if (this.Y) {
                    while (true) {
                        g1h<T> g1hVarPoll = tcfVar.poll();
                        if (g1hVarPoll == null) {
                            break;
                        } else {
                            g1hVarPoll.onComplete();
                        }
                    }
                } else {
                    long j = this.C.get();
                    long j2 = 0;
                    while (true) {
                        if (j2 != j) {
                            boolean z = this.Q;
                            g1h<T> g1hVarPoll2 = tcfVar.poll();
                            boolean z2 = g1hVarPoll2 == null;
                            if (this.Y) {
                                continue;
                            } else {
                                if (a(z, z2, oofVar, tcfVar)) {
                                    return;
                                }
                                if (!z2) {
                                    ca6 ca6Var = new ca6(g1hVarPoll2);
                                    oofVar.onNext(ca6Var);
                                    if (ca6Var.b()) {
                                        g1hVarPoll2.onComplete();
                                    }
                                    j2++;
                                }
                            }
                        }
                        if (j2 == j) {
                            if (this.Y) {
                                continue;
                            } else if (a(this.Q, tcfVar.isEmpty(), oofVar, tcfVar)) {
                                return;
                            }
                        }
                        if (j2 != 0 && j != Long.MAX_VALUE) {
                            this.C.addAndGet(-j2);
                        }
                    }
                }
                iAddAndGet = this.F.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.Y = true;
            if (this.f.compareAndSet(false, true)) {
                run();
            }
            b();
        }

        @Override // defpackage.oof
        public void onComplete() {
            Iterator<g1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.e.clear();
            this.Q = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            Iterator<g1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onError(t);
            }
            this.e.clear();
            this.X = t;
            this.Q = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            g1h<T> g1hVarCreate;
            long j = this.L;
            if (j != 0 || this.Y) {
                g1hVarCreate = null;
            } else {
                getAndIncrement();
                g1hVarCreate = g1h.create(this.H, this);
                this.e.offer(g1hVarCreate);
            }
            long j2 = j + 1;
            Iterator<g1h<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            if (g1hVarCreate != null) {
                this.b.offer(g1hVarCreate);
                b();
            }
            long j3 = this.M + 1;
            if (j3 == this.c) {
                this.M = j3 - this.d;
                g1h<T> g1hVarPoll = this.e.poll();
                if (g1hVarPoll != null) {
                    g1hVarPoll.onComplete();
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.N, s)) {
                this.N = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.C, n);
                if (this.m.get() || !this.m.compareAndSet(false, true)) {
                    this.N.request(wm0.multiplyCap(this.d, n));
                } else {
                    this.N.request(wm0.addCap(this.c, wm0.multiplyCap(this.d, n - 1)));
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

    public static final class c<T> extends AtomicInteger implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = -8792836352386833856L;
        public vof C;
        public g1h<T> F;
        public final oof<? super vw5<T>> a;
        public final long b;
        public final long c;
        public final AtomicBoolean d;
        public final AtomicBoolean e;
        public final int f;
        public long m;

        public c(oof<? super vw5<T>> actual, long size, long skip, int bufferSize) {
            super(1);
            this.a = actual;
            this.b = size;
            this.c = skip;
            this.d = new AtomicBoolean();
            this.e = new AtomicBoolean();
            this.f = bufferSize;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            g1h<T> g1hVar = this.F;
            if (g1hVar != null) {
                this.F = null;
                g1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            g1h<T> g1hVar = this.F;
            if (g1hVar != null) {
                this.F = null;
                g1hVar.onError(t);
            }
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            ca6 ca6Var;
            long j = this.m;
            g1h<T> g1hVarCreate = this.F;
            if (j == 0) {
                getAndIncrement();
                g1hVarCreate = g1h.create(this.f, this);
                this.F = g1hVarCreate;
                ca6Var = new ca6(g1hVarCreate);
                this.a.onNext(ca6Var);
            } else {
                ca6Var = null;
            }
            long j2 = j + 1;
            if (g1hVarCreate != null) {
                g1hVarCreate.onNext(t);
            }
            if (j2 == this.b) {
                this.F = null;
                g1hVarCreate.onComplete();
            }
            if (j2 == this.c) {
                this.m = 0L;
            } else {
                this.m = j2;
            }
            if (ca6Var == null || !ca6Var.b()) {
                return;
            }
            ca6Var.b.onComplete();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.C, s)) {
                this.C = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                if (this.e.get() || !this.e.compareAndSet(false, true)) {
                    this.C.request(wm0.multiplyCap(this.c, n));
                } else {
                    this.C.request(wm0.addCap(wm0.multiplyCap(this.b, n), wm0.multiplyCap(this.c - this.b, n - 1)));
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

    public w96(vw5<T> source, long size, long skip, int bufferSize) {
        super(source);
        this.c = size;
        this.d = skip;
        this.e = bufferSize;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super vw5<T>> s) {
        long j = this.d;
        long j2 = this.c;
        if (j == j2) {
            this.b.subscribe((u76) new a(s, this.c, this.e));
        } else if (j > j2) {
            this.b.subscribe((u76) new c(s, this.c, this.d, this.e));
        } else {
            this.b.subscribe((u76) new b(s, this.c, this.d, this.e));
        }
    }
}
