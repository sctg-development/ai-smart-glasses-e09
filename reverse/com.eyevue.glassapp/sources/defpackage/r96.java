package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class r96<T> extends n1<T, T> {
    public final d6e c;

    public static final class a<T> extends AtomicBoolean implements v76<T>, vof {
        private static final long serialVersionUID = 1015244841293359600L;
        public final oof<? super T> a;
        public final d6e b;
        public vof c;

        /* JADX INFO: renamed from: r96$a$a, reason: collision with other inner class name */
        public final class RunnableC0627a implements Runnable {
            public RunnableC0627a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.cancel();
            }
        }

        public a(oof<? super T> oofVar, d6e d6eVar) {
            this.a = oofVar;
            this.b = d6eVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.b.scheduleDirect(new RunnableC0627a());
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (get()) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (get()) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }
    }

    public r96(ww5<T> ww5Var, d6e d6eVar) {
        super(ww5Var);
        this.c = d6eVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
