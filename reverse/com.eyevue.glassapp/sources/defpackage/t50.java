package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class t50 extends AtomicReferenceArray<p84> implements p84 {
    private static final long serialVersionUID = 2746389416410565408L;

    public t50(int i) {
        super(i);
    }

    @Override // defpackage.p84
    public void dispose() {
        p84 andSet;
        if (get(0) != d94.DISPOSED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                p84 p84Var = get(i);
                d94 d94Var = d94.DISPOSED;
                if (p84Var != d94Var && (andSet = getAndSet(i, d94Var)) != d94Var && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get(0) == d94.DISPOSED;
    }

    public p84 replaceResource(int i, p84 p84Var) {
        p84 p84Var2;
        do {
            p84Var2 = get(i);
            if (p84Var2 == d94.DISPOSED) {
                p84Var.dispose();
                return null;
            }
        } while (!compareAndSet(i, p84Var2, p84Var));
        return p84Var2;
    }

    public boolean setResource(int i, p84 p84Var) {
        p84 p84Var2;
        do {
            p84Var2 = get(i);
            if (p84Var2 == d94.DISPOSED) {
                p84Var.dispose();
                return false;
            }
        } while (!compareAndSet(i, p84Var2, p84Var));
        if (p84Var2 == null) {
            return true;
        }
        p84Var2.dispose();
        return true;
    }
}
