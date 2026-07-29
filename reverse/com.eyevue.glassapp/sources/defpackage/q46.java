package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class q46<T, R> extends m1<T, R> {
    public final ez0<R, ? super T, R> c;
    public final sqf<R> d;

    public static final class a<T, R> extends z<T, R> {
        private static final long serialVersionUID = 8255923705960622424L;
        public final ez0<R, ? super T, R> C;
        public final sqf<R> F;

        public a(@iya oof<? super R> downstream, @iya sqf<R> supplier, @iya ez0<R, ? super T, R> reducer) {
            super(downstream);
            this.C = reducer;
            this.F = supplier;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.z, defpackage.oof
        public void onNext(T t) {
            R andSet = this.m.get();
            if (andSet != null) {
                andSet = this.m.getAndSet(null);
            }
            try {
                if (andSet == null) {
                    AtomicReference<R> atomicReference = this.m;
                    ez0<R, ? super T, R> ez0Var = this.C;
                    R r = this.F.get();
                    Objects.requireNonNull(r, "The supplier returned a null value");
                    R rApply = ez0Var.apply(r, (Object) t);
                    Objects.requireNonNull(rApply, "The reducer returned a null value");
                    atomicReference.lazySet(rApply);
                } else {
                    AtomicReference<R> atomicReference2 = this.m;
                    R rApply2 = this.C.apply(andSet, (Object) t);
                    Objects.requireNonNull(rApply2, "The reducer returned a null value");
                    atomicReference2.lazySet(rApply2);
                }
                b();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.b.cancel();
                onError(th);
            }
        }
    }

    public q46(@iya vw5<T> source, @iya sqf<R> supplier, @iya ez0<R, ? super T, R> reducer) {
        super(source);
        this.c = reducer;
        this.d = supplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.d, this.c));
    }
}
