package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jze<T> extends oxe<T> {
    public final n2f<T> a;
    public final k8 b;

    public final class a implements l1f<T> {
        public final l1f<? super T> a;

        public a(l1f<? super T> observer) {
            this.a = observer;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            try {
                jze.this.b.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                jze.this.b.run();
                this.a.onSuccess(value);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public jze(n2f<T> source, k8 onTerminate) {
        this.a = source;
        this.b = onTerminate;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
