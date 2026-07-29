package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class t6b<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final boolean e;
        public o84 f;

        /* JADX INFO: renamed from: t6b$a$a, reason: collision with other inner class name */
        public final class RunnableC0685a implements Runnable {
            public RunnableC0685a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.a.onComplete();
                } finally {
                    a.this.d.dispose();
                }
            }
        }

        public final class b implements Runnable {
            public final Throwable a;

            public b(Throwable throwable) {
                this.a = throwable;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.a.onError(this.a);
                } finally {
                    a.this.d.dispose();
                }
            }
        }

        public final class c implements Runnable {
            public final T a;

            public c(T t) {
                this.a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a.onNext(this.a);
            }
        }

        public a(wgb<? super T> actual, long delay, TimeUnit unit, e6e.c w, boolean delayError) {
            this.a = actual;
            this.b = delay;
            this.c = unit;
            this.d = w;
            this.e = delayError;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.f.dispose();
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.d.schedule(new RunnableC0685a(), this.b, this.c);
        }

        @Override // defpackage.wgb
        public void onError(final Throwable t) {
            this.d.schedule(new b(t), this.e ? this.b : 0L, this.c);
        }

        @Override // defpackage.wgb
        public void onNext(final T t) {
            this.d.schedule(new c(t), this.b, this.c);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public t6b(deb<T> source, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
        super(source);
        this.b = delay;
        this.c = unit;
        this.d = scheduler;
        this.e = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(this.e ? t : new oie(t), this.b, this.c, this.d.createWorker(), this.e));
    }
}
