package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public class l0g<T> extends is0<T, l0g<T>> implements v76<T>, vof, p84 {
    public final oof<? super T> L;
    public volatile boolean M;
    public final AtomicReference<vof> N;
    public final AtomicLong Q;
    public s5d<T> X;

    public enum a implements v76<Object> {
        INSTANCE;

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
        }
    }

    public l0g() {
        this(a.INSTANCE, Long.MAX_VALUE);
    }

    public static <T> l0g<T> create() {
        return new l0g<>();
    }

    public static String e(int i) {
        if (i == 0) {
            return "NONE";
        }
        if (i == 1) {
            return "SYNC";
        }
        if (i == 2) {
            return "ASYNC";
        }
        return "Unknown(" + i + wja.d;
    }

    public final l0g<T> assertOf(su2<? super l0g<T>> su2Var) {
        try {
            su2Var.accept(this);
            return this;
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    public final l0g<T> b() {
        if (this.X != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    public final l0g<T> c(int i) {
        int i2 = this.C;
        if (i2 == i) {
            return this;
        }
        if (this.X == null) {
            throw a("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + e(i) + ", actual: " + e(i2));
    }

    @Override // defpackage.vof
    public final void cancel() {
        if (this.M) {
            return;
        }
        this.M = true;
        cpf.cancel(this.N);
    }

    public final l0g<T> d() {
        if (this.X == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // defpackage.p84
    public final void dispose() {
        cancel();
    }

    public void f() {
    }

    public final l0g<T> g(int i) {
        this.m = i;
        return this;
    }

    public final boolean hasSubscription() {
        return this.N.get() != null;
    }

    public final boolean isCancelled() {
        return this.M;
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return this.M;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (!this.f) {
            this.f = true;
            if (this.N.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            this.d++;
            this.L.onComplete();
        } finally {
            this.a.countDown();
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        if (!this.f) {
            this.f = true;
            if (this.N.get() == null) {
                this.c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            this.c.add(th);
            if (th == null) {
                this.c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.L.onError(th);
        } finally {
            this.a.countDown();
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (!this.f) {
            this.f = true;
            if (this.N.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.e = Thread.currentThread();
        if (this.C != 2) {
            this.b.add(t);
            if (t == null) {
                this.c.add(new NullPointerException("onNext received a null value"));
            }
            this.L.onNext(t);
            return;
        }
        while (true) {
            try {
                T tPoll = this.X.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.b.add(tPoll);
                }
            } catch (Throwable th) {
                this.c.add(th);
                this.X.cancel();
                return;
            }
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        this.e = Thread.currentThread();
        if (vofVar == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!fra.a(this.N, null, vofVar)) {
            vofVar.cancel();
            if (this.N.get() != cpf.CANCELLED) {
                this.c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + vofVar));
                return;
            }
            return;
        }
        int i = this.m;
        if (i != 0 && (vofVar instanceof s5d)) {
            s5d<T> s5dVar = (s5d) vofVar;
            this.X = s5dVar;
            int iRequestFusion = s5dVar.requestFusion(i);
            this.C = iRequestFusion;
            if (iRequestFusion == 1) {
                this.f = true;
                this.e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.X.poll();
                        if (tPoll == null) {
                            this.d++;
                            return;
                        }
                        this.b.add(tPoll);
                    } catch (Throwable th) {
                        this.c.add(th);
                        return;
                    }
                }
            }
        }
        this.L.onSubscribe(vofVar);
        long andSet = this.Q.getAndSet(0L);
        if (andSet != 0) {
            vofVar.request(andSet);
        }
        f();
    }

    @Override // defpackage.vof
    public final void request(long j) {
        cpf.deferredRequest(this.N, this.Q, j);
    }

    public final l0g<T> requestMore(long j) {
        request(j);
        return this;
    }

    public l0g(long j) {
        this(a.INSTANCE, j);
    }

    public static <T> l0g<T> create(long j) {
        return new l0g<>(j);
    }

    @Override // defpackage.is0
    public final l0g<T> assertNotSubscribed() {
        if (this.N.get() != null) {
            throw a("Subscribed!");
        }
        if (this.c.isEmpty()) {
            return this;
        }
        throw a("Not subscribed but errors found");
    }

    @Override // defpackage.is0
    public final l0g<T> assertSubscribed() {
        if (this.N.get() != null) {
            return this;
        }
        throw a("Not subscribed!");
    }

    public l0g(oof<? super T> oofVar) {
        this(oofVar, Long.MAX_VALUE);
    }

    public static <T> l0g<T> create(oof<? super T> oofVar) {
        return new l0g<>(oofVar);
    }

    public l0g(oof<? super T> oofVar, long j) {
        if (j >= 0) {
            this.L = oofVar;
            this.N = new AtomicReference<>();
            this.Q = new AtomicLong(j);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }
}
