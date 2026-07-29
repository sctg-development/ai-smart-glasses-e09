package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class az5<T> extends n1<T, T> {
    public final o2f<? extends T> c;

    public static final class a<T> extends x1f<T, T> implements m1f<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        public o2f<? extends T> C;
        public final AtomicReference<p84> m;

        public a(oof<? super T> oofVar, o2f<? extends T> o2fVar) {
            super(oofVar);
            this.C = o2fVar;
            this.m = new AtomicReference<>();
        }

        @Override // defpackage.x1f, defpackage.vof
        public void cancel() {
            super.cancel();
            d94.dispose(this.m);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = cpf.CANCELLED;
            o2f<? extends T> o2fVar = this.C;
            this.C = null;
            o2fVar.subscribe(this);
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

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.m, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            a(t);
        }
    }

    public az5(ww5<T> ww5Var, o2f<? extends T> o2fVar) {
        super(ww5Var);
        this.c = o2fVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
