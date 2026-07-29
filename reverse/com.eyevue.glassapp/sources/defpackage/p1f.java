package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class p1f<T> extends oxe<T> {
    public final n2f<? extends T> a;
    public final im6<? super Throwable, ? extends T> b;
    public final T c;

    public final class a implements l1f<T> {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            T tApply;
            p1f p1fVar = p1f.this;
            im6<? super Throwable, ? extends T> im6Var = p1fVar.b;
            if (im6Var != null) {
                try {
                    tApply = im6Var.apply(e);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(new an2(e, th));
                    return;
                }
            } else {
                tApply = p1fVar.c;
            }
            if (tApply != null) {
                this.a.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(e);
            this.a.onError(nullPointerException);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public p1f(n2f<? extends T> source, im6<? super Throwable, ? extends T> valueSupplier, T value) {
        this.a = source;
        this.b = valueSupplier;
        this.c = value;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
