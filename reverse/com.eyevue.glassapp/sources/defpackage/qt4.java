package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qt4 {
    private qt4() {
        throw new IllegalStateException("No instances!");
    }

    public static String composeMessage(String consumer) {
        return "It is not allowed to subscribe with a(n) " + consumer + " multiple times. Please create a fresh instance of " + consumer + " and subscribe that to the target source instead.";
    }

    public static void reportDoubleSubscription(Class<?> consumer) {
        dxd.onError(new szc(composeMessage(consumer.getName())));
    }

    public static boolean setOnce(AtomicReference<o84> upstream, o84 next, Class<?> observer) {
        Objects.requireNonNull(next, "next is null");
        if (fra.a(upstream, null, next)) {
            return true;
        }
        next.dispose();
        if (upstream.get() == c94.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(observer);
        return false;
    }

    public static boolean validate(o84 upstream, o84 next, Class<?> observer) {
        Objects.requireNonNull(next, "next is null");
        if (upstream == null) {
            return true;
        }
        next.dispose();
        if (upstream == c94.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(observer);
        return false;
    }

    public static boolean validate(vof upstream, vof next, Class<?> subscriber) {
        Objects.requireNonNull(next, "next is null");
        if (upstream == null) {
            return true;
        }
        next.cancel();
        if (upstream == bpf.CANCELLED) {
            return false;
        }
        reportDoubleSubscription(subscriber);
        return false;
    }

    public static boolean setOnce(AtomicReference<vof> upstream, vof next, Class<?> subscriber) {
        Objects.requireNonNull(next, "next is null");
        if (fra.a(upstream, null, next)) {
            return true;
        }
        next.cancel();
        if (upstream.get() == bpf.CANCELLED) {
            return false;
        }
        reportDoubleSubscription(subscriber);
        return false;
    }
}
