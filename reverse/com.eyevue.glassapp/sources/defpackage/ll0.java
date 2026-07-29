package defpackage;

/* JADX INFO: loaded from: classes.dex */
@kpd
public interface ll0 extends cz3 {

    public static final class a {
        @Deprecated
        /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
        public static long m3093getExtendedTouchPaddingNHjbRc(@dza ll0 ll0Var) {
            return ll0.super.mo933getExtendedTouchPaddingNHjbRc();
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m3094roundToPxR2X_6o(@dza ll0 ll0Var, long j) {
            return ll0.super.mo641roundToPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m3095roundToPx0680j_4(@dza ll0 ll0Var, float f) {
            return ll0.super.mo642roundToPx0680j_4(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m3096toDpGaN1DYA(@dza ll0 ll0Var, long j) {
            return ll0.super.mo643toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3097toDpu2uoSUM(@dza ll0 ll0Var, float f) {
            return ll0.super.mo644toDpu2uoSUM(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m3099toDpSizekrfVVM(@dza ll0 ll0Var, long j) {
            return ll0.super.mo646toDpSizekrfVVM(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m3100toPxR2X_6o(@dza ll0 ll0Var, long j) {
            return ll0.super.mo647toPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m3101toPx0680j_4(@dza ll0 ll0Var, float f) {
            return ll0.super.mo648toPx0680j_4(f);
        }

        @dza
        @edf
        @Deprecated
        public static ocd toRect(@dza ll0 ll0Var, @dza cg4 cg4Var) {
            return ll0.super.toRect(cg4Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m3102toSizeXkaWNTQ(@dza ll0 ll0Var, long j) {
            return ll0.super.mo649toSizeXkaWNTQ(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m3103toSp0xMU5do(@dza ll0 ll0Var, float f) {
            return ll0.super.mo650toSp0xMU5do(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3104toSpkPz2Gy4(@dza ll0 ll0Var, float f) {
            return ll0.super.mo651toSpkPz2Gy4(f);
        }

        @Deprecated
        @k1b
        public static <T> Object withTimeout(@dza ll0 ll0Var, long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
            return ll0.super.withTimeout(j, wm6Var, uy2Var);
        }

        @Deprecated
        @k1b
        public static <T> Object withTimeoutOrNull(@dza ll0 ll0Var, long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
            return ll0.super.withTimeoutOrNull(j, wm6Var, uy2Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3098toDpu2uoSUM(@dza ll0 ll0Var, int i) {
            return ll0.super.mo645toDpu2uoSUM(i);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3105toSpkPz2Gy4(@dza ll0 ll0Var, int i) {
            return ll0.super.mo652toSpkPz2Gy4(i);
        }
    }

    static /* synthetic */ Object awaitPointerEvent$default(ll0 ll0Var, ckc ckcVar, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i & 1) != 0) {
            ckcVar = ckc.Main;
        }
        return ll0Var.awaitPointerEvent(ckcVar, uy2Var);
    }

    static /* synthetic */ <T> Object withTimeout$suspendImpl(ll0 ll0Var, long j, wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super T> uy2Var) {
        return wm6Var.invoke(ll0Var, uy2Var);
    }

    static /* synthetic */ <T> Object withTimeoutOrNull$suspendImpl(ll0 ll0Var, long j, wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super T> uy2Var) {
        return wm6Var.invoke(ll0Var, uy2Var);
    }

    @k1b
    Object awaitPointerEvent(@dza ckc ckcVar, @dza uy2<? super akc> uy2Var);

    @dza
    akc getCurrentEvent();

    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
    default long mo933getExtendedTouchPaddingNHjbRc() {
        return v3f.b.m4827getZeroNHjbRc();
    }

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo934getSizeYbymL2g();

    @dza
    bgh getViewConfiguration();

    @k1b
    default <T> Object withTimeout(long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return withTimeout$suspendImpl(this, j, wm6Var, uy2Var);
    }

    @k1b
    default <T> Object withTimeoutOrNull(long j, @dza wm6<? super ll0, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return withTimeoutOrNull$suspendImpl(this, j, wm6Var, uy2Var);
    }
}
