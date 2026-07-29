package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class v2f<T> extends oxe<bcg<T>> {
    public final n2f<T> a;
    public final TimeUnit b;
    public final e6e c;
    public final boolean d;

    public static final class a<T> implements l1f<T>, o84 {
        public final l1f<? super bcg<T>> a;
        public final TimeUnit b;
        public final e6e c;
        public final long d;
        public o84 e;

        public a(l1f<? super bcg<T>> downstream, TimeUnit unit, e6e scheduler, boolean start) {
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

        @Override // defpackage.l1f
        public void onError(@iya Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(@iya T t) {
            this.a.onSuccess(new bcg(t, this.c.now(this.b) - this.d, this.b));
        }
    }

    public v2f(n2f<T> source, TimeUnit unit, e6e scheduler, boolean start) {
        this.a = source;
        this.b = unit;
        this.c = scheduler;
        this.d = start;
    }

    @Override // defpackage.oxe
    public void subscribeActual(@iya l1f<? super bcg<T>> observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d));
    }
}
