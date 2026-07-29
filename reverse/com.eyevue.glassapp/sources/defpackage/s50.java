package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class s50 extends AtomicReferenceArray<o84> implements o84 {
    private static final long serialVersionUID = 2746389416410565408L;

    public s50(int capacity) {
        super(capacity);
    }

    @Override // defpackage.o84
    public void dispose() {
        o84 andSet;
        if (get(0) != c94.DISPOSED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                o84 o84Var = get(i);
                c94 c94Var = c94.DISPOSED;
                if (o84Var != c94Var && (andSet = getAndSet(i, c94Var)) != c94Var && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get(0) == c94.DISPOSED;
    }

    public o84 replaceResource(int index, o84 resource) {
        o84 o84Var;
        do {
            o84Var = get(index);
            if (o84Var == c94.DISPOSED) {
                resource.dispose();
                return null;
            }
        } while (!compareAndSet(index, o84Var, resource));
        return o84Var;
    }

    public boolean setResource(int index, o84 resource) {
        o84 o84Var;
        do {
            o84Var = get(index);
            if (o84Var == c94.DISPOSED) {
                resource.dispose();
                return false;
            }
        } while (!compareAndSet(index, o84Var, resource));
        if (o84Var == null) {
            return true;
        }
        o84Var.dispose();
        return true;
    }
}
