package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class rz5<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final boolean f;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final boolean e;
        public vof f;

        /* JADX INFO: renamed from: rz5$a$a, reason: collision with other inner class name */
        public final class RunnableC0636a implements Runnable {
            public RunnableC0636a() {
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

            public b(Throwable t) {
                this.a = t;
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

        public a(oof<? super T> actual, long delay, TimeUnit unit, e6e.c w, boolean delayError) {
            this.a = actual;
            this.b = delay;
            this.c = unit;
            this.d = w;
            this.e = delayError;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.f.cancel();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d.schedule(new RunnableC0636a(), this.b, this.c);
        }

        @Override // defpackage.oof
        public void onError(final Throwable t) {
            this.d.schedule(new b(t), this.e ? this.b : 0L, this.c);
        }

        @Override // defpackage.oof
        public void onNext(final T t) {
            this.d.schedule(new c(t), this.b, this.c);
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
            this.f.request(n);
        }
    }

    public rz5(vw5<T> source, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
        super(source);
        this.c = delay;
        this.d = unit;
        this.e = scheduler;
        this.f = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> t) {
        this.b.subscribe((u76) new a(this.f ? t : new wie(t), this.c, this.d, this.e.createWorker(), this.f));
    }
}
