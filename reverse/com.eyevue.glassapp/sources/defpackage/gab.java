package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class gab<T> extends oxe<T> {
    public final deb<T> a;
    public final T b;

    public static final class a<T> implements wgb<T>, o84 {
        public final l1f<? super T> a;
        public final T b;
        public o84 c;
        public T d;

        public a(l1f<? super T> actual, T defaultItem) {
            this.a = actual;
            this.b = defaultItem;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c = c94.DISPOSED;
            T t = this.d;
            if (t != null) {
                this.d = null;
                this.a.onSuccess(t);
                return;
            }
            T t2 = this.b;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.c = c94.DISPOSED;
            this.d = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.d = t;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public gab(deb<T> source, T defaultItem) {
        this.a = source;
        this.b = defaultItem;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
