package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c6b<T> extends w3<T, T> {
    public final n2f<? extends T> b;

    public static final class a<T> extends AtomicReference<o84> implements wgb<T>, l1f<T>, o84 {
        private static final long serialVersionUID = -1953724749712440952L;
        public final wgb<? super T> a;
        public n2f<? extends T> b;
        public boolean c;

        public a(wgb<? super T> actual, n2f<? extends T> other) {
            this.a = actual;
            this.b = other;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c = true;
            c94.replace(this, null);
            n2f<? extends T> n2fVar = this.b;
            this.b = null;
            n2fVar.subscribe(this);
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (!c94.setOnce(this, d) || this.c) {
                return;
            }
            this.a.onSubscribe(this);
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            this.a.onNext(t);
            this.a.onComplete();
        }
    }

    public c6b(c4b<T> source, n2f<? extends T> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
