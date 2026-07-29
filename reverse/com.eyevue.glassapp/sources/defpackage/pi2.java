package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class pi2<T> extends pxe<T> {
    public final ai2 a;
    public final Callable<? extends T> b;
    public final T c;

    public final class a implements nh2 {
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            T tCall;
            pi2 pi2Var = pi2.this;
            Callable<? extends T> callable = pi2Var.b;
            if (callable != null) {
                try {
                    tCall = callable.call();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                    return;
                }
            } else {
                tCall = pi2Var.c;
            }
            if (tCall == null) {
                this.a.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.a.onSuccess(tCall);
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }
    }

    public pi2(ai2 ai2Var, Callable<? extends T> callable, T t) {
        this.a = ai2Var;
        this.c = t;
        this.b = callable;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
