package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class y3e {
    private y3e() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> boolean a(Object obj, fm6<? super T, ? extends ai2> fm6Var, nh2 nh2Var) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((Callable) obj).call();
            ai2 ai2Var = a05Var != null ? (ai2) d3b.requireNonNull(fm6Var.apply(a05Var), "The mapper returned a null CompletableSource") : null;
            if (ai2Var == null) {
                vr4.complete(nh2Var);
            } else {
                ai2Var.subscribe(nh2Var);
            }
            return true;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, nh2Var);
            return true;
        }
    }

    public static <T, R> boolean b(Object obj, fm6<? super T, ? extends ow9<? extends R>> fm6Var, vgb<? super R> vgbVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((Callable) obj).call();
            ow9 ow9Var = a05Var != null ? (ow9) d3b.requireNonNull(fm6Var.apply(a05Var), "The mapper returned a null MaybeSource") : null;
            if (ow9Var == null) {
                vr4.complete(vgbVar);
            } else {
                ow9Var.subscribe(kx9.create(vgbVar));
            }
            return true;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
            return true;
        }
    }

    public static <T, R> boolean c(Object obj, fm6<? super T, ? extends o2f<? extends R>> fm6Var, vgb<? super R> vgbVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((Callable) obj).call();
            o2f o2fVar = a05Var != null ? (o2f) d3b.requireNonNull(fm6Var.apply(a05Var), "The mapper returned a null SingleSource") : null;
            if (o2fVar == null) {
                vr4.complete(vgbVar);
            } else {
                o2fVar.subscribe(c3f.create(vgbVar));
            }
            return true;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
            return true;
        }
    }
}
