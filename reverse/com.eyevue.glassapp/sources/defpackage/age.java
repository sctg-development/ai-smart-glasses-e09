package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@kpd
@nxe(version = "1.3")
public abstract class age<T> {
    @k1b
    public abstract Object yield(T t, @dza uy2<? super u1h> uy2Var);

    @k1b
    public final Object yieldAll(@dza Iterable<? extends T> iterable, @dza uy2<? super u1h> uy2Var) {
        Object objYieldAll;
        return (!((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) && (objYieldAll = yieldAll(iterable.iterator(), uy2Var)) == w08.getCOROUTINE_SUSPENDED()) ? objYieldAll : u1h.a;
    }

    @k1b
    public abstract Object yieldAll(@dza Iterator<? extends T> it, @dza uy2<? super u1h> uy2Var);

    @k1b
    public final Object yieldAll(@dza yfe<? extends T> yfeVar, @dza uy2<? super u1h> uy2Var) {
        Object objYieldAll = yieldAll(yfeVar.iterator(), uy2Var);
        return objYieldAll == w08.getCOROUTINE_SUSPENDED() ? objYieldAll : u1h.a;
    }
}
