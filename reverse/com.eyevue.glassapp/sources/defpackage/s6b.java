package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class s6b<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final boolean e;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final boolean e;
        public p84 f;

        /* JADX INFO: renamed from: s6b$a$a, reason: collision with other inner class name */
        public final class RunnableC0639a implements Runnable {
            public RunnableC0639a() {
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

            public b(Throwable th) {
                this.a = th;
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

        public a(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar, boolean z) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
            this.e = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.f.dispose();
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.d.schedule(new RunnableC0639a(), this.b, this.c);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d.schedule(new b(th), this.e ? this.b : 0L, this.c);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.d.schedule(new c(t), this.b, this.c);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public s6b(eeb<T> eebVar, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(this.e ? vgbVar : new pie(vgbVar), this.b, this.c, this.d.createWorker(), this.e));
    }
}
