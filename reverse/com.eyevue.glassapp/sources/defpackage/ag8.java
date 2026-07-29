package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ag8 {
    private ag8() {
    }

    @l1b
    public static String detectVersion() {
        try {
            return fg8.m.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
