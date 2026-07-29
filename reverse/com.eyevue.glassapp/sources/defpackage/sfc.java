package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
public final class sfc {
    private sfc() {
    }

    public static boolean a(@tv1 Throwable t, Class<? extends Throwable> expectedClass) {
        return expectedClass.isInstance(t);
    }

    public static void b(Throwable t) {
        bqc.checkNotNull(t);
        if (t instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
