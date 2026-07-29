package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class qh2<T> extends fr9<T> {
    public final zh2 a;
    public final im6<? super Throwable, ? extends T> b;

    public static final class a<T> implements mh2, o84 {
        public final yv9<? super T> a;
        public final im6<? super Throwable, ? extends T> b;
        public o84 c;

        public a(yv9<? super T> actual, im6<? super Throwable, ? extends T> itemSupplier) {
            this.a = actual;
            this.b = itemSupplier;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            try {
                T tApply = this.b.apply(e);
                Objects.requireNonNull(tApply, "The itemSupplier returned a null value");
                this.a.onSuccess(tApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public qh2(zh2 source, im6<? super Throwable, ? extends T> valueSupplier) {
        this.a = source;
        this.b = valueSupplier;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
