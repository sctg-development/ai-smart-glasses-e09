package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface zkc extends cz3 {

    public static final class a {
        @Deprecated
        /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
        public static long m5643getExtendedTouchPaddingNHjbRc(@dza zkc zkcVar) {
            return zkc.super.mo931getExtendedTouchPaddingNHjbRc();
        }

        @Deprecated
        public static boolean getInterceptOutOfBoundsChildEvents(@dza zkc zkcVar) {
            return zkc.super.getInterceptOutOfBoundsChildEvents();
        }

        public static /* synthetic */ void getInterceptOutOfBoundsChildEvents$annotations() {
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m5644roundToPxR2X_6o(@dza zkc zkcVar, long j) {
            return zkc.super.mo641roundToPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m5645roundToPx0680j_4(@dza zkc zkcVar, float f) {
            return zkc.super.mo642roundToPx0680j_4(f);
        }

        @Deprecated
        public static void setInterceptOutOfBoundsChildEvents(@dza zkc zkcVar, boolean z) {
            zkc.super.setInterceptOutOfBoundsChildEvents(z);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m5646toDpGaN1DYA(@dza zkc zkcVar, long j) {
            return zkc.super.mo643toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m5647toDpu2uoSUM(@dza zkc zkcVar, float f) {
            return zkc.super.mo644toDpu2uoSUM(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m5649toDpSizekrfVVM(@dza zkc zkcVar, long j) {
            return zkc.super.mo646toDpSizekrfVVM(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m5650toPxR2X_6o(@dza zkc zkcVar, long j) {
            return zkc.super.mo647toPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m5651toPx0680j_4(@dza zkc zkcVar, float f) {
            return zkc.super.mo648toPx0680j_4(f);
        }

        @dza
        @edf
        @Deprecated
        public static ocd toRect(@dza zkc zkcVar, @dza cg4 cg4Var) {
            return zkc.super.toRect(cg4Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m5652toSizeXkaWNTQ(@dza zkc zkcVar, long j) {
            return zkc.super.mo649toSizeXkaWNTQ(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m5653toSp0xMU5do(@dza zkc zkcVar, float f) {
            return zkc.super.mo650toSp0xMU5do(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m5654toSpkPz2Gy4(@dza zkc zkcVar, float f) {
            return zkc.super.mo651toSpkPz2Gy4(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m5648toDpu2uoSUM(@dza zkc zkcVar, int i) {
            return zkc.super.mo645toDpu2uoSUM(i);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m5655toSpkPz2Gy4(@dza zkc zkcVar, int i) {
            return zkc.super.mo652toSpkPz2Gy4(i);
        }
    }

    @k1b
    <R> Object awaitPointerEventScope(@dza wm6<? super ll0, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var);

    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
    default long mo931getExtendedTouchPaddingNHjbRc() {
        return v3f.b.m4827getZeroNHjbRc();
    }

    default boolean getInterceptOutOfBoundsChildEvents() {
        return false;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo932getSizeYbymL2g();

    @dza
    bgh getViewConfiguration();

    default void setInterceptOutOfBoundsChildEvents(boolean z) {
    }
}
