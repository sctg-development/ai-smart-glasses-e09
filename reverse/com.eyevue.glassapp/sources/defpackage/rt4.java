package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rt4 {
    private rt4() {
        throw new IllegalStateException("No instances!");
    }

    public static String composeMessage(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void reportDoubleSubscription(Class<?> cls) {
        exd.onError(new tzc(composeMessage(cls.getName())));
    }

    public static boolean setOnce(AtomicReference<p84> atomicReference, p84 p84Var, Class<?> cls) {
        d3b.requireNonNull(p84Var, "next is null");
        if (fra.a(atomicReference, null, p84Var)) {
            return true;
        }
        p84Var.dispose();
        if (atomicReference.get() == d94.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }

    public static boolean validate(p84 p84Var, p84 p84Var2, Class<?> cls) {
        d3b.requireNonNull(p84Var2, "next is null");
        if (p84Var == null) {
            return true;
        }
        p84Var2.dispose();
        if (p84Var == d94.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }

    public static boolean validate(vof vofVar, vof vofVar2, Class<?> cls) {
        d3b.requireNonNull(vofVar2, "next is null");
        if (vofVar == null) {
            return true;
        }
        vofVar2.cancel();
        if (vofVar == cpf.CANCELLED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }

    public static boolean setOnce(AtomicReference<vof> atomicReference, vof vofVar, Class<?> cls) {
        d3b.requireNonNull(vofVar, "next is null");
        if (fra.a(atomicReference, null, vofVar)) {
            return true;
        }
        vofVar.cancel();
        if (atomicReference.get() == cpf.CANCELLED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }
}
