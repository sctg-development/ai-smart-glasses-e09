package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qi2<T> extends oxe<T> {
    public final zh2 a;
    public final sqf<? extends T> b;
    public final T c;

    public final class a implements mh2 {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            T t;
            qi2 qi2Var = qi2.this;
            sqf<? extends T> sqfVar = qi2Var.b;
            if (sqfVar != null) {
                try {
                    t = sqfVar.get();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            } else {
                t = qi2Var.c;
            }
            if (t == null) {
                this.a.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }
    }

    public qi2(zh2 source, sqf<? extends T> completionValueSupplier, T completionValue) {
        this.a = source;
        this.c = completionValue;
        this.b = completionValueSupplier;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
