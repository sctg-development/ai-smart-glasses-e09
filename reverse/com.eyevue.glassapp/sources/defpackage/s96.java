package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class s96<T> extends m1<T, T> {
    public final e6e c;

    public static final class a<T> extends AtomicBoolean implements u76<T>, vof {
        private static final long serialVersionUID = 1015244841293359600L;
        public final oof<? super T> a;
        public final e6e b;
        public vof c;

        /* JADX INFO: renamed from: s96$a$a, reason: collision with other inner class name */
        public final class RunnableC0642a implements Runnable {
            public RunnableC0642a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c.cancel();
            }
        }

        public a(oof<? super T> actual, e6e scheduler) {
            this.a = actual;
            this.b = scheduler;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.b.scheduleDirect(new RunnableC0642a());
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
        public void onError(Throwable t) {
            if (get()) {
                dxd.onError(t);
            } else {
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public s96(vw5<T> source, e6e scheduler) {
        super(source);
        this.c = scheduler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
