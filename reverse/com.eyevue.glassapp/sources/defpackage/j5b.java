package defpackage;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class j5b<T, A, R> extends oxe<R> implements po6<R> {
    public final c4b<T> a;
    public final Collector<? super T, A, R> b;

    public static final class a<T, A, R> implements wgb<T>, o84 {
        public final l1f<? super R> a;
        public final BiConsumer<A, T> b;
        public final Function<A, R> c;
        public o84 d;
        public boolean e;
        public A f;

        public a(l1f<? super R> downstream, A container, BiConsumer<A, T> accumulator, Function<A, R> finisher) {
            this.a = downstream;
            this.f = container;
            this.b = accumulator;
            this.c = finisher;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
            this.d = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = c94.DISPOSED;
            A a = this.f;
            this.f = null;
            try {
                R rApply = this.c.apply(a);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                this.a.onSuccess(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
                return;
            }
            this.e = true;
            this.d = c94.DISPOSED;
            this.f = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.f, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public j5b(c4b<T> source, Collector<? super T, A, R> collector) {
        this.a = source;
        this.b = collector;
    }

    @Override // defpackage.po6
    public c4b<R> fuseToObservable() {
        return new i5b(this.a, this.b);
    }

    @Override // defpackage.oxe
    public void subscribeActual(@iya l1f<? super R> observer) {
        try {
            this.a.subscribe(new a(observer, this.b.supplier().get(), this.b.accumulator(), this.b.finisher()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
