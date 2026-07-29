package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class oe2<R> extends c4b<R> {
    public final zh2 a;
    public final deb<? extends R> b;

    public static final class a<R> extends AtomicReference<o84> implements wgb<R>, mh2, o84 {
        private static final long serialVersionUID = -8948264376121066672L;
        public final wgb<? super R> a;
        public deb<? extends R> b;

        public a(wgb<? super R> downstream, deb<? extends R> other) {
            this.b = other;
            this.a = downstream;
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
            deb<? extends R> debVar = this.b;
            if (debVar == null) {
                this.a.onComplete();
            } else {
                this.b = null;
                debVar.subscribe(this);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(R t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.replace(this, d);
        }
    }

    public oe2(zh2 source, deb<? extends R> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        a aVar = new a(observer, this.b);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
