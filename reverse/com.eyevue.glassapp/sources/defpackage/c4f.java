package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,285:1\n198#1:289\n63#2,3:286\n72#2:290\n86#2:292\n63#2,3:294\n72#2:297\n86#2:299\n22#3:291\n22#3:293\n22#3:298\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n212#1:289\n34#1:286,3\n239#1:290\n240#1:292\n238#1:294,3\n283#1:297\n283#1:299\n239#1:291\n240#1:293\n283#1:298\n*E\n"})
public final class c4f {
    @edf
    public static final long Size(float f, float f2) {
        return v3f.m4809constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    /* JADX INFO: renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m983getCenteruvyYCjk(long j) {
        if (j == rp7.d) {
            rp7.throwIllegalStateException("Size is unspecified");
        }
        return oib.Offset(Float.intBitsToFloat((int) (j >> 32)) / 2.0f, Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f);
    }

    @edf
    /* JADX INFO: renamed from: getCenter-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m984getCenteruvyYCjk$annotations(long j) {
    }

    /* JADX INFO: renamed from: isSpecified-uvyYCjk, reason: not valid java name */
    public static final boolean m985isSpecifieduvyYCjk(long j) {
        return j != rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isSpecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m986isSpecifieduvyYCjk$annotations(long j) {
    }

    /* JADX INFO: renamed from: isUnspecified-uvyYCjk, reason: not valid java name */
    public static final boolean m987isUnspecifieduvyYCjk(long j) {
        return j == rp7.d;
    }

    @edf
    /* JADX INFO: renamed from: isUnspecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m988isUnspecifieduvyYCjk$annotations(long j) {
    }

    @edf
    /* JADX INFO: renamed from: lerp-VgWVRYQ, reason: not valid java name */
    public static final long m989lerpVgWVRYQ(long j, long j2, float f) {
        if (j == rp7.d || j2 == rp7.d) {
            rp7.throwIllegalStateException("Offset is unspecified");
        }
        float fLerp = cq9.lerp(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fLerp2 = cq9.lerp(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return v3f.m4809constructorimpl((((long) Float.floatToRawIntBits(fLerp)) << 32) | (((long) Float.floatToRawIntBits(fLerp2)) & 4294967295L));
    }

    /* JADX INFO: renamed from: takeOrElse-TmRCtEA, reason: not valid java name */
    public static final long m990takeOrElseTmRCtEA(long j, @dza dm6<v3f> dm6Var) {
        return j != rp7.d ? j : dm6Var.invoke().m4823unboximpl();
    }

    @edf
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m993timesd16Qtg0(int i, long j) {
        return v3f.m4821times7Ah8Wj8(j, i);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toRect-uvyYCjk, reason: not valid java name */
    public static final ocd m994toRectuvyYCjk(long j) {
        return ucd.m4651Recttz77jQw(kib.b.m2915getZeroF1C5BW0(), j);
    }

    @edf
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m991timesd16Qtg0(double d, long j) {
        return v3f.m4821times7Ah8Wj8(j, (float) d);
    }

    @edf
    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m992timesd16Qtg0(float f, long j) {
        return v3f.m4821times7Ah8Wj8(j, f);
    }
}
