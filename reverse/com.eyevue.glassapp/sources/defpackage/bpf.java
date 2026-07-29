package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public enum bpf implements vof {
    CANCELLED;

    public static void deferredRequest(AtomicReference<vof> field, AtomicLong requested, long n) {
        vof vofVar = field.get();
        if (vofVar != null) {
            vofVar.request(n);
            return;
        }
        if (validate(n)) {
            wm0.add(requested, n);
            vof vofVar2 = field.get();
            if (vofVar2 != null) {
                long andSet = requested.getAndSet(0L);
                if (andSet != 0) {
                    vofVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<vof> field, AtomicLong requested, vof s) {
        if (!setOnce(field, s)) {
            return false;
        }
        long andSet = requested.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        s.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<vof> field, vof s) {
        vof vofVar;
        do {
            vofVar = field.get();
            if (vofVar == CANCELLED) {
                if (s == null) {
                    return false;
                }
                s.cancel();
                return false;
            }
        } while (!fra.a(field, vofVar, s));
        return true;
    }

    public static void reportMoreProduced(long n) {
        dxd.onError(new szc("More produced than requested: " + n));
    }

    public static void reportSubscriptionSet() {
        dxd.onError(new szc("Subscription already set!"));
    }

    public static boolean set(AtomicReference<vof> field, vof s) {
        vof vofVar;
        do {
            vofVar = field.get();
            if (vofVar == CANCELLED) {
                if (s == null) {
                    return false;
                }
                s.cancel();
                return false;
            }
        } while (!fra.a(field, vofVar, s));
        if (vofVar == null) {
            return true;
        }
        vofVar.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<vof> field, vof s) {
        Objects.requireNonNull(s, "s is null");
        if (fra.a(field, null, s)) {
            return true;
        }
        s.cancel();
        if (field.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(vof current, vof next) {
        if (next == null) {
            dxd.onError(new NullPointerException("next is null"));
            return false;
        }
        if (current == null) {
            return true;
        }
        next.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.vof
    public void request(long n) {
    }

    public static boolean cancel(AtomicReference<vof> field) {
        vof andSet;
        vof vofVar = field.get();
        bpf bpfVar = CANCELLED;
        if (vofVar == bpfVar || (andSet = field.getAndSet(bpfVar)) == bpfVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long n) {
        if (n > 0) {
            return true;
        }
        dxd.onError(new IllegalArgumentException("n > 0 required but it was " + n));
        return false;
    }

    public static boolean setOnce(AtomicReference<vof> field, vof s, long request) {
        if (!setOnce(field, s)) {
            return false;
        }
        s.request(request);
        return true;
    }
}
