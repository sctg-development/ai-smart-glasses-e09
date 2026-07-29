package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCornerRadius.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,164:1\n63#2,3:165\n*S KotlinDebug\n*F\n+ 1 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n33#1:165,3\n*E\n"})
public final class p03 {
    @edf
    public static final long CornerRadius(float f, float f2) {
        return o03.m3528constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    public static /* synthetic */ long CornerRadius$default(float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        return CornerRadius(f, f2);
    }

    @edf
    /* JADX INFO: renamed from: lerp-3Ry4LBc, reason: not valid java name */
    public static final long m3824lerp3Ry4LBc(long j, long j2, float f) {
        return CornerRadius(cq9.lerp(o03.m3534getXimpl(j), o03.m3534getXimpl(j2), f), cq9.lerp(o03.m3535getYimpl(j), o03.m3535getYimpl(j2), f));
    }
}
