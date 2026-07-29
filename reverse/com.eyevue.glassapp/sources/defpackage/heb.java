package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class heb<T> extends w3<T, T> {
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements wgb<T>, o84 {
        private static final long serialVersionUID = 8094547886072529208L;
        public final wgb<? super T> a;
        public final AtomicReference<o84> b = new AtomicReference<>();

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        public void a(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.b);
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.b, d);
        }
    }

    public final class b implements Runnable {
        public final a<T> a;

        public b(a<T> parent) {
            this.a = parent;
        }

        @Override // java.lang.Runnable
        public void run() {
            heb.this.a.subscribe(this.a);
        }
    }

    public heb(deb<T> source, e6e scheduler) {
        super(source);
        this.b = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(final wgb<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        aVar.a(this.b.scheduleDirect(new b(aVar)));
    }
}
