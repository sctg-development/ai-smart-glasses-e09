package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xh2 extends ie2 {
    public final ai2 a;
    public final fm6<? super Throwable, ? extends ai2> b;

    public static final class a extends AtomicReference<p84> implements nh2, p84 {
        private static final long serialVersionUID = 5018523762564524046L;
        public final nh2 a;
        public final fm6<? super Throwable, ? extends ai2> b;
        public boolean c;

        public a(nh2 nh2Var, fm6<? super Throwable, ? extends ai2> fm6Var) {
            this.a = nh2Var;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                this.a.onError(th);
                return;
            }
            this.c = true;
            try {
                ((ai2) d3b.requireNonNull(this.b.apply(th), "The errorMapper returned a null CompletableSource")).subscribe(this);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this, p84Var);
        }
    }

    public xh2(ai2 ai2Var, fm6<? super Throwable, ? extends ai2> fm6Var) {
        this.a = ai2Var;
        this.b = fm6Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var, this.b);
        nh2Var.onSubscribe(aVar);
        this.a.subscribe(aVar);
    }
}
