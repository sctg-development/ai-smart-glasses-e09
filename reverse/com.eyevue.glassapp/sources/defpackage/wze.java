package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wze<T> extends he2 {
    public final n2f<T> a;
    public final im6<? super T, ? extends zh2> b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, mh2, o84 {
        private static final long serialVersionUID = -2177128922851101253L;
        public final mh2 a;
        public final im6<? super T, ? extends zh2> b;

        public a(mh2 actual, im6<? super T, ? extends zh2> mapper) {
            this.a = actual;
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

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            c94.replace(this, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                zh2 zh2VarApply = this.b.apply(value);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2 zh2Var = zh2VarApply;
                if (isDisposed()) {
                    return;
                }
                zh2Var.subscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public wze(n2f<T> source, im6<? super T, ? extends zh2> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        a aVar = new a(observer, this.b);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
