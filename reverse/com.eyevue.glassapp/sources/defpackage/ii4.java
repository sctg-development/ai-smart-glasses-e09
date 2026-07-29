package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDrawTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawTransform.kt\nandroidx/compose/ui/graphics/drawscope/DrawTransformKt\n*L\n1#1,179:1\n37#1:180\n*S KotlinDebug\n*F\n+ 1 DrawTransform.kt\nandroidx/compose/ui/graphics/drawscope/DrawTransformKt\n*L\n49#1:180\n*E\n"})
public final class ii4 {
    public static final void inset(@dza hi4 hi4Var, float f, float f2) {
        hi4Var.inset(f, f2, f, f2);
    }

    public static /* synthetic */ void inset$default(hi4 hi4Var, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        hi4Var.inset(f, f2, f, f2);
    }

    /* JADX INFO: renamed from: rotateRad-0AR0LA0, reason: not valid java name */
    public static final void m2283rotateRad0AR0LA0(@dza hi4 hi4Var, float f, long j) {
        hi4Var.mo2192rotateUv8p0NA(ow3.degrees(f), j);
    }

    /* JADX INFO: renamed from: rotateRad-0AR0LA0$default, reason: not valid java name */
    public static /* synthetic */ void m2284rotateRad0AR0LA0$default(hi4 hi4Var, float f, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = hi4Var.mo2190getCenterF1C5BW0();
        }
        hi4Var.mo2192rotateUv8p0NA(ow3.degrees(f), j);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
    public static final void m2285scale0AR0LA0(@dza hi4 hi4Var, float f, long j) {
        hi4Var.mo2193scale0AR0LA0(f, f, j);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0$default, reason: not valid java name */
    public static /* synthetic */ void m2286scale0AR0LA0$default(hi4 hi4Var, float f, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = hi4Var.mo2190getCenterF1C5BW0();
        }
        hi4Var.mo2193scale0AR0LA0(f, f, j);
    }

    public static final void inset(@dza hi4 hi4Var, float f) {
        hi4Var.inset(f, f, f, f);
    }
}
