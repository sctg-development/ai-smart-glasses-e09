package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class b0g<T> extends js0<T, b0g<T>> implements wgb<T>, o84, yv9<T>, l1f<T>, mh2 {
    public final wgb<? super T> F;
    public final AtomicReference<o84> H;

    public enum a implements wgb<Object> {
        INSTANCE;

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
        }
    }

    public b0g() {
        this(a.INSTANCE);
    }

    @iya
    public static <T> b0g<T> create() {
        return new b0g<>();
    }

    @Override // defpackage.js0
    @iya
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final b0g<T> a() {
        if (this.H.get() != null) {
            return this;
        }
        throw b("Not subscribed!");
    }

    @Override // defpackage.js0, defpackage.o84
    public final void dispose() {
        c94.dispose(this.H);
    }

    public final boolean hasSubscription() {
        return this.H.get() != null;
    }

    @Override // defpackage.js0, defpackage.o84
    public final boolean isDisposed() {
        return c94.isDisposed(this.H.get());
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (!this.f) {
            this.f = true;
            if (this.H.get() == null) {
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

    @Override // defpackage.wgb
    public void onError(@iya Throwable t) {
        if (!this.f) {
            this.f = true;
            if (this.H.get() == null) {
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

    @Override // defpackage.wgb
    public void onNext(@iya T t) {
        if (!this.f) {
            this.f = true;
            if (this.H.get() == null) {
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

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(@iya o84 d) {
        this.e = Thread.currentThread();
        if (d == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (fra.a(this.H, null, d)) {
            this.F.onSubscribe(d);
            return;
        }
        d.dispose();
        if (this.H.get() != c94.DISPOSED) {
            this.c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + d));
        }
    }

    @Override // defpackage.yv9
    public void onSuccess(@iya T value) {
        onNext(value);
        onComplete();
    }

    public b0g(@iya wgb<? super T> downstream) {
        this.H = new AtomicReference<>();
        this.F = downstream;
    }

    @iya
    public static <T> b0g<T> create(@iya wgb<? super T> delegate) {
        return new b0g<>(delegate);
    }
}
