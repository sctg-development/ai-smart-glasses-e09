package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o2g {
    public static final int a = 10;

    @dza
    public static final String b = ulf.repeat("H", 10);

    public static final long computeSizeForDefaultText(@dza s6g s6gVar, @dza cz3 cz3Var, @dza lc6.b bVar, @dza String str, int i) {
        iwb iwbVarM3813ParagraphUdtVg6A = owb.m3813ParagraphUdtVg6A(str, s6gVar, nu2.Constraints$default(0, 0, 0, 0, 15, null), cz3Var, bVar, (64 & 32) != 0 ? t82.emptyList() : t82.emptyList(), (64 & 64) != 0 ? t82.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i, (64 & 256) != 0 ? false : false);
        return yu7.IntSize(s1g.ceilToIntPx(iwbVarM3813ParagraphUdtVg6A.getMinIntrinsicWidth()), s1g.ceilToIntPx(iwbVarM3813ParagraphUdtVg6A.getHeight()));
    }

    public static /* synthetic */ long computeSizeForDefaultText$default(s6g s6gVar, cz3 cz3Var, lc6.b bVar, String str, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = b;
        }
        if ((i2 & 16) != 0) {
            i = 1;
        }
        return computeSizeForDefaultText(s6gVar, cz3Var, bVar, str, i);
    }

    @dza
    public static final String getEmptyTextReplacement() {
        return b;
    }
}
