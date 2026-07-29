package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nViewConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewConfiguration.kt\nandroidx/compose/ui/platform/ViewConfiguration\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,76:1\n148#2:77\n*S KotlinDebug\n*F\n+ 1 ViewConfiguration.kt\nandroidx/compose/ui/platform/ViewConfiguration\n*L\n62#1:77\n*E\n"})
public interface bgh {

    public static final class a {
        @Deprecated
        public static float getHandwritingGestureLineMargin(@dza bgh bghVar) {
            return bgh.super.getHandwritingGestureLineMargin();
        }

        @Deprecated
        public static float getHandwritingSlop(@dza bgh bghVar) {
            return bgh.super.getHandwritingSlop();
        }

        @Deprecated
        public static float getMaximumFlingVelocity(@dza bgh bghVar) {
            return bgh.super.getMaximumFlingVelocity();
        }

        @Deprecated
        /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ, reason: not valid java name */
        public static long m904getMinimumTouchTargetSizeMYxV2XQ(@dza bgh bghVar) {
            return bgh.super.mo903getMinimumTouchTargetSizeMYxV2XQ();
        }
    }

    long getDoubleTapMinTimeMillis();

    long getDoubleTapTimeoutMillis();

    default float getHandwritingGestureLineMargin() {
        return 16.0f;
    }

    default float getHandwritingSlop() {
        return 2.0f;
    }

    long getLongPressTimeoutMillis();

    default float getMaximumFlingVelocity() {
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ, reason: not valid java name */
    default long mo903getMinimumTouchTargetSizeMYxV2XQ() {
        float f = 48;
        return ag4.m130DpSizeYgX7TsA(yf4.m5426constructorimpl(f), yf4.m5426constructorimpl(f));
    }

    float getTouchSlop();
}
