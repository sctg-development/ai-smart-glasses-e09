package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fze<T> extends oxe<T> {
    public final n2f<T> a;
    public final tu2<? super o84> b;

    public static final class a<T> implements l1f<T> {
        public final l1f<? super T> a;
        public final tu2<? super o84> b;
        public boolean c;

        public a(l1f<? super T> actual, tu2<? super o84> onSubscribe) {
            this.a = actual;
            this.b = onSubscribe;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            if (this.c) {
                dxd.onError(e);
            } else {
                this.a.onError(e);
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            try {
                this.b.accept(d);
                this.a.onSubscribe(d);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c = true;
                d.dispose();
                ur4.error(th, this.a);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            if (this.c) {
                return;
            }
            this.a.onSuccess(value);
        }
    }

    public fze(n2f<T> source, tu2<? super o84> onSubscribe) {
        this.a = source;
        this.b = onSubscribe;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
