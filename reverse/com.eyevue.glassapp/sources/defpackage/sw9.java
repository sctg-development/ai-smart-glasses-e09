package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sw9<T> extends b3<T, T> {
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 8571289934935992137L;
        public final che a = new che();
        public final yv9<? super T> b;

        public a(yv9<? super T> downstream) {
            this.b = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.a.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.b.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.b.onSuccess(value);
        }
    }

    public static final class b<T> implements Runnable {
        public final yv9<? super T> a;
        public final nw9<T> b;

        public b(yv9<? super T> observer, nw9<T> source) {
            this.a = observer;
            this.b = source;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.subscribe(this.a);
        }
    }

    public sw9(nw9<T> source, e6e scheduler) {
        super(source);
        this.b = scheduler;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        aVar.a.replace(this.b.scheduleDirect(new b(aVar, this.a)));
    }
}
