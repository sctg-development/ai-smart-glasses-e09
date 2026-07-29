package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qe2<R> extends vw5<R> {
    public final zh2 b;
    public final p1d<? extends R> c;

    public qe2(zh2 source, p1d<? extends R> other) {
        this.b = source;
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new a(s, this.c));
    }

    public static final class a<R> extends AtomicReference<vof> implements u76<R>, mh2, vof {
        private static final long serialVersionUID = -8948264376121066672L;
        public final oof<? super R> a;
        public p1d<? extends R> b;
        public o84 c;
        public final AtomicLong d = new AtomicLong();

        public a(oof<? super R> downstream, p1d<? extends R> other) {
            this.a = downstream;
            this.b = other;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.dispose();
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            p1d<? extends R> p1dVar = this.b;
            if (p1dVar == null) {
                this.a.onComplete();
            } else {
                this.b = null;
                p1dVar.subscribe(this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(R t) {
            this.a.onNext(t);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this, this.d, n);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this, this.d, s);
        }
    }
}
