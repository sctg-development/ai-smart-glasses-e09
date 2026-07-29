package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mt9<T> extends b3<T, T> {
    public final tqc<? super T> b;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final tqc<? super T> b;
        public o84 c;

        public a(yv9<? super T> actual, tqc<? super T> predicate) {
            this.a = actual;
            this.b = predicate;
        }

        @Override // defpackage.o84
        public void dispose() {
            o84 o84Var = this.c;
            this.c = c94.DISPOSED;
            o84Var.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                if (this.b.test(value)) {
                    this.a.onSuccess(value);
                } else {
                    this.a.onComplete();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public mt9(nw9<T> source, tqc<? super T> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
