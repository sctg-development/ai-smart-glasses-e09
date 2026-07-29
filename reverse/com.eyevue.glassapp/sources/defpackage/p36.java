package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class p36<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends R> c;
    public final im6<? super Throwable, ? extends R> d;
    public final sqf<? extends R> e;

    public static final class a<T, R> extends w1f<T, R> {
        private static final long serialVersionUID = 2757120512858778108L;
        public final im6<? super Throwable, ? extends R> C;
        public final sqf<? extends R> F;
        public final im6<? super T, ? extends R> m;

        public a(oof<? super R> actual, im6<? super T, ? extends R> onNextMapper, im6<? super Throwable, ? extends R> onErrorMapper, sqf<? extends R> onCompleteSupplier) {
            super(actual);
            this.m = onNextMapper;
            this.C = onErrorMapper;
            this.F = onCompleteSupplier;
        }

        @Override // defpackage.oof
        public void onComplete() {
            try {
                R r = this.F.get();
                Objects.requireNonNull(r, "The onComplete publisher returned is null");
                a(r);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            try {
                R rApply = this.C.apply(t);
                Objects.requireNonNull(rApply, "The onError publisher returned is null");
                a(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                R rApply = this.m.apply(t);
                Objects.requireNonNull(rApply, "The onNext publisher returned is null");
                this.d++;
                this.a.onNext(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public p36(vw5<T> source, im6<? super T, ? extends R> onNextMapper, im6<? super Throwable, ? extends R> onErrorMapper, sqf<? extends R> onCompleteSupplier) {
        super(source);
        this.c = onNextMapper;
        this.d = onErrorMapper;
        this.e = onCompleteSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e));
    }
}
