package defpackage;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class ay5<T, A, R> extends vw5<R> {
    public final vw5<T> b;
    public final Collector<? super T, A, R> c;

    public static final class a<T, A, R> extends kw3<R> implements u76<T> {
        private static final long serialVersionUID = -229544830565448758L;
        public final BiConsumer<A, T> L;
        public final Function<A, R> M;
        public vof N;
        public boolean Q;
        public A X;

        public a(oof<? super R> downstream, A container, BiConsumer<A, T> accumulator, Function<A, R> finisher) {
            super(downstream);
            this.X = container;
            this.L = accumulator;
            this.M = finisher;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.N.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            this.Q = true;
            this.N = bpf.CANCELLED;
            A a = this.X;
            this.X = null;
            try {
                R rApply = this.M.apply(a);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                complete(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.Q) {
                dxd.onError(t);
                return;
            }
            this.Q = true;
            this.N = bpf.CANCELLED;
            this.X = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q) {
                return;
            }
            try {
                this.L.accept(this.X, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.N.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(@iya vof s) {
            if (bpf.validate(this.N, s)) {
                this.N = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public ay5(vw5<T> source, Collector<? super T, A, R> collector) {
        this.b = source;
        this.c = collector;
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super R> s) {
        try {
            this.b.subscribe((u76) new a(s, this.c.supplier().get(), this.c.accumulator(), this.c.finisher()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
