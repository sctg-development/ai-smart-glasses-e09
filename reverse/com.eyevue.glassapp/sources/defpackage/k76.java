package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class k76<T> extends m1<T, T> {
    public final int c;

    public static final class a<T> extends ArrayDeque<T> implements u76<T>, vof {
        private static final long serialVersionUID = -3807491841935125653L;
        public final oof<? super T> a;
        public final int b;
        public vof c;

        public a(oof<? super T> actual, int skip) {
            super(skip);
            this.a = actual;
            this.b = skip;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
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
            if (this.b == size()) {
                this.a.onNext(poll());
            } else {
                this.c.request(1L);
            }
            offer(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public k76(vw5<T> source, int skip) {
        super(source);
        this.c = skip;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
