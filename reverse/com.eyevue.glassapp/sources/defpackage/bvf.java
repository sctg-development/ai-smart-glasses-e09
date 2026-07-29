package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bvf {
    public static final int a = Runtime.getRuntime().availableProcessors();

    public static final int getAVAILABLE_PROCESSORS() {
        return a;
    }

    @k1b
    public static final String systemProp(@dza String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
