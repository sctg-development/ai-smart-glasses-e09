package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,141:1\n26#2:142\n26#2:144\n1#3:143\n168#4:145\n168#4:146\n482#4:147\n198#5:148\n*S KotlinDebug\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n*L\n69#1:142\n86#1:144\n92#1:145\n102#1:146\n125#1:147\n135#1:148\n*E\n"})
public interface cz3 extends ld6 {

    public static final class a {
        @edf
        public static /* synthetic */ void getDensity$annotations() {
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m1123roundToPxR2X_6o(@dza cz3 cz3Var, long j) {
            return cz3.super.mo641roundToPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m1124roundToPx0680j_4(@dza cz3 cz3Var, float f) {
            return cz3.super.mo642roundToPx0680j_4(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m1125toDpGaN1DYA(@dza cz3 cz3Var, long j) {
            return cz3.super.mo643toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m1127toDpu2uoSUM(@dza cz3 cz3Var, int i) {
            return cz3.super.mo645toDpu2uoSUM(i);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m1128toDpSizekrfVVM(@dza cz3 cz3Var, long j) {
            return cz3.super.mo646toDpSizekrfVVM(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m1129toPxR2X_6o(@dza cz3 cz3Var, long j) {
            return cz3.super.mo647toPxR2X_6o(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m1130toPx0680j_4(@dza cz3 cz3Var, float f) {
            return cz3.super.mo648toPx0680j_4(f);
        }

        @dza
        @edf
        @Deprecated
        public static ocd toRect(@dza cz3 cz3Var, @dza cg4 cg4Var) {
            return cz3.super.toRect(cg4Var);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m1131toSizeXkaWNTQ(@dza cz3 cz3Var, long j) {
            return cz3.super.mo649toSizeXkaWNTQ(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m1132toSp0xMU5do(@dza cz3 cz3Var, float f) {
            return cz3.super.mo650toSp0xMU5do(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m1134toSpkPz2Gy4(@dza cz3 cz3Var, int i) {
            return cz3.super.mo652toSpkPz2Gy4(i);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m1126toDpu2uoSUM(@dza cz3 cz3Var, float f) {
            return cz3.super.mo644toDpu2uoSUM(f);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m1133toSpkPz2Gy4(@dza cz3 cz3Var, float f) {
            return cz3.super.mo651toSpkPz2Gy4(f);
        }
    }

    float getDensity();

    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo641roundToPxR2X_6o(long j) {
        return Math.round(mo647toPxR2X_6o(j));
    }

    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo642roundToPx0680j_4(float f) {
        float fMo648toPx0680j_4 = mo648toPx0680j_4(f);
        if (Float.isInfinite(fMo648toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo648toPx0680j_4);
    }

    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo645toDpu2uoSUM(int i) {
        return yf4.m5426constructorimpl(i / getDensity());
    }

    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo646toDpSizekrfVVM(long j) {
        return j != rp7.d ? ag4.m130DpSizeYgX7TsA(mo644toDpu2uoSUM(v3f.m4818getWidthimpl(j)), mo644toDpu2uoSUM(v3f.m4815getHeightimpl(j))) : dg4.b.m1342getUnspecifiedMYxV2XQ();
    }

    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo647toPxR2X_6o(long j) {
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA())) {
            return mo648toPx0680j_4(mo643toDpGaN1DYA(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @edf
    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo648toPx0680j_4(float f) {
        return f * getDensity();
    }

    @dza
    @edf
    default ocd toRect(@dza cg4 cg4Var) {
        return new ocd(mo648toPx0680j_4(cg4Var.m1034getLeftD9Ej5fM()), mo648toPx0680j_4(cg4Var.m1036getTopD9Ej5fM()), mo648toPx0680j_4(cg4Var.m1035getRightD9Ej5fM()), mo648toPx0680j_4(cg4Var.m1033getBottomD9Ej5fM()));
    }

    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo649toSizeXkaWNTQ(long j) {
        return j != rp7.d ? c4f.Size(mo648toPx0680j_4(dg4.m1333getWidthD9Ej5fM(j)), mo648toPx0680j_4(dg4.m1331getHeightD9Ej5fM(j))) : v3f.b.m4826getUnspecifiedNHjbRc();
    }

    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo652toSpkPz2Gy4(int i) {
        return mo650toSp0xMU5do(mo645toDpu2uoSUM(i));
    }

    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo651toSpkPz2Gy4(float f) {
        return mo650toSp0xMU5do(mo644toDpu2uoSUM(f));
    }

    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo644toDpu2uoSUM(float f) {
        return yf4.m5426constructorimpl(f / getDensity());
    }
}
