package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class wdb<T> extends w3<T, T> {
    public final int b;

    public static final class a<T> extends ArrayDeque<T> implements wgb<T>, o84 {
        private static final long serialVersionUID = -3807491841935125653L;
        public final wgb<? super T> a;
        public final int b;
        public o84 c;

        public a(wgb<? super T> actual, int skip) {
            super(skip);
            this.a = actual;
            this.b = skip;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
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
            if (this.b == size()) {
                this.a.onNext(poll());
            }
            offer(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public wdb(deb<T> source, int skip) {
        super(source);
        this.b = skip;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
