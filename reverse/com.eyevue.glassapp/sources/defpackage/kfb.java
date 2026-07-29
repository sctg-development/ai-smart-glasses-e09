package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class kfb<T> extends x3<T, acg<T>> {
    public final d6e b;
    public final TimeUnit c;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super acg<T>> a;
        public final TimeUnit b;
        public final d6e c;
        public long d;
        public p84 e;

        public a(vgb<? super acg<T>> vgbVar, TimeUnit timeUnit, d6e d6eVar) {
            this.a = vgbVar;
            this.c = d6eVar;
            this.b = timeUnit;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            long jNow = this.c.now(this.b);
            long j = this.d;
            this.d = jNow;
            this.a.onNext(new acg(t, jNow - j, this.b));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.d = this.c.now(this.b);
                this.a.onSubscribe(this);
            }
        }
    }

    public kfb(eeb<T> eebVar, TimeUnit timeUnit, d6e d6eVar) {
        super(eebVar);
        this.b = d6eVar;
        this.c = timeUnit;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super acg<T>> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.c, this.b));
    }
}
