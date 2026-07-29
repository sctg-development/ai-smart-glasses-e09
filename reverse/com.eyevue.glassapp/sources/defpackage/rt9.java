package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rt9<T> extends ie2 {
    public final ow9<T> a;
    public final fm6<? super T, ? extends ai2> b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, nh2, p84 {
        private static final long serialVersionUID = -2177128922851101253L;
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> b;

        public a(nh2 nh2Var, fm6<? super T, ? extends ai2> fm6Var) {
            this.a = nh2Var;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null CompletableSource");
                if (isDisposed()) {
                    return;
                }
                ai2Var.subscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public rt9(ow9<T> ow9Var, fm6<? super T, ? extends ai2> fm6Var) {
        this.a = ow9Var;
        this.b = fm6Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var, this.b);
        nh2Var.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
