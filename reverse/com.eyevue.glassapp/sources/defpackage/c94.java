package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public enum c94 implements o84 {
    DISPOSED;

    public static boolean dispose(AtomicReference<o84> field) {
        o84 andSet;
        o84 o84Var = field.get();
        c94 c94Var = DISPOSED;
        if (o84Var == c94Var || (andSet = field.getAndSet(c94Var)) == c94Var) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(o84 d) {
        return d == DISPOSED;
    }

    public static boolean replace(AtomicReference<o84> field, o84 d) {
        o84 o84Var;
        do {
            o84Var = field.get();
            if (o84Var == DISPOSED) {
                if (d == null) {
                    return false;
                }
                d.dispose();
                return false;
            }
        } while (!fra.a(field, o84Var, d));
        return true;
    }

    public static void reportDisposableSet() {
        dxd.onError(new szc("Disposable already set!"));
    }

    public static boolean set(AtomicReference<o84> field, o84 d) {
        o84 o84Var;
        do {
            o84Var = field.get();
            if (o84Var == DISPOSED) {
                if (d == null) {
                    return false;
                }
                d.dispose();
                return false;
            }
        } while (!fra.a(field, o84Var, d));
        if (o84Var == null) {
            return true;
        }
        o84Var.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<o84> field, o84 d) {
        Objects.requireNonNull(d, "d is null");
        if (fra.a(field, null, d)) {
            return true;
        }
        d.dispose();
        if (field.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<o84> field, o84 d) {
        if (fra.a(field, null, d)) {
            return true;
        }
        if (field.get() != DISPOSED) {
            return false;
        }
        d.dispose();
        return false;
    }

    public static boolean validate(o84 current, o84 next) {
        if (next == null) {
            dxd.onError(new NullPointerException("next is null"));
            return false;
        }
        if (current == null) {
            return true;
        }
        next.dispose();
        reportDisposableSet();
        return false;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.o84
    public void dispose() {
    }
}
