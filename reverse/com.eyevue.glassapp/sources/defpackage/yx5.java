package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class yx5<T, U> extends pxe<U> implements mo6<U> {
    public final ww5<T> a;
    public final Callable<? extends U> b;
    public final bz0<? super U, ? super T> c;

    public static final class a<T, U> implements v76<T>, p84 {
        public final m1f<? super U> a;
        public final bz0<? super U, ? super T> b;
        public final U c;
        public vof d;
        public boolean e;

        public a(m1f<? super U> m1fVar, U u, bz0<? super U, ? super T> bz0Var) {
            this.a = m1fVar;
            this.b = bz0Var;
            this.c = u;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.cancel();
            this.d = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = cpf.CANCELLED;
            this.a.onSuccess(this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
                return;
            }
            this.e = true;
            this.d = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.c, t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.d.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public yx5(ww5<T> ww5Var, Callable<? extends U> callable, bz0<? super U, ? super T> bz0Var) {
        this.a = ww5Var;
        this.b = callable;
        this.c = bz0Var;
    }

    @Override // defpackage.mo6
    public ww5<U> fuseToFlowable() {
        return exd.onAssembly(new wx5(this.a, this.b, this.c));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super U> m1fVar) {
        try {
            this.a.subscribe((v76) new a(m1fVar, d3b.requireNonNull(this.b.call(), "The initialSupplier returned a null value"), this.c));
        } catch (Throwable th) {
            vr4.error(th, m1fVar);
        }
    }
}
