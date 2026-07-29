package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class k0g<T> extends js0<T, k0g<T>> implements u76<T>, vof {
    public final oof<? super T> F;
    public volatile boolean H;
    public final AtomicReference<vof> L;
    public final AtomicLong M;

    public enum a implements u76<Object> {
        INSTANCE;

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
        }
    }

    public k0g() {
        this(a.INSTANCE, Long.MAX_VALUE);
    }

    @iya
    public static <T> k0g<T> create() {
        return new k0g<>();
    }

    @Override // defpackage.js0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final k0g<T> a() {
        if (this.L.get() != null) {
            return this;
        }
        throw b("Not subscribed!");
    }

    @Override // defpackage.vof
    public final void cancel() {
        if (this.H) {
            return;
        }
        this.H = true;
        bpf.cancel(this.L);
    }

    public void d() {
    }

    @Override // defpackage.js0, defpackage.o84
    public final void dispose() {
        cancel();
    }

    public final boolean hasSubscription() {
        return this.L.get() != null;
    }

    public final boolean isCancelled() {
        return this.H;
    }

    @Override // defpackage.js0, defpackage.o84
    public final boolean isDisposed() {
        return this.H;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (!this.f) {
            this.f = true;
            if (this.L.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            this.d++;
            this.F.onComplete();
        } finally {
            this.a.countDown();
        }
    }

    @Override // defpackage.oof
    public void onError(@iya Throwable t) {
        if (!this.f) {
            this.f = true;
            if (this.L.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.e = Thread.currentThread();
            if (t == null) {
                this.c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.c.add(t);
            }
            this.F.onError(t);
        } finally {
            this.a.countDown();
        }
    }

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        if (!this.f) {
            this.f = true;
            if (this.L.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.e = Thread.currentThread();
        this.b.add(t);
        if (t == null) {
            this.c.add(new NullPointerException("onNext received a null value"));
        }
        this.F.onNext(t);
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(@iya vof s) {
        this.e = Thread.currentThread();
        if (s == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (fra.a(this.L, null, s)) {
            this.F.onSubscribe(s);
            long andSet = this.M.getAndSet(0L);
            if (andSet != 0) {
                s.request(andSet);
            }
            d();
            return;
        }
        s.cancel();
        if (this.L.get() != bpf.CANCELLED) {
            this.c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + s));
        }
    }

    @Override // defpackage.vof
    public final void request(long n) {
        bpf.deferredRequest(this.L, this.M, n);
    }

    public final k0g<T> requestMore(long n) {
        request(n);
        return this;
    }

    public k0g(long initialRequest) {
        this(a.INSTANCE, initialRequest);
    }

    @iya
    public static <T> k0g<T> create(long initialRequested) {
        return new k0g<>(initialRequested);
    }

    public k0g(@iya oof<? super T> downstream) {
        this(downstream, Long.MAX_VALUE);
    }

    public static <T> k0g<T> create(@iya oof<? super T> delegate) {
        return new k0g<>(delegate);
    }

    public k0g(@iya oof<? super T> actual, long initialRequest) {
        if (initialRequest >= 0) {
            this.F = actual;
            this.L = new AtomicReference<>();
            this.M = new AtomicLong(initialRequest);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }
}
