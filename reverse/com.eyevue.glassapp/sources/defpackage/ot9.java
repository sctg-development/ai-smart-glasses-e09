package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ot9<T> extends fr9<T> {
    public final n2f<T> a;
    public final tqc<? super T> b;

    public static final class a<T> implements l1f<T>, o84 {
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

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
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

    public ot9(n2f<T> source, tqc<? super T> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
