package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ur9<T> extends pxe<Boolean> implements s47<T> {
    public final ow9<T> a;
    public final Object b;

    public static final class a implements zv9<Object>, p84 {
        public final m1f<? super Boolean> a;
        public final Object b;
        public p84 c;

        public a(m1f<? super Boolean> m1fVar, Object obj) {
            this.a = m1fVar;
            this.b = obj;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            this.c = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = d94.DISPOSED;
            this.a.onSuccess(Boolean.FALSE);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(Object obj) {
            this.c = d94.DISPOSED;
            this.a.onSuccess(Boolean.valueOf(d3b.equals(obj, this.b)));
        }
    }

    public ur9(ow9<T> ow9Var, Object obj) {
        this.a = ow9Var;
        this.b = obj;
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
