package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class xs9<T> extends fr9<T> {
    public final nw9<T> a;
    public final k8 b;

    public final class a implements yv9<T> {
        public final yv9<? super T> a;

        public a(yv9<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            try {
                xs9.this.b.run();
                this.a.onComplete();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            try {
                xs9.this.b.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                xs9.this.b.run();
                this.a.onSuccess(value);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public xs9(nw9<T> source, k8 onTerminate) {
        this.a = source;
        this.b = onTerminate;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
