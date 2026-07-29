package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class a0g<T> extends is0<T, a0g<T>> implements vgb<T>, p84, zv9<T>, m1f<T>, nh2 {
    public final vgb<? super T> L;
    public final AtomicReference<p84> M;
    public k4d<T> N;

    public enum a implements vgb<Object> {
        INSTANCE;

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
        }
    }

    public a0g() {
        this(a.INSTANCE);
    }

    public static <T> a0g<T> create() {
        return new a0g<>();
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

    public final a0g<T> assertOf(su2<? super a0g<T>> su2Var) {
        try {
            su2Var.accept(this);
            return this;
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    public final a0g<T> b() {
        if (this.N != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    public final a0g<T> c(int i) {
        int i2 = this.C;
        if (i2 == i) {
            return this;
        }
        if (this.N == null) {
            throw a("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + e(i) + ", actual: " + e(i2));
    }

    public final void cancel() {
        dispose();
    }

    public final a0g<T> d() {
        if (this.N == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // defpackage.p84
    public final void dispose() {
        d94.dispose(this.M);
    }

    public final a0g<T> f(int i) {
        this.m = i;
        return this;
    }

    public final boolean hasSubscription() {
        return this.M.get() != null;
    }

    public final boolean isCancelled() {
        return isDisposed();
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return d94.isDisposed(this.M.get());
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (!this.f) {
            this.f = true;
            if (this.M.get() == null) {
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

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        if (!this.f) {
            this.f = true;
            if (this.M.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            if (th == null) {
                this.c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.c.add(th);
            }
            this.L.onError(th);
        } finally {
            this.a.countDown();
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        if (!this.f) {
            this.f = true;
            if (this.M.get() == null) {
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
                T tPoll = this.N.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.b.add(tPoll);
                }
            } catch (Throwable th) {
                this.c.add(th);
                this.N.dispose();
                return;
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        this.e = Thread.currentThread();
        if (p84Var == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!fra.a(this.M, null, p84Var)) {
            p84Var.dispose();
            if (this.M.get() != d94.DISPOSED) {
                this.c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + p84Var));
                return;
            }
            return;
        }
        int i = this.m;
        if (i != 0 && (p84Var instanceof k4d)) {
            k4d<T> k4dVar = (k4d) p84Var;
            this.N = k4dVar;
            int iRequestFusion = k4dVar.requestFusion(i);
            this.C = iRequestFusion;
            if (iRequestFusion == 1) {
                this.f = true;
                this.e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.N.poll();
                        if (tPoll == null) {
                            this.d++;
                            this.M.lazySet(d94.DISPOSED);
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
        this.L.onSubscribe(p84Var);
    }

    @Override // defpackage.zv9, defpackage.m1f
    public void onSuccess(T t) {
        onNext(t);
        onComplete();
    }

    public a0g(vgb<? super T> vgbVar) {
        this.M = new AtomicReference<>();
        this.L = vgbVar;
    }

    public static <T> a0g<T> create(vgb<? super T> vgbVar) {
        return new a0g<>(vgbVar);
    }

    @Override // defpackage.is0
    public final a0g<T> assertNotSubscribed() {
        if (this.M.get() != null) {
            throw a("Subscribed!");
        }
        if (this.c.isEmpty()) {
            return this;
        }
        throw a("Not subscribed but errors found");
    }

    @Override // defpackage.is0
    public final a0g<T> assertSubscribed() {
        if (this.M.get() != null) {
            return this;
        }
        throw a("Not subscribed!");
    }
}
