package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class qz5<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final boolean f;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final boolean e;
        public vof f;

        /* JADX INFO: renamed from: qz5$a$a, reason: collision with other inner class name */
        public final class RunnableC0623a implements Runnable {
            public RunnableC0623a() {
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

        public a(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e.c cVar, boolean z) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
            this.e = z;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.f.cancel();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d.schedule(new RunnableC0623a(), this.b, this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.d.schedule(new b(th), this.e ? this.b : 0L, this.c);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.d.schedule(new c(t), this.b, this.c);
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
            this.f.request(j);
        }
    }

    public qz5(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(this.f ? oofVar : new vie(oofVar), this.c, this.d, this.e.createWorker(), this.f));
    }
}
