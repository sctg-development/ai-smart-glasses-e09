package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pye<T> extends pxe<T> {
    public final o2f<T> a;

    public static final class a<T> implements m1f<T>, p84 {
        public m1f<? super T> a;
        public p84 b;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.a = null;
            this.b.dispose();
            this.b = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            m1f<? super T> m1fVar = this.a;
            if (m1fVar != null) {
                this.a = null;
                m1fVar.onError(th);
            }
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.b = d94.DISPOSED;
            m1f<? super T> m1fVar = this.a;
            if (m1fVar != null) {
                this.a = null;
                m1fVar.onSuccess(t);
            }
        }
    }

    public pye(o2f<T> o2fVar) {
        this.a = o2fVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
