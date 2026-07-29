package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h0f<T, R> extends vw5<R> {
    public final n2f<T> b;
    public final im6<? super T, ? extends p1d<? extends R>> c;

    public h0f(n2f<T> source, im6<? super T, ? extends p1d<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> downstream) {
        this.b.subscribe(new a(downstream, this.c));
    }

    public static final class a<S, T> extends AtomicLong implements l1f<S>, u76<T>, vof {
        private static final long serialVersionUID = 7759721921468635667L;
        public final oof<? super T> a;
        public final im6<? super S, ? extends p1d<? extends T>> b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public o84 d;

        public a(oof<? super T> actual, im6<? super S, ? extends p1d<? extends T>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.dispose();
            bpf.cancel(this.c);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.d = d;
            this.a.onSubscribe(this);
        }

        @Override // defpackage.l1f
        public void onSuccess(S value) {
            try {
                p1d<? extends T> p1dVarApply = this.b.apply(value);
                Objects.requireNonNull(p1dVarApply, "the mapper returned a null Publisher");
                p1d<? extends T> p1dVar = p1dVarApply;
                if (this.c.get() != bpf.CANCELLED) {
                    p1dVar.subscribe(this);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.c, this, n);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.c, this, s);
        }
    }
}
