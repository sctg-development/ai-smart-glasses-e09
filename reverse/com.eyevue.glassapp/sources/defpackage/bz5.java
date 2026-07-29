package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bz5<T> extends m1<T, T> {
    public final n2f<? extends T> c;

    public static final class a<T> extends w1f<T, T> implements l1f<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        public n2f<? extends T> C;
        public final AtomicReference<o84> m;

        public a(oof<? super T> actual, n2f<? extends T> other) {
            super(actual);
            this.C = other;
            this.m = new AtomicReference<>();
        }

        @Override // defpackage.w1f, defpackage.vof
        public void cancel() {
            super.cancel();
            c94.dispose(this.m);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = bpf.CANCELLED;
            n2f<? extends T> n2fVar = this.C;
            this.C = null;
            n2fVar.subscribe(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext((Object) t);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            c94.setOnce(this.m, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            a(t);
        }
    }

    public bz5(vw5<T> source, n2f<? extends T> other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
