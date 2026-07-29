package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r84<T> extends d1 implements wgb<T> {
    private static final long serialVersionUID = 8924480688481408726L;
    public final tu2<? super T> d;

    public r84(v84 composite, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete) {
        super(composite, onError, onComplete);
        this.d = onNext;
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (get() != c94.DISPOSED) {
            try {
                this.d.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                get().dispose();
                onError(th);
            }
        }
    }
}
