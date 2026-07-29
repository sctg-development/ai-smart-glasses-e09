package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gv9<T> extends pxe<Boolean> implements s47<T>, oo6<Boolean> {
    public final ow9<T> a;

    public static final class a<T> implements zv9<T>, p84 {
        public final m1f<? super Boolean> a;
        public p84 b;

        public a(m1f<? super Boolean> m1fVar) {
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
            this.a.onSuccess(Boolean.TRUE);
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
        public void onSuccess(T t) {
            this.b = d94.DISPOSED;
            this.a.onSuccess(Boolean.FALSE);
        }
    }

    public gv9(ow9<T> ow9Var) {
        this.a = ow9Var;
    }

    @Override // defpackage.oo6
    public gr9<Boolean> fuseToMaybe() {
        return exd.onAssembly(new ev9(this.a));
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
