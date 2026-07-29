package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class o66 {

    public static final class a<T, R> extends ww5<R> {
        public final T b;
        public final fm6<? super T, ? extends p1d<? extends R>> c;

        public a(T t, fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
            this.b = t;
            this.c = fm6Var;
        }

        @Override // defpackage.ww5
        public void subscribeActual(oof<? super R> oofVar) {
            try {
                p1d p1dVar = (p1d) d3b.requireNonNull(this.c.apply(this.b), "The mapper returned a null Publisher");
                if (!(p1dVar instanceof Callable)) {
                    p1dVar.subscribe(oofVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) p1dVar).call();
                    if (objCall == null) {
                        ps4.complete(oofVar);
                    } else {
                        oofVar.onSubscribe(new v3e(oofVar, objCall));
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    ps4.error(th, oofVar);
                }
            } catch (Throwable th2) {
                ps4.error(th2, oofVar);
            }
        }
    }

    private o66() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> ww5<U> scalarXMap(T t, fm6<? super T, ? extends p1d<? extends U>> fm6Var) {
        return exd.onAssembly(new a(t, fm6Var));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(p1d<T> p1dVar, oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        if (!(p1dVar instanceof Callable)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((Callable) p1dVar).call();
            if (a05Var == null) {
                ps4.complete(oofVar);
                return true;
            }
            try {
                p1d p1dVar2 = (p1d) d3b.requireNonNull(fm6Var.apply(a05Var), "The mapper returned a null Publisher");
                if (p1dVar2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) p1dVar2).call();
                        if (objCall == null) {
                            ps4.complete(oofVar);
                            return true;
                        }
                        oofVar.onSubscribe(new v3e(oofVar, objCall));
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        ps4.error(th, oofVar);
                        return true;
                    }
                } else {
                    p1dVar2.subscribe(oofVar);
                }
                return true;
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                ps4.error(th2, oofVar);
                return true;
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            ps4.error(th3, oofVar);
            return true;
        }
    }
}
