package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class lfb<T> extends w3<T, bcg<T>> {
    public final e6e b;
    public final TimeUnit c;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super bcg<T>> a;
        public final TimeUnit b;
        public final e6e c;
        public long d;
        public o84 e;

        public a(wgb<? super bcg<T>> actual, TimeUnit unit, e6e scheduler) {
            this.a = actual;
            this.c = scheduler;
            this.b = unit;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            long jNow = this.c.now(this.b);
            long j = this.d;
            this.d = jNow;
            this.a.onNext(new bcg(t, jNow - j, this.b));
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.d = this.c.now(this.b);
                this.a.onSubscribe(this);
            }
        }
    }

    public lfb(deb<T> source, TimeUnit unit, e6e scheduler) {
        super(source);
        this.b = scheduler;
        this.c = unit;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super bcg<T>> t) {
        this.a.subscribe(new a(t, this.c, this.b));
    }
}
