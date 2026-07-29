package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface cub {

    @p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n1#2:485\n148#3:486\n148#3:487\n148#3:488\n148#3:489\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n*L\n208#1:486\n210#1:487\n212#1:488\n214#1:489\n*E\n"})
    @bk7
    public static final class a implements cub {
        public static final int e = 0;
        public final float a;
        public final float b;
        public final float c;
        public final float d;

        public /* synthetic */ a(float f, float f2, float f3, float f4, oo3 oo3Var) {
            this(f, f2, f3, f4);
        }

        @edf
        /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m1099getBottomD9Ej5fM$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m1100getLeftD9Ej5fM$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m1101getRightD9Ej5fM$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m1102getTopD9Ej5fM$annotations() {
        }

        @Override // defpackage.cub
        /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
        public float mo1095calculateBottomPaddingD9Ej5fM() {
            return this.d;
        }

        @Override // defpackage.cub
        /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
        public float mo1096calculateLeftPaddingu2uoSUM(@dza ti8 ti8Var) {
            return this.a;
        }

        @Override // defpackage.cub
        /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
        public float mo1097calculateRightPaddingu2uoSUM(@dza ti8 ti8Var) {
            return this.c;
        }

        @Override // defpackage.cub
        /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
        public float mo1098calculateTopPaddingD9Ej5fM() {
            return this.b;
        }

        public boolean equals(@k1b Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return yf4.m5431equalsimpl0(this.a, aVar.a) && yf4.m5431equalsimpl0(this.b, aVar.b) && yf4.m5431equalsimpl0(this.c, aVar.c) && yf4.m5431equalsimpl0(this.d, aVar.d);
        }

        public int hashCode() {
            return (((((yf4.m5432hashCodeimpl(this.a) * 31) + yf4.m5432hashCodeimpl(this.b)) * 31) + yf4.m5432hashCodeimpl(this.c)) * 31) + yf4.m5432hashCodeimpl(this.d);
        }

        @dza
        public String toString() {
            return "PaddingValues.Absolute(left=" + ((Object) yf4.m5437toStringimpl(this.a)) + ", top=" + ((Object) yf4.m5437toStringimpl(this.b)) + ", right=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", bottom=" + ((Object) yf4.m5437toStringimpl(this.d)) + ')';
        }

        private a(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            if (f < 0.0f) {
                throw new IllegalArgumentException("Left padding must be non-negative");
            }
            if (f2 < 0.0f) {
                throw new IllegalArgumentException("Top padding must be non-negative");
            }
            if (f3 < 0.0f) {
                throw new IllegalArgumentException("Right padding must be non-negative");
            }
            if (f4 < 0.0f) {
                throw new IllegalArgumentException("Bottom padding must be non-negative");
            }
        }

        public /* synthetic */ a(float f, float f2, float f3, float f4, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? yf4.m5426constructorimpl(0) : f, (i & 2) != 0 ? yf4.m5426constructorimpl(0) : f2, (i & 4) != 0 ? yf4.m5426constructorimpl(0) : f3, (i & 8) != 0 ? yf4.m5426constructorimpl(0) : f4, null);
        }
    }

    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM, reason: not valid java name */
    float mo1095calculateBottomPaddingD9Ej5fM();

    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM, reason: not valid java name */
    float mo1096calculateLeftPaddingu2uoSUM(@dza ti8 ti8Var);

    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM, reason: not valid java name */
    float mo1097calculateRightPaddingu2uoSUM(@dza ti8 ti8Var);

    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM, reason: not valid java name */
    float mo1098calculateTopPaddingD9Ej5fM();
}
