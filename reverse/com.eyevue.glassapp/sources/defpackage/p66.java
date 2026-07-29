package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class p66 {

    public static final class a<T, R> extends vw5<R> {
        public final T b;
        public final im6<? super T, ? extends p1d<? extends R>> c;

        public a(T value, im6<? super T, ? extends p1d<? extends R>> mapper) {
            this.b = value;
            this.c = mapper;
        }

        @Override // defpackage.vw5
        public void subscribeActual(oof<? super R> oofVar) {
            try {
                p1d<? extends R> p1dVarApply = this.c.apply(this.b);
                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                p1d<? extends R> p1dVar = p1dVarApply;
                if (!(p1dVar instanceof sqf)) {
                    p1dVar.subscribe(oofVar);
                    return;
                }
                try {
                    Object obj = ((sqf) p1dVar).get();
                    if (obj == null) {
                        os4.complete(oofVar);
                    } else {
                        oofVar.onSubscribe(new u3e(oofVar, obj));
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    os4.error(th, oofVar);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                os4.error(th2, oofVar);
            }
        }
    }

    private p66() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> vw5<U> scalarXMap(final T value, final im6<? super T, ? extends p1d<? extends U>> mapper) {
        return dxd.onAssembly(new a(value, mapper));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(p1d<T> p1dVar, oof<? super R> oofVar, im6<? super T, ? extends p1d<? extends R>> im6Var) {
        if (!(p1dVar instanceof sqf)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((sqf) p1dVar).get();
            if (a05Var == null) {
                os4.complete(oofVar);
                return true;
            }
            try {
                p1d<? extends R> p1dVarApply = im6Var.apply(a05Var);
                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                p1d<? extends R> p1dVar2 = p1dVarApply;
                if (p1dVar2 instanceof sqf) {
                    try {
                        Object obj = ((sqf) p1dVar2).get();
                        if (obj == null) {
                            os4.complete(oofVar);
                            return true;
                        }
                        oofVar.onSubscribe(new u3e(oofVar, obj));
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        os4.error(th, oofVar);
                        return true;
                    }
                } else {
                    p1dVar2.subscribe(oofVar);
                }
                return true;
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                os4.error(th2, oofVar);
                return true;
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            os4.error(th3, oofVar);
            return true;
        }
    }
}
