package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface ooe {

    public static final class a {
        public static boolean isSettingsStale(@dza ooe ooeVar) {
            return false;
        }

        @k1b
        public static Object updateSettings(@dza ooe ooeVar, @dza uy2<? super u1h> uy2Var) {
            return u1h.a;
        }
    }

    @k1b
    Double getSamplingRate();

    @k1b
    Boolean getSessionEnabled();

    @k1b
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774 */
    dl4 mo2407getSessionRestartTimeoutFghU774();

    boolean isSettingsStale();

    @k1b
    Object updateSettings(@dza uy2<? super u1h> uy2Var);
}
