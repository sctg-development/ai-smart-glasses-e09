package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class e96<T> extends m1<T, bcg<T>> {
    public final e6e c;
    public final TimeUnit d;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super bcg<T>> a;
        public final TimeUnit b;
        public final e6e c;
        public vof d;
        public long e;

        public a(oof<? super bcg<T>> actual, TimeUnit unit, e6e scheduler) {
            this.a = actual;
            this.c = scheduler;
            this.b = unit;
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
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long jNow = this.c.now(this.b);
            long j = this.e;
            this.e = jNow;
            this.a.onNext(new bcg(t, jNow - j, this.b));
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.e = this.c.now(this.b);
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }
    }

    public e96(vw5<T> source, TimeUnit unit, e6e scheduler) {
        super(source);
        this.c = scheduler;
        this.d = unit;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super bcg<T>> s) {
        this.b.subscribe((u76) new a(s, this.d, this.c));
    }
}
