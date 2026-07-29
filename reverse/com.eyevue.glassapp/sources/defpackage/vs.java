package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vs {
    @dza
    public static final rd6 getAndroidBold(@dza rd6.a aVar) {
        return aVar.getW600();
    }

    public static final int getAndroidTypefaceStyle(boolean z, boolean z2) {
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    /* JADX INFO: renamed from: getAndroidTypefaceStyle-FO1MlWM, reason: not valid java name */
    public static final int m4922getAndroidTypefaceStyleFO1MlWM(@dza rd6 rd6Var, int i) {
        return getAndroidTypefaceStyle(rd6Var.compareTo(getAndroidBold(rd6.b)) >= 0, nd6.m3390equalsimpl0(i, nd6.b.m3396getItalic_LCdwA()));
    }
}
