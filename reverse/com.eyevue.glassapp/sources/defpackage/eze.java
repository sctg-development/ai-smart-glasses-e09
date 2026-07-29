package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class eze<T> extends pxe<T> {
    public final o2f<T> a;
    public final su2<? super p84> b;

    public static final class a<T> implements m1f<T> {
        public final m1f<? super T> a;
        public final su2<? super p84> b;
        public boolean c;

        public a(m1f<? super T> m1fVar, su2<? super p84> su2Var) {
            this.a = m1fVar;
            this.b = su2Var;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            try {
                this.b.accept(p84Var);
                this.a.onSubscribe(p84Var);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c = true;
                p84Var.dispose();
                vr4.error(th, this.a);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            if (this.c) {
                return;
            }
            this.a.onSuccess(t);
        }
    }

    public eze(o2f<T> o2fVar, su2<? super p84> su2Var) {
        this.a = o2fVar;
        this.b = su2Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
