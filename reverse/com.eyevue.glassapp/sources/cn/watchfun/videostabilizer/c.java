package cn.watchfun.videostabilizer;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[StabilizationMode.values().length];
        a = iArr;
        try {
            iArr[StabilizationMode.LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[StabilizationMode.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[StabilizationMode.AGGRESSIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
