package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class ox9<T> extends pxe<T> implements s47<T> {
    public final ow9<T> a;
    public final T b;

    public static final class a<T> implements zv9<T>, p84 {
        public final m1f<? super T> a;
        public final T b;
        public p84 c;

        public a(m1f<? super T> m1fVar, T t) {
            this.a = m1fVar;
            this.b = t;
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
            T t = this.b;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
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
        public void onSuccess(T t) {
            this.c = d94.DISPOSED;
            this.a.onSuccess(t);
        }
    }

    public ox9(ow9<T> ow9Var, T t) {
        this.a = ow9Var;
        this.b = t;
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
