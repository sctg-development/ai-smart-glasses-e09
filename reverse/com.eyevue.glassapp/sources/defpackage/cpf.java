package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public enum cpf implements vof {
    CANCELLED;

    public static void deferredRequest(AtomicReference<vof> atomicReference, AtomicLong atomicLong, long j) {
        vof vofVar = atomicReference.get();
        if (vofVar != null) {
            vofVar.request(j);
            return;
        }
        if (validate(j)) {
            xm0.add(atomicLong, j);
            vof vofVar2 = atomicReference.get();
            if (vofVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    vofVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<vof> atomicReference, AtomicLong atomicLong, vof vofVar) {
        if (!setOnce(atomicReference, vofVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        vofVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<vof> atomicReference, vof vofVar) {
        vof vofVar2;
        do {
            vofVar2 = atomicReference.get();
            if (vofVar2 == CANCELLED) {
                if (vofVar == null) {
                    return false;
                }
                vofVar.cancel();
                return false;
            }
        } while (!fra.a(atomicReference, vofVar2, vofVar));
        return true;
    }

    public static void reportMoreProduced(long j) {
        exd.onError(new tzc("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        exd.onError(new tzc("Subscription already set!"));
    }

    public static boolean set(AtomicReference<vof> atomicReference, vof vofVar) {
        vof vofVar2;
        do {
            vofVar2 = atomicReference.get();
            if (vofVar2 == CANCELLED) {
                if (vofVar == null) {
                    return false;
                }
                vofVar.cancel();
                return false;
            }
        } while (!fra.a(atomicReference, vofVar2, vofVar));
        if (vofVar2 == null) {
            return true;
        }
        vofVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<vof> atomicReference, vof vofVar) {
        d3b.requireNonNull(vofVar, "s is null");
        if (fra.a(atomicReference, null, vofVar)) {
            return true;
        }
        vofVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(vof vofVar, vof vofVar2) {
        if (vofVar2 == null) {
            exd.onError(new NullPointerException("next is null"));
            return false;
        }
        if (vofVar == null) {
            return true;
        }
        vofVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.vof
    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<vof> atomicReference) {
        vof andSet;
        vof vofVar = atomicReference.get();
        cpf cpfVar = CANCELLED;
        if (vofVar == cpfVar || (andSet = atomicReference.getAndSet(cpfVar)) == cpfVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        exd.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<vof> atomicReference, vof vofVar, long j) {
        if (!setOnce(atomicReference, vofVar)) {
            return false;
        }
        vofVar.request(j);
        return true;
    }
}
