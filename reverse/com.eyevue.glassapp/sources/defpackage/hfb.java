package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hfb<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;

    public static final class a<T> extends AtomicReference<o84> implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = 786994795061867455L;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public o84 e;
        public volatile boolean f;

        public a(wgb<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            this.f = true;
            this.a.onNext(t);
            o84 o84Var = get();
            if (o84Var != null) {
                o84Var.dispose();
            }
            c94.replace(this, this.d.schedule(this, this.b, this.c));
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f = false;
        }
    }

    public hfb(deb<T> source, long timeout, TimeUnit unit, e6e scheduler) {
        super(source);
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(new oie(t), this.b, this.c, this.d.createWorker()));
    }
}
