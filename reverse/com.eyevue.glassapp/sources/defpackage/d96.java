package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class d96<T> extends n1<T, acg<T>> {
    public final d6e c;
    public final TimeUnit d;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super acg<T>> a;
        public final TimeUnit b;
        public final d6e c;
        public vof d;
        public long e;

        public a(oof<? super acg<T>> oofVar, TimeUnit timeUnit, d6e d6eVar) {
            this.a = oofVar;
            this.c = d6eVar;
            this.b = timeUnit;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long jNow = this.c.now(this.b);
            long j = this.e;
            this.e = jNow;
            this.a.onNext(new acg(t, jNow - j, this.b));
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.e = this.c.now(this.b);
                this.d = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }
    }

    public d96(ww5<T> ww5Var, TimeUnit timeUnit, d6e d6eVar) {
        super(ww5Var);
        this.c = d6eVar;
        this.d = timeUnit;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super acg<T>> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.d, this.c));
    }
}
