package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionHandles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,169:1\n148#2:170\n148#2:171\n*S KotlinDebug\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n*L\n36#1:170\n37#1:171\n*E\n"})
public final class tde {
    public static final float a;
    public static final float b;

    @dza
    public static final cfe<sde> c = new cfe<>("SelectionHandleInfo", null, 2, null);

    static {
        float f = 25;
        a = yf4.m5426constructorimpl(f);
        b = yf4.m5426constructorimpl(f);
    }

    /* JADX INFO: renamed from: getAdjustedCoordinates-k-4lQ0M, reason: not valid java name */
    public static final long m4489getAdjustedCoordinatesk4lQ0M(long j) {
        return oib.Offset(kib.m2899getXimpl(j), kib.m2900getYimpl(j) - 1.0f);
    }

    public static final float getHandleHeight() {
        return b;
    }

    public static final float getHandleWidth() {
        return a;
    }

    @dza
    public static final cfe<sde> getSelectionHandleInfoKey() {
        return c;
    }

    public static final boolean isHandleLtrDirection(@dza hnd hndVar, boolean z) {
        return (hndVar == hnd.Ltr && !z) || (hndVar == hnd.Rtl && z);
    }

    public static final boolean isLeftSelectionHandle(boolean z, @dza hnd hndVar, boolean z2) {
        if (z) {
            return isHandleLtrDirection(hndVar, z2);
        }
        return !isHandleLtrDirection(hndVar, z2);
    }
}
