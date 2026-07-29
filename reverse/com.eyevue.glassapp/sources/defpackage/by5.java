package defpackage;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class by5<T, A, R> extends oxe<R> implements lo6<R> {
    public final vw5<T> a;
    public final Collector<? super T, A, R> b;

    public static final class a<T, A, R> implements u76<T>, o84 {
        public final l1f<? super R> a;
        public final BiConsumer<A, T> b;
        public final Function<A, R> c;
        public vof d;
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
            this.d.cancel();
            this.d = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = bpf.CANCELLED;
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

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
                return;
            }
            this.e = true;
            this.d = bpf.CANCELLED;
            this.f = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.f, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(@iya vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public by5(vw5<T> source, Collector<? super T, A, R> collector) {
        this.a = source;
        this.b = collector;
    }

    @Override // defpackage.lo6
    public vw5<R> fuseToFlowable() {
        return new ay5(this.a, this.b);
    }

    @Override // defpackage.oxe
    public void subscribeActual(@iya l1f<? super R> observer) {
        try {
            this.a.subscribe((u76) new a(observer, this.b.supplier().get(), this.b.accumulator(), this.b.finisher()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
