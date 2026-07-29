package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class fw9<T> extends b3<T, T> {
    public final im6<? super Throwable, ? extends T> b;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final im6<? super Throwable, ? extends T> b;
        public o84 c;

        public a(yv9<? super T> actual, im6<? super Throwable, ? extends T> valueSupplier) {
            this.a = actual;
            this.b = valueSupplier;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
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

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public fw9(nw9<T> source, im6<? super Throwable, ? extends T> itemSupplier) {
        super(source);
        this.b = itemSupplier;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
