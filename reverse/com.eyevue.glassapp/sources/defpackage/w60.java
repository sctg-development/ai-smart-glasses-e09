package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class w60 {
    public static final int a;

    static {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            t08.checkNotNullExpressionValue(property, "getProperty(...)");
            objM3125constructorimpl = lpd.m3125constructorimpl(tlf.toIntOrNull(property));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = null;
        }
        Integer num = (Integer) objM3125constructorimpl;
        a = num != null ? num.intValue() : 2097152;
    }
}
