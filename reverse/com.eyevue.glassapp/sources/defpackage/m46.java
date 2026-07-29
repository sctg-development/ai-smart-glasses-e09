package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class m46<T> extends m1<T, T> {

    public static final class a<T> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = -3176480756392482682L;
        public final oof<? super T> a;
        public vof b;
        public boolean c;

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.c) {
                return;
            }
            if (get() != 0) {
                this.a.onNext(t);
                wm0.produced(this, 1L);
            } else {
                this.b.cancel();
                onError(new qfa("could not emit value due to lack of requests"));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }
    }

    public m46(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s));
    }
}
