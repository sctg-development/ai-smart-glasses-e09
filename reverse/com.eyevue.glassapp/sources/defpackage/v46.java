package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class v46<T> extends m1<T, T> {
    public final im6<? super Throwable, ? extends T> c;

    public static final class a<T> extends w1f<T, T> {
        private static final long serialVersionUID = -3740826063558713822L;
        public final im6<? super Throwable, ? extends T> m;

        public a(oof<? super T> actual, im6<? super Throwable, ? extends T> valueSupplier) {
            super(actual);
            this.m = valueSupplier;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            try {
                T tApply = this.m.apply(t);
                Objects.requireNonNull(tApply, "The valueSupplier returned a null value");
                a(tApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext((Object) t);
        }
    }

    public v46(vw5<T> source, im6<? super Throwable, ? extends T> valueSupplier) {
        super(source);
        this.c = valueSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
