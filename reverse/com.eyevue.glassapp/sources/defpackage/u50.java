package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class u50 extends AtomicReferenceArray<vof> implements o84 {
    private static final long serialVersionUID = 2746389416410565408L;

    public u50(int capacity) {
        super(capacity);
    }

    @Override // defpackage.o84
    public void dispose() {
        vof andSet;
        if (get(0) != bpf.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                vof vofVar = get(i);
                bpf bpfVar = bpf.CANCELLED;
                if (vofVar != bpfVar && (andSet = getAndSet(i, bpfVar)) != bpfVar && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get(0) == bpf.CANCELLED;
    }

    public vof replaceResource(int index, vof resource) {
        vof vofVar;
        do {
            vofVar = get(index);
            if (vofVar == bpf.CANCELLED) {
                if (resource == null) {
                    return null;
                }
                resource.cancel();
                return null;
            }
        } while (!compareAndSet(index, vofVar, resource));
        return vofVar;
    }

    public boolean setResource(int index, vof resource) {
        vof vofVar;
        do {
            vofVar = get(index);
            if (vofVar == bpf.CANCELLED) {
                if (resource == null) {
                    return false;
                }
                resource.cancel();
                return false;
            }
        } while (!compareAndSet(index, vofVar, resource));
        if (vofVar == null) {
            return true;
        }
        vofVar.cancel();
        return true;
    }
}
