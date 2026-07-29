package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class bx9<T> extends fr9<bcg<T>> {
    public final nw9<T> a;
    public final TimeUnit b;
    public final e6e c;
    public final boolean d;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super bcg<T>> a;
        public final TimeUnit b;
        public final e6e c;
        public final long d;
        public o84 e;

        public a(yv9<? super bcg<T>> downstream, TimeUnit unit, e6e scheduler, boolean start) {
            this.a = downstream;
            this.b = unit;
            this.c = scheduler;
            this.d = start ? scheduler.now(unit) : 0L;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(@iya Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(@iya T t) {
            this.a.onSuccess(new bcg(t, this.c.now(this.b) - this.d, this.b));
        }
    }

    public bx9(nw9<T> source, TimeUnit unit, e6e scheduler, boolean start) {
        this.a = source;
        this.b = unit;
        this.c = scheduler;
        this.d = start;
    }

    @Override // defpackage.fr9
    public void subscribeActual(@iya yv9<? super bcg<T>> observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d));
    }
}
