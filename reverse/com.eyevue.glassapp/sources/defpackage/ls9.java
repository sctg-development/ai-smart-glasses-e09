package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ls9<T> extends fr9<T> {
    public final nw9<T> a;
    public final zh2 b;

    public static final class a<T> implements yv9<T> {
        public final AtomicReference<o84> a;
        public final yv9<? super T> b;

        public a(AtomicReference<o84> parent, yv9<? super T> downstream) {
            this.a = parent;
            this.b = downstream;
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
            c94.replace(this.a, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.b.onSuccess(value);
        }
    }

    public static final class b<T> extends AtomicReference<o84> implements mh2, o84 {
        private static final long serialVersionUID = 703409937383992161L;
        public final yv9<? super T> a;
        public final nw9<T> b;

        public b(yv9<? super T> actual, nw9<T> source) {
            this.a = actual;
            this.b = source;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.b.subscribe(new a(this, this.a));
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public ls9(nw9<T> source, zh2 other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.b.subscribe(new b(observer, this.a));
    }
}
