package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScaleFactor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,199:1\n131#1:203\n63#2,3:200\n*S KotlinDebug\n*F\n+ 1 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n*L\n145#1:203\n32#1:200,3\n*E\n"})
public final class b4e {
    @edf
    public static final long ScaleFactor(float f, float f2) {
        return a4e.m17constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    @edf
    /* JADX INFO: renamed from: div-UQTWf7w, reason: not valid java name */
    public static final long m859divUQTWf7w(long j, long j2) {
        return c4f.Size(v3f.m4818getWidthimpl(j) / a4e.m23getScaleXimpl(j2), v3f.m4815getHeightimpl(j) / a4e.m24getScaleYimpl(j2));
    }

    /* JADX INFO: renamed from: isSpecified-FK8aYYs, reason: not valid java name */
    public static final boolean m860isSpecifiedFK8aYYs(long j) {
        return j != a4e.b.m30getUnspecified_hLwfpc();
    }

    @edf
    /* JADX INFO: renamed from: isSpecified-FK8aYYs$annotations, reason: not valid java name */
    public static /* synthetic */ void m861isSpecifiedFK8aYYs$annotations(long j) {
    }

    /* JADX INFO: renamed from: isUnspecified-FK8aYYs, reason: not valid java name */
    public static final boolean m862isUnspecifiedFK8aYYs(long j) {
        return j == a4e.b.m30getUnspecified_hLwfpc();
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified-FK8aYYs$annotations, reason: not valid java name */
    public static /* synthetic */ void m863isUnspecifiedFK8aYYs$annotations(long j) {
    }

    @edf
    /* JADX INFO: renamed from: lerp--bDIf60, reason: not valid java name */
    public static final long m864lerpbDIf60(long j, long j2, float f) {
        return ScaleFactor(cq9.lerp(a4e.m23getScaleXimpl(j), a4e.m23getScaleXimpl(j2), f), cq9.lerp(a4e.m24getScaleYimpl(j), a4e.m24getScaleYimpl(j2), f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float roundToTenths(float f) {
        float f2 = 10;
        float f3 = f * f2;
        int i = (int) f3;
        if (f3 - i >= 0.5f) {
            i++;
        }
        return i / f2;
    }

    /* JADX INFO: renamed from: takeOrElse-oyDd2qo, reason: not valid java name */
    public static final long m865takeOrElseoyDd2qo(long j, @dza dm6<a4e> dm6Var) {
        return j != a4e.b.m30getUnspecified_hLwfpc() ? j : dm6Var.invoke().m28unboximpl();
    }

    @edf
    /* JADX INFO: renamed from: times-UQTWf7w, reason: not valid java name */
    public static final long m866timesUQTWf7w(long j, long j2) {
        return c4f.Size(v3f.m4818getWidthimpl(j) * a4e.m23getScaleXimpl(j2), v3f.m4815getHeightimpl(j) * a4e.m24getScaleYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: times-m-w2e94, reason: not valid java name */
    public static final long m867timesmw2e94(long j, long j2) {
        return m866timesUQTWf7w(j2, j);
    }
}
