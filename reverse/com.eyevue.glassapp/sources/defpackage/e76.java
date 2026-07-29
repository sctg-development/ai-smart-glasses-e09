package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class e76<T> extends pxe<T> implements mo6<T> {
    public final ww5<T> a;
    public final T b;

    public static final class a<T> implements v76<T>, p84 {
        public final m1f<? super T> a;
        public final T b;
        public vof c;
        public boolean d;
        public T e;

        public a(m1f<? super T> m1fVar, T t) {
            this.a = m1fVar;
            this.b = t;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.c = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c = cpf.CANCELLED;
            T t = this.e;
            this.e = null;
            if (t == null) {
                t = this.b;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            this.c = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e == null) {
                this.e = t;
                return;
            }
            this.d = true;
            this.c.cancel();
            this.c = cpf.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public e76(ww5<T> ww5Var, T t) {
        this.a = ww5Var;
        this.b = t;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new a76(this.a, this.b, true));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe((v76) new a(m1fVar, this.b));
    }
}
