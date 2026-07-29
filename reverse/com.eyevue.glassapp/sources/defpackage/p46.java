package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class p46<T> extends m1<T, T> {
    public final ez0<T, T, T> c;

    public static final class a<T> extends z<T, T> {
        private static final long serialVersionUID = 821363947659780367L;
        public final ez0<T, T, T> C;

        public a(@iya oof<? super T> downstream, @iya ez0<T, T, T> reducer) {
            super(downstream);
            this.C = reducer;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.z, defpackage.oof
        public void onNext(T t) {
            Object andSet = this.m.get();
            if (andSet != null) {
                andSet = this.m.getAndSet(null);
            }
            if (andSet == null) {
                this.m.lazySet((R) t);
            } else {
                try {
                    AtomicReference<R> atomicReference = this.m;
                    T tApply = this.C.apply((T) andSet, t);
                    Objects.requireNonNull(tApply, "The reducer returned a null value");
                    atomicReference.lazySet((R) tApply);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.b.cancel();
                    onError(th);
                    return;
                }
            }
            b();
        }
    }

    public p46(@iya vw5<T> source, @iya ez0<T, T, T> reducer) {
        super(source);
        this.c = reducer;
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
