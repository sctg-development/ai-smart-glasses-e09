package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xy5<T> extends m1<T, T> {
    public final zh2 c;

    public xy5(vw5<T> source, zh2 other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }

    public static final class a<T> extends AtomicReference<o84> implements u76<T>, mh2, vof {
        private static final long serialVersionUID = -7346385463600070225L;
        public final oof<? super T> a;
        public vof b;
        public zh2 c;
        public boolean d;

        public a(oof<? super T> actual, zh2 other) {
            this.a = actual;
            this.c = other;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
            c94.dispose(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                this.a.onComplete();
                return;
            }
            this.d = true;
            this.b = bpf.CANCELLED;
            zh2 zh2Var = this.c;
            this.c = null;
            zh2Var.subscribe(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.b.request(n);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }
}
