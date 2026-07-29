package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class zfb<T> extends w3<T, T> {
    public final e6e b;

    public static final class a<T> extends AtomicBoolean implements wgb<T>, o84 {
        private static final long serialVersionUID = 1015244841293359600L;
        public final wgb<? super T> a;
        public final e6e b;
        public o84 c;

        /* JADX INFO: renamed from: zfb$a$a, reason: collision with other inner class name */
        public final class RunnableC0817a implements Runnable {
            public RunnableC0817a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.dispose();
            }
        }

        public a(wgb<? super T> actual, e6e scheduler) {
            this.a = actual;
            this.b = scheduler;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.b.scheduleDirect(new RunnableC0817a());
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (get()) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (get()) {
                dxd.onError(t);
            } else {
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public zfb(deb<T> source, e6e scheduler) {
        super(source);
        this.b = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
