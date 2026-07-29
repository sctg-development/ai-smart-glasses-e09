package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n1#2:485\n148#3:486\n148#3:487\n148#3:488\n148#3:489\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesImpl\n*L\n303#1:486\n305#1:487\n307#1:488\n309#1:489\n*E\n"})
public final class eub implements cub {
    public static final int e = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public /* synthetic */ eub(float f, float f2, float f3, float f4, oo3 oo3Var) {
        this(f, f2, f3, f4);
    }

    @edf
    /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1741getBottomD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getEnd-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1742getEndD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getStart-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1743getStartD9Ej5fM$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1744getTopD9Ej5fM$annotations() {
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
    public float mo1095calculateBottomPaddingD9Ej5fM() {
        return this.d;
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
    public float mo1096calculateLeftPaddingu2uoSUM(@dza ti8 ti8Var) {
        return ti8Var == ti8.Ltr ? this.a : this.c;
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
    public float mo1097calculateRightPaddingu2uoSUM(@dza ti8 ti8Var) {
        return ti8Var == ti8.Ltr ? this.c : this.a;
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
    public float mo1098calculateTopPaddingD9Ej5fM() {
        return this.b;
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof eub)) {
            return false;
        }
        eub eubVar = (eub) obj;
        return yf4.m5431equalsimpl0(this.a, eubVar.a) && yf4.m5431equalsimpl0(this.b, eubVar.b) && yf4.m5431equalsimpl0(this.c, eubVar.c) && yf4.m5431equalsimpl0(this.d, eubVar.d);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m1745getBottomD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m1746getEndD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m1747getStartD9Ej5fM() {
        return this.a;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m1748getTopD9Ej5fM() {
        return this.b;
    }

    public int hashCode() {
        return (((((yf4.m5432hashCodeimpl(this.a) * 31) + yf4.m5432hashCodeimpl(this.b)) * 31) + yf4.m5432hashCodeimpl(this.c)) * 31) + yf4.m5432hashCodeimpl(this.d);
    }

    @dza
    public String toString() {
        return "PaddingValues(start=" + ((Object) yf4.m5437toStringimpl(this.a)) + ", top=" + ((Object) yf4.m5437toStringimpl(this.b)) + ", end=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", bottom=" + ((Object) yf4.m5437toStringimpl(this.d)) + ')';
    }

    private eub(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public /* synthetic */ eub(float f, float f2, float f3, float f4, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.m5426constructorimpl(0) : f, (i & 2) != 0 ? yf4.m5426constructorimpl(0) : f2, (i & 4) != 0 ? yf4.m5426constructorimpl(0) : f3, (i & 8) != 0 ? yf4.m5426constructorimpl(0) : f4, null);
    }
}
