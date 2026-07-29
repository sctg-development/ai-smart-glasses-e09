package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public enum d94 implements p84 {
    DISPOSED;

    public static boolean dispose(AtomicReference<p84> atomicReference) {
        p84 andSet;
        p84 p84Var = atomicReference.get();
        d94 d94Var = DISPOSED;
        if (p84Var == d94Var || (andSet = atomicReference.getAndSet(d94Var)) == d94Var) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(p84 p84Var) {
        return p84Var == DISPOSED;
    }

    public static boolean replace(AtomicReference<p84> atomicReference, p84 p84Var) {
        p84 p84Var2;
        do {
            p84Var2 = atomicReference.get();
            if (p84Var2 == DISPOSED) {
                if (p84Var == null) {
                    return false;
                }
                p84Var.dispose();
                return false;
            }
        } while (!fra.a(atomicReference, p84Var2, p84Var));
        return true;
    }

    public static void reportDisposableSet() {
        exd.onError(new tzc("Disposable already set!"));
    }

    public static boolean set(AtomicReference<p84> atomicReference, p84 p84Var) {
        p84 p84Var2;
        do {
            p84Var2 = atomicReference.get();
            if (p84Var2 == DISPOSED) {
                if (p84Var == null) {
                    return false;
                }
                p84Var.dispose();
                return false;
            }
        } while (!fra.a(atomicReference, p84Var2, p84Var));
        if (p84Var2 == null) {
            return true;
        }
        p84Var2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<p84> atomicReference, p84 p84Var) {
        d3b.requireNonNull(p84Var, "d is null");
        if (fra.a(atomicReference, null, p84Var)) {
            return true;
        }
        p84Var.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<p84> atomicReference, p84 p84Var) {
        if (fra.a(atomicReference, null, p84Var)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        p84Var.dispose();
        return false;
    }

    public static boolean validate(p84 p84Var, p84 p84Var2) {
        if (p84Var2 == null) {
            exd.onError(new NullPointerException("next is null"));
            return false;
        }
        if (p84Var == null) {
            return true;
        }
        p84Var2.dispose();
        reportDisposableSet();
        return false;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.p84
    public void dispose() {
    }
}
