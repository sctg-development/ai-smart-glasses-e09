package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class s2f<T> extends oxe<T> {
    public final n2f<? extends T> a;
    public final e6e b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, o84, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final l1f<? super T> a;
        public final che b = new che();
        public final n2f<? extends T> c;

        public a(l1f<? super T> actual, n2f<? extends T> source) {
            this.a = actual;
            this.c = source;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.subscribe(this);
        }
    }

    public s2f(n2f<? extends T> source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        a aVar = new a(observer, this.a);
        observer.onSubscribe(aVar);
        aVar.b.replace(this.b.scheduleDirect(aVar));
    }
}
