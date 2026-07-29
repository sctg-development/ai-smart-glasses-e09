package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yy5<T> extends n1<T, T> {
    public final ow9<? extends T> c;

    public static final class a<T> extends x1f<T, T> implements zv9<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        public ow9<? extends T> C;
        public boolean F;
        public final AtomicReference<p84> m;

        public a(oof<? super T> oofVar, ow9<? extends T> ow9Var) {
            super(oofVar);
            this.C = ow9Var;
            this.m = new AtomicReference<>();
        }

        @Override // defpackage.x1f, defpackage.vof
        public void cancel() {
            super.cancel();
            d94.dispose(this.m);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.F) {
                this.a.onComplete();
                return;
            }
            this.F = true;
            this.b = cpf.CANCELLED;
            ow9<? extends T> ow9Var = this.C;
            this.C = null;
            ow9Var.subscribe(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext((Object) t);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.m, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            a(t);
        }
    }

    public yy5(ww5<T> ww5Var, ow9<? extends T> ow9Var) {
        super(ww5Var);
        this.c = ow9Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
