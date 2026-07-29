package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qs9<T> extends b3<T, T> {
    public final tu2<? super T> b;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final tu2<? super T> b;
        public o84 c;

        public a(yv9<? super T> actual, tu2<? super T> onAfterSuccess) {
            this.a = actual;
            this.b = onAfterSuccess;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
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
        public void onSuccess(T t) {
            this.a.onSuccess(t);
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
    }

    public qs9(nw9<T> source, tu2<? super T> onAfterSuccess) {
        super(source);
        this.b = onAfterSuccess;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
