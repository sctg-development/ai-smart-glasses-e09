package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,335:1\n26#2:336\n26#2:337\n26#2:338\n26#2:339\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRectKt\n*L\n330#1:336\n331#1:337\n332#1:338\n333#1:339\n*E\n"})
public final class su7 {
    @dza
    @edf
    /* JADX INFO: renamed from: IntRect-E1MhUcY, reason: not valid java name */
    public static final ru7 m4428IntRectE1MhUcY(long j, long j2) {
        return new ru7(gu7.m2079getXimpl(j), gu7.m2080getYimpl(j), gu7.m2079getXimpl(j2), gu7.m2080getYimpl(j2));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: IntRect-VbeCjmY, reason: not valid java name */
    public static final ru7 m4429IntRectVbeCjmY(long j, long j2) {
        return new ru7(gu7.m2079getXimpl(j), gu7.m2080getYimpl(j), gu7.m2079getXimpl(j) + xu7.m5248getWidthimpl(j2), gu7.m2080getYimpl(j) + xu7.m5247getHeightimpl(j2));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: IntRect-ar5cAso, reason: not valid java name */
    public static final ru7 m4430IntRectar5cAso(long j, int i) {
        return new ru7(gu7.m2079getXimpl(j) - i, gu7.m2080getYimpl(j) - i, gu7.m2079getXimpl(j) + i, gu7.m2080getYimpl(j) + i);
    }

    @dza
    @edf
    public static final ru7 lerp(@dza ru7 ru7Var, @dza ru7 ru7Var2, float f) {
        return new ru7(cq9.lerp(ru7Var.getLeft(), ru7Var2.getLeft(), f), cq9.lerp(ru7Var.getTop(), ru7Var2.getTop(), f), cq9.lerp(ru7Var.getRight(), ru7Var2.getRight(), f), cq9.lerp(ru7Var.getBottom(), ru7Var2.getBottom(), f));
    }

    @dza
    @edf
    public static final ru7 roundToIntRect(@dza ocd ocdVar) {
        return new ru7(Math.round(ocdVar.getLeft()), Math.round(ocdVar.getTop()), Math.round(ocdVar.getRight()), Math.round(ocdVar.getBottom()));
    }

    @dza
    @edf
    public static final ocd toRect(@dza ru7 ru7Var) {
        return new ocd(ru7Var.getLeft(), ru7Var.getTop(), ru7Var.getRight(), ru7Var.getBottom());
    }
}
