package defpackage;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class i5b<T, A, R> extends c4b<R> {
    public final c4b<T> a;
    public final Collector<? super T, A, R> b;

    public static final class a<T, A, R> extends ew3<R> implements wgb<T> {
        private static final long serialVersionUID = -229544830565448758L;
        public final BiConsumer<A, T> C;
        public final Function<A, R> F;
        public o84 H;
        public boolean L;
        public A M;

        public a(wgb<? super R> downstream, A container, BiConsumer<A, T> accumulator, Function<A, R> finisher) {
            super(downstream);
            this.M = container;
            this.C = accumulator;
            this.F = finisher;
        }

        @Override // defpackage.ew3, defpackage.o84
        public void dispose() {
            super.dispose();
            this.H.dispose();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.L) {
                return;
            }
            this.L = true;
            this.H = c94.DISPOSED;
            A a = this.M;
            this.M = null;
            try {
                R rApply = this.F.apply(a);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                complete(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.L) {
                dxd.onError(t);
                return;
            }
            this.L = true;
            this.H = c94.DISPOSED;
            this.M = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.L) {
                return;
            }
            try {
                this.C.accept(this.M, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.H.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.H, d)) {
                this.H = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public i5b(c4b<T> source, Collector<? super T, A, R> collector) {
        this.a = source;
        this.b = collector;
    }

    @Override // defpackage.c4b
    public void subscribeActual(@iya wgb<? super R> observer) {
        try {
            this.a.subscribe(new a(observer, this.b.supplier().get(), this.b.accumulator(), this.b.finisher()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
