package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vxe<T> extends pxe<Boolean> {
    public final o2f<T> a;
    public final Object b;
    public final iz0<Object, Object> c;

    public final class a implements m1f<T> {
        public final m1f<? super Boolean> a;

        public a(m1f<? super Boolean> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            try {
                vxe vxeVar = vxe.this;
                this.a.onSuccess(Boolean.valueOf(vxeVar.c.test(t, vxeVar.b)));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public vxe(o2f<T> o2fVar, Object obj, iz0<Object, Object> iz0Var) {
        this.a = o2fVar;
        this.b = obj;
        this.c = iz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
