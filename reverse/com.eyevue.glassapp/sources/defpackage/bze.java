package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class bze<T> extends pxe<T> {
    public final o2f<T> a;
    public final bz0<? super T, ? super Throwable> b;

    public final class a implements m1f<T> {
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                bze.this.b.accept(null, th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            try {
                bze.this.b.accept(t, null);
                this.a.onSuccess(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public bze(o2f<T> o2fVar, bz0<? super T, ? super Throwable> bz0Var) {
        this.a = o2fVar;
        this.b = bz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
