package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,576:1\n124#1:577\n324#1:581\n482#1:588\n563#1:599\n569#1:601\n63#2,3:578\n63#2,3:582\n63#2,3:585\n63#2,3:591\n63#2,3:594\n68#3:589\n68#3:590\n56#3:597\n56#3:598\n56#3:600\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n138#1:577\n338#1:581\n496#1:588\n575#1:599\n575#1:601\n248#1:578,3\n354#1:582,3\n364#1:585,3\n505#1:591,3\n530#1:594,3\n506#1:589\n507#1:590\n563#1:597\n569#1:598\n575#1:600\n*E\n"})
public final class ag4 {
    @edf
    /* JADX INFO: renamed from: DpOffset-YgX7TsA, reason: not valid java name */
    public static final long m129DpOffsetYgX7TsA(float f, float f2) {
        return bg4.m886constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    @edf
    /* JADX INFO: renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m130DpSizeYgX7TsA(float f, float f2) {
        return dg4.m1324constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    @edf
    /* JADX INFO: renamed from: coerceAtLeast-YgX7TsA, reason: not valid java name */
    public static final float m131coerceAtLeastYgX7TsA(float f, float f2) {
        return yf4.m5426constructorimpl(y6d.coerceAtLeast(f, f2));
    }

    @edf
    /* JADX INFO: renamed from: coerceAtMost-YgX7TsA, reason: not valid java name */
    public static final float m132coerceAtMostYgX7TsA(float f, float f2) {
        return yf4.m5426constructorimpl(y6d.coerceAtMost(f, f2));
    }

    @edf
    /* JADX INFO: renamed from: coerceIn-2z7ARbQ, reason: not valid java name */
    public static final float m133coerceIn2z7ARbQ(float f, float f2, float f3) {
        return yf4.m5426constructorimpl(y6d.coerceIn(f, f2, f3));
    }

    /* JADX INFO: renamed from: getCenter-EaSLcWc, reason: not valid java name */
    public static final long m134getCenterEaSLcWc(long j) {
        float fM5426constructorimpl = yf4.m5426constructorimpl(dg4.m1333getWidthD9Ej5fM(j) / 2.0f);
        return bg4.m886constructorimpl((((long) Float.floatToRawIntBits(yf4.m5426constructorimpl(dg4.m1331getHeightD9Ej5fM(j) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fM5426constructorimpl) << 32));
    }

    @edf
    /* JADX INFO: renamed from: getCenter-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m135getCenterEaSLcWc$annotations(long j) {
    }

    public static final float getDp(int i) {
        return yf4.m5426constructorimpl(i);
    }

    @edf
    public static /* synthetic */ void getDp$annotations(double d) {
    }

    public static final float getHeight(@dza cg4 cg4Var) {
        return yf4.m5426constructorimpl(cg4Var.m1033getBottomD9Ej5fM() - cg4Var.m1036getTopD9Ej5fM());
    }

    @edf
    public static /* synthetic */ void getHeight$annotations(cg4 cg4Var) {
    }

    public static final long getSize(@dza cg4 cg4Var) {
        return m130DpSizeYgX7TsA(yf4.m5426constructorimpl(cg4Var.m1035getRightD9Ej5fM() - cg4Var.m1034getLeftD9Ej5fM()), yf4.m5426constructorimpl(cg4Var.m1033getBottomD9Ej5fM() - cg4Var.m1036getTopD9Ej5fM()));
    }

    @edf
    public static /* synthetic */ void getSize$annotations(cg4 cg4Var) {
    }

    public static final float getWidth(@dza cg4 cg4Var) {
        return yf4.m5426constructorimpl(cg4Var.m1035getRightD9Ej5fM() - cg4Var.m1034getLeftD9Ej5fM());
    }

    @edf
    public static /* synthetic */ void getWidth$annotations(cg4 cg4Var) {
    }

    /* JADX INFO: renamed from: isFinite-0680j_4, reason: not valid java name */
    public static final boolean m136isFinite0680j_4(float f) {
        return !(f == Float.POSITIVE_INFINITY);
    }

    @edf
    /* JADX INFO: renamed from: isFinite-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m137isFinite0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isSpecified-0680j_4, reason: not valid java name */
    public static final boolean m138isSpecified0680j_4(float f) {
        return !Float.isNaN(f);
    }

    @edf
    /* JADX INFO: renamed from: isSpecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m139isSpecified0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isSpecified-EaSLcWc, reason: not valid java name */
    public static final boolean m140isSpecifiedEaSLcWc(long j) {
        return j != rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isSpecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m141isSpecifiedEaSLcWc$annotations(long j) {
    }

    /* JADX INFO: renamed from: isSpecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m142isSpecifiedjoFl9I(long j) {
        return j != rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isSpecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m143isSpecifiedjoFl9I$annotations(long j) {
    }

    /* JADX INFO: renamed from: isUnspecified-0680j_4, reason: not valid java name */
    public static final boolean m144isUnspecified0680j_4(float f) {
        return Float.isNaN(f);
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m145isUnspecified0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isUnspecified-EaSLcWc, reason: not valid java name */
    public static final boolean m146isUnspecifiedEaSLcWc(long j) {
        return j == rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m147isUnspecifiedEaSLcWc$annotations(long j) {
    }

    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m148isUnspecifiedjoFl9I(long j) {
        return j == rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m149isUnspecifiedjoFl9I$annotations(long j) {
    }

    @edf
    /* JADX INFO: renamed from: lerp-IDex15A, reason: not valid java name */
    public static final long m150lerpIDex15A(long j, long j2, float f) {
        float fM151lerpMdfbLM = m151lerpMdfbLM(dg4.m1333getWidthD9Ej5fM(j), dg4.m1333getWidthD9Ej5fM(j2), f);
        float fM151lerpMdfbLM2 = m151lerpMdfbLM(dg4.m1331getHeightD9Ej5fM(j), dg4.m1331getHeightD9Ej5fM(j2), f);
        return dg4.m1324constructorimpl((((long) Float.floatToRawIntBits(fM151lerpMdfbLM)) << 32) | (((long) Float.floatToRawIntBits(fM151lerpMdfbLM2)) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: lerp-Md-fbLM, reason: not valid java name */
    public static final float m151lerpMdfbLM(float f, float f2, float f3) {
        return yf4.m5426constructorimpl(cq9.lerp(f, f2, f3));
    }

    @edf
    /* JADX INFO: renamed from: lerp-xhh869w, reason: not valid java name */
    public static final long m152lerpxhh869w(long j, long j2, float f) {
        float fLerp = cq9.lerp(bg4.m891getXD9Ej5fM(j), bg4.m891getXD9Ej5fM(j2), f);
        float fLerp2 = cq9.lerp(bg4.m893getYD9Ej5fM(j), bg4.m893getYD9Ej5fM(j2), f);
        return bg4.m886constructorimpl((((long) Float.floatToRawIntBits(fLerp)) << 32) | (((long) Float.floatToRawIntBits(fLerp2)) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: max-YgX7TsA, reason: not valid java name */
    public static final float m153maxYgX7TsA(float f, float f2) {
        return yf4.m5426constructorimpl(Math.max(f, f2));
    }

    @edf
    /* JADX INFO: renamed from: min-YgX7TsA, reason: not valid java name */
    public static final float m154minYgX7TsA(float f, float f2) {
        return yf4.m5426constructorimpl(Math.min(f, f2));
    }

    /* JADX INFO: renamed from: takeOrElse-D5KLDUw, reason: not valid java name */
    public static final float m155takeOrElseD5KLDUw(float f, @dza dm6<yf4> dm6Var) {
        return !Float.isNaN(f) ? f : dm6Var.invoke().m5440unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-gVKV90s, reason: not valid java name */
    public static final long m156takeOrElsegVKV90s(long j, @dza dm6<bg4> dm6Var) {
        return j != rp7.d ? j : dm6Var.invoke().m899unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-itqla9I, reason: not valid java name */
    public static final long m157takeOrElseitqla9I(long j, @dza dm6<dg4> dm6Var) {
        return j != rp7.d ? j : dm6Var.invoke().m1341unboximpl();
    }

    @edf
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m159times3ABfNKs(float f, float f2) {
        return yf4.m5426constructorimpl(f * f2);
    }

    @edf
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m162times6HolHcs(int i, long j) {
        return dg4.m1339timesGh9hcWk(j, i);
    }

    public static final float getDp(double d) {
        return yf4.m5426constructorimpl((float) d);
    }

    @edf
    public static /* synthetic */ void getDp$annotations(float f) {
    }

    @edf
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m158times3ABfNKs(double d, float f) {
        return yf4.m5426constructorimpl(((float) d) * f);
    }

    @edf
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m161times6HolHcs(float f, long j) {
        return dg4.m1338timesGh9hcWk(j, f);
    }

    public static final float getDp(float f) {
        return yf4.m5426constructorimpl(f);
    }

    @edf
    public static /* synthetic */ void getDp$annotations(int i) {
    }

    @edf
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m160times3ABfNKs(int i, float f) {
        return yf4.m5426constructorimpl(i * f);
    }
}
