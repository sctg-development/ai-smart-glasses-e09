package defpackage;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class e1f<T, R> extends fr9<R> {
    public final oxe<T> a;
    public final im6<? super T, Optional<? extends R>> b;

    public static final class a<T, R> implements l1f<T>, o84 {
        public final yv9<? super R> a;
        public final im6<? super T, Optional<? extends R>> b;
        public o84 c;

        public a(yv9<? super R> downstream, im6<? super T, Optional<? extends R>> mapper) {
            this.a = downstream;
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

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            try {
                Optional<? extends R> optionalApply = this.b.apply(t);
                Objects.requireNonNull(optionalApply, "The mapper returned a null item");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    this.a.onSuccess(optional.get());
                } else {
                    this.a.onComplete();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public e1f(oxe<T> source, im6<? super T, Optional<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
