package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class x3e {
    private x3e() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> boolean a(Object obj, im6<? super T, ? extends zh2> im6Var, mh2 mh2Var) {
        zh2 zh2Var;
        if (!(obj instanceof sqf)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((sqf) obj).get();
            if (a05Var != null) {
                zh2 zh2VarApply = im6Var.apply(a05Var);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2Var = zh2VarApply;
            } else {
                zh2Var = null;
            }
            if (zh2Var == null) {
                ur4.complete(mh2Var);
            } else {
                zh2Var.subscribe(mh2Var);
            }
            return true;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, mh2Var);
            return true;
        }
    }

    public static <T, R> boolean b(Object obj, im6<? super T, ? extends nw9<? extends R>> im6Var, wgb<? super R> wgbVar) {
        nw9<? extends R> nw9Var;
        if (!(obj instanceof sqf)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((sqf) obj).get();
            if (a05Var != null) {
                nw9<? extends R> nw9VarApply = im6Var.apply(a05Var);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9Var = nw9VarApply;
            } else {
                nw9Var = null;
            }
            if (nw9Var == null) {
                ur4.complete(wgbVar);
            } else {
                nw9Var.subscribe(lx9.create(wgbVar));
            }
            return true;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, wgbVar);
            return true;
        }
    }

    public static <T, R> boolean c(Object obj, im6<? super T, ? extends n2f<? extends R>> im6Var, wgb<? super R> wgbVar) {
        n2f<? extends R> n2fVar;
        if (!(obj instanceof sqf)) {
            return false;
        }
        try {
            a05 a05Var = (Object) ((sqf) obj).get();
            if (a05Var != null) {
                n2f<? extends R> n2fVarApply = im6Var.apply(a05Var);
                Objects.requireNonNull(n2fVarApply, "The mapper returned a null SingleSource");
                n2fVar = n2fVarApply;
            } else {
                n2fVar = null;
            }
            if (n2fVar == null) {
                ur4.complete(wgbVar);
            } else {
                n2fVar.subscribe(d3f.create(wgbVar));
            }
            return true;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, wgbVar);
            return true;
        }
    }
}
