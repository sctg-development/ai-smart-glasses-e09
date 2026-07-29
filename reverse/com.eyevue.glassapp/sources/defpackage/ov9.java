package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ov9<T, R> extends b3<T, R> {
    public final im6<? super T, ? extends R> b;

    public static final class a<T, R> implements yv9<T>, o84 {
        public final yv9<? super R> a;
        public final im6<? super T, ? extends R> b;
        public o84 c;

        public a(yv9<? super R> actual, im6<? super T, ? extends R> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            o84 o84Var = this.c;
            this.c = c94.DISPOSED;
            o84Var.dispose();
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
            this.a.onError(e);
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
            try {
                R rApply = this.b.apply(value);
                Objects.requireNonNull(rApply, "The mapper returned a null item");
                this.a.onSuccess(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public ov9(nw9<T> source, im6<? super T, ? extends R> mapper) {
        super(source);
        this.b = mapper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
