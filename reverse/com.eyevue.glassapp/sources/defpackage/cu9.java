package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cu9<T, R> extends vw5<R> {
    public final nw9<T> b;
    public final im6<? super T, ? extends p1d<? extends R>> c;

    public cu9(nw9<T> source, im6<? super T, ? extends p1d<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe(new a(s, this.c));
    }

    public static final class a<T, R> extends AtomicReference<vof> implements u76<R>, yv9<T>, vof {
        private static final long serialVersionUID = -8948264376121066672L;
        public final oof<? super R> a;
        public final im6<? super T, ? extends p1d<? extends R>> b;
        public o84 c;
        public final AtomicLong d = new AtomicLong();

        public a(oof<? super R> downstream, im6<? super T, ? extends p1d<? extends R>> mapper) {
            this.a = downstream;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.dispose();
            bpf.cancel(this);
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
        public void onNext(R t) {
            this.a.onNext(t);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T t) {
            try {
                p1d<? extends R> p1dVarApply = this.b.apply(t);
                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                p1d<? extends R> p1dVar = p1dVarApply;
                if (get() != bpf.CANCELLED) {
                    p1dVar.subscribe(this);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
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
