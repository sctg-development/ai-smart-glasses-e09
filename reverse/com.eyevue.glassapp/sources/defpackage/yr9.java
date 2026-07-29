package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class yr9<T> extends pxe<Long> implements s47<T> {
    public final ow9<T> a;

    public static final class a implements zv9<Object>, p84 {
        public final m1f<? super Long> a;
        public p84 b;

        public a(m1f<? super Long> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            this.b = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b = d94.DISPOSED;
            this.a.onSuccess(0L);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(Object obj) {
            this.b = d94.DISPOSED;
            this.a.onSuccess(1L);
        }
    }

    public yr9(ow9<T> ow9Var) {
        this.a = ow9Var;
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Long> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
