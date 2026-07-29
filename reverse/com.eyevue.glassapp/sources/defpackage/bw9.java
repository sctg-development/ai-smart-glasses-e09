package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class bw9<T> extends b3<T, T> {
    public final tqc<? super Throwable> b;

    public static final class a<T> implements yv9<T>, l1f<T>, o84 {
        public final yv9<? super T> a;
        public final tqc<? super Throwable> b;
        public o84 c;

        public a(yv9<? super T> actual, tqc<? super Throwable> predicate) {
            this.a = actual;
            this.b = predicate;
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
            try {
                if (this.b.test(e)) {
                    this.a.onComplete();
                } else {
                    this.a.onError(e);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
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
            this.a.onSuccess(value);
        }
    }

    public bw9(nw9<T> source, tqc<? super Throwable> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
