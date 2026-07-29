package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zye<T> extends pxe<T> {
    public final o2f<T> a;
    public final su2<? super Throwable> b;

    public final class a implements m1f<T> {
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                zye.this.b.accept(th);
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
            this.a.onSuccess(t);
        }
    }

    public zye(o2f<T> o2fVar, su2<? super Throwable> su2Var) {
        this.a = o2fVar;
        this.b = su2Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
