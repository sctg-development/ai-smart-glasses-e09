package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class yfb<T> extends x3<T, T> {
    public final d6e b;

    public static final class a<T> extends AtomicBoolean implements vgb<T>, p84 {
        private static final long serialVersionUID = 1015244841293359600L;
        public final vgb<? super T> a;
        public final d6e b;
        public p84 c;

        /* JADX INFO: renamed from: yfb$a$a, reason: collision with other inner class name */
        public final class RunnableC0799a implements Runnable {
            public RunnableC0799a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.dispose();
            }
        }

        public a(vgb<? super T> vgbVar, d6e d6eVar) {
            this.a = vgbVar;
            this.b = d6eVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.b.scheduleDirect(new RunnableC0799a());
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (get()) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (get()) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public yfb(eeb<T> eebVar, d6e d6eVar) {
        super(eebVar);
        this.b = d6eVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
