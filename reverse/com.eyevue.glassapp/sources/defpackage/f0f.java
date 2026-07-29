package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class f0f<T, R> extends c4b<R> {
    public final n2f<T> a;
    public final im6<? super T, ? extends deb<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<o84> implements wgb<R>, l1f<T>, o84 {
        private static final long serialVersionUID = -8948264376121066672L;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends deb<? extends R>> b;

        public a(wgb<? super R> downstream, im6<? super T, ? extends deb<? extends R>> mapper) {
            this.a = downstream;
            this.b = mapper;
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
            this.a.onComplete();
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

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            try {
                deb<? extends R> debVarApply = this.b.apply(t);
                Objects.requireNonNull(debVarApply, "The mapper returned a null Publisher");
                deb<? extends R> debVar = debVarApply;
                if (isDisposed()) {
                    return;
                }
                debVar.subscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public f0f(n2f<T> source, im6<? super T, ? extends deb<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        a aVar = new a(observer, this.b);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
