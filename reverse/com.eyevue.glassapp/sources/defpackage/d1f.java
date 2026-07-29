package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class d1f<T, R> extends oxe<R> {
    public final n2f<? extends T> a;
    public final im6<? super T, ? extends R> b;

    public static final class a<T, R> implements l1f<T> {
        public final l1f<? super R> a;
        public final im6<? super T, ? extends R> b;

        public a(l1f<? super R> t, im6<? super T, ? extends R> mapper) {
            this.a = t;
            this.b = mapper;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.onSubscribe(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                R rApply = this.b.apply(value);
                Objects.requireNonNull(rApply, "The mapper function returned a null value.");
                this.a.onSuccess(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public d1f(n2f<? extends T> source, im6<? super T, ? extends R> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super R> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
