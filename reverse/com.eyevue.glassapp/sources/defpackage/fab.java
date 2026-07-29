package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class fab<T> extends pxe<T> {
    public final eeb<T> a;
    public final T b;

    public static final class a<T> implements vgb<T>, p84 {
        public final m1f<? super T> a;
        public final T b;
        public p84 c;
        public T d;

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
            return this.c == d94.DISPOSED;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = d94.DISPOSED;
            T t = this.d;
            if (t != null) {
                this.d = null;
                this.a.onSuccess(t);
                return;
            }
            T t2 = this.b;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = d94.DISPOSED;
            this.d = null;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.d = t;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public fab(eeb<T> eebVar, T t) {
        this.a = eebVar;
        this.b = t;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
