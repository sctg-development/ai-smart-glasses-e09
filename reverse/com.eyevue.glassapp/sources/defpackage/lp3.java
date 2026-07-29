package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lp3 {
    public static final boolean a = avf.systemProp("kotlinx.coroutines.main.delay", false);

    @dza
    public static final pw3 b = initializeDefaultDelay();

    @dza
    public static final pw3 getDefaultDelay() {
        return b;
    }

    @o1d
    public static /* synthetic */ void getDefaultDelay$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final pw3 initializeDefaultDelay() {
        if (!a) {
            return kp3.F;
        }
        wd9 main = g84.getMain();
        return (zd9.isMissing(main) || !(main instanceof pw3)) ? kp3.F : (pw3) main;
    }
}
