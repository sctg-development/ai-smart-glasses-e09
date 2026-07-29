package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextRange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextRange.kt\nandroidx/compose/ui/text/TextRangeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n100#2:130\n*S KotlinDebug\n*F\n+ 1 TextRange.kt\nandroidx/compose/ui/text/TextRangeKt\n*L\n127#1:130\n*E\n"})
public final class f6g {
    public static final long TextRange(int i, int i2) {
        return e6g.m1542constructorimpl(packWithCheck(i, i2));
    }

    /* JADX INFO: renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m1768coerceIn8ffj60Q(long j, int i, int i2) {
        int iCoerceIn = y6d.coerceIn(e6g.m1553getStartimpl(j), i, i2);
        int iCoerceIn2 = y6d.coerceIn(e6g.m1548getEndimpl(j), i, i2);
        return (iCoerceIn == e6g.m1553getStartimpl(j) && iCoerceIn2 == e6g.m1548getEndimpl(j)) ? j : TextRange(iCoerceIn, iCoerceIn2);
    }

    private static final long packWithCheck(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i + ", end: " + i2 + g2.l).toString());
        }
        if (i2 >= 0) {
            return (((long) i2) & 4294967295L) | (((long) i) << 32);
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i + ", end: " + i2 + g2.l).toString());
    }

    @dza
    /* JADX INFO: renamed from: substring-FDrldGo, reason: not valid java name */
    public static final String m1769substringFDrldGo(@dza CharSequence charSequence, long j) {
        return charSequence.subSequence(e6g.m1551getMinimpl(j), e6g.m1550getMaximpl(j)).toString();
    }

    public static final long TextRange(int i) {
        return TextRange(i, i);
    }
}
