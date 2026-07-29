package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class v50 extends AtomicReferenceArray<vof> implements p84 {
    private static final long serialVersionUID = 2746389416410565408L;

    public v50(int i) {
        super(i);
    }

    @Override // defpackage.p84
    public void dispose() {
        vof andSet;
        if (get(0) != cpf.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                vof vofVar = get(i);
                cpf cpfVar = cpf.CANCELLED;
                if (vofVar != cpfVar && (andSet = getAndSet(i, cpfVar)) != cpfVar && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get(0) == cpf.CANCELLED;
    }

    public vof replaceResource(int i, vof vofVar) {
        vof vofVar2;
        do {
            vofVar2 = get(i);
            if (vofVar2 == cpf.CANCELLED) {
                if (vofVar == null) {
                    return null;
                }
                vofVar.cancel();
                return null;
            }
        } while (!compareAndSet(i, vofVar2, vofVar));
        return vofVar2;
    }

    public boolean setResource(int i, vof vofVar) {
        vof vofVar2;
        do {
            vofVar2 = get(i);
            if (vofVar2 == cpf.CANCELLED) {
                if (vofVar == null) {
                    return false;
                }
                vofVar.cancel();
                return false;
            }
        } while (!compareAndSet(i, vofVar2, vofVar));
        if (vofVar2 == null) {
            return true;
        }
        vofVar2.cancel();
        return true;
    }
}
