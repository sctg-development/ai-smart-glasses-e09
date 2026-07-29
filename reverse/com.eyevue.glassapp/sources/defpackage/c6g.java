package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldStateKt\n*L\n1#1,545:1\n653#2,24:546\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextPreparedSelectionKt\n*L\n498#1:546,24\n*E\n"})
public final class c6g {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[xn7.values().length];
            try {
                iArr[xn7.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xn7.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xn7.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xn7.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    @mkh
    public static final int calculateAdjacentCursorPosition(@dza String str, int i, boolean z, @dza sng sngVar) {
        xn7 xn7Var;
        int iFindFollowingBreak = z ? hkf.findFollowingBreak(str, i) : hkf.findPrecedingBreak(str, i);
        if (iFindFollowingBreak == -1) {
            return i;
        }
        long jM4412mapFromTransformedjx7JFs = sngVar.m4412mapFromTransformedjx7JFs(iFindFollowingBreak);
        long jM4415mapToTransformedGEjPoXI = sngVar.m4415mapToTransformedGEjPoXI(jM4412mapFromTransformedjx7JFs);
        if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) && e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = xn7.Untransformed;
        } else if (e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) {
            xn7Var = (!e6g.m1547getCollapsedimpl(jM4412mapFromTransformedjx7JFs) || e6g.m1547getCollapsedimpl(jM4415mapToTransformedGEjPoXI)) ? xn7.Deletion : xn7.Insertion;
        } else {
            xn7Var = xn7.Replacement;
        }
        int i2 = a.a[xn7Var.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return iFindFollowingBreak;
        }
        if (i2 == 3) {
            return z ? e6g.m1548getEndimpl(jM4415mapToTransformedGEjPoXI) : e6g.m1553getStartimpl(jM4415mapToTransformedGEjPoXI);
        }
        if (i2 != 4) {
            throw new ixa();
        }
        if (z) {
            if (iFindFollowingBreak == e6g.m1553getStartimpl(jM4415mapToTransformedGEjPoXI)) {
                sngVar.setSelectionWedgeAffinity(new gee(zqh.Start));
                return iFindFollowingBreak;
            }
            sngVar.setSelectionWedgeAffinity(new gee(zqh.End));
            return i;
        }
        if (iFindFollowingBreak == e6g.m1548getEndimpl(jM4415mapToTransformedGEjPoXI)) {
            sngVar.setSelectionWedgeAffinity(new gee(zqh.End));
            return iFindFollowingBreak;
        }
        sngVar.setSelectionWedgeAffinity(new gee(zqh.Start));
        return i;
    }
}
