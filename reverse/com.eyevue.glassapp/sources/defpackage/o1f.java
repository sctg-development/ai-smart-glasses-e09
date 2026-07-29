package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o1f<T> extends pxe<T> {
    public final o2f<? extends T> a;
    public final fm6<? super Throwable, ? extends T> b;
    public final T c;

    public final class a implements m1f<T> {
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            T tApply;
            o1f o1fVar = o1f.this;
            fm6<? super Throwable, ? extends T> fm6Var = o1fVar.b;
            if (fm6Var != null) {
                try {
                    tApply = fm6Var.apply(th);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.a.onError(new zm2(th, th2));
                    return;
                }
            } else {
                tApply = o1fVar.c;
            }
            if (tApply != null) {
                this.a.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.a.onError(nullPointerException);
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

    public o1f(o2f<? extends T> o2fVar, fm6<? super Throwable, ? extends T> fm6Var, T t) {
        this.a = o2fVar;
        this.b = fm6Var;
        this.c = t;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
