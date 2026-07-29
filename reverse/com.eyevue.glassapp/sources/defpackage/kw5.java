package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nContextualFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/FlowLineInfo\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,564:1\n148#2:565\n148#2:566\n*S KotlinDebug\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/FlowLineInfo\n*L\n544#1:565\n545#1:566\n*E\n"})
public final class kw5 {
    public static final int e = 8;
    public int a;
    public int b;
    public float c;
    public float d;

    public /* synthetic */ kw5(int i, int i2, float f, float f2, oo3 oo3Var) {
        this(i, i2, f, f2);
    }

    public final int getLineIndex$foundation_layout_release() {
        return this.a;
    }

    /* JADX INFO: renamed from: getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release, reason: not valid java name */
    public final float m3006getMaxCrossAxisSizeD9Ej5fM$foundation_layout_release() {
        return this.d;
    }

    /* JADX INFO: renamed from: getMaxMainAxisSize-D9Ej5fM$foundation_layout_release, reason: not valid java name */
    public final float m3007getMaxMainAxisSizeD9Ej5fM$foundation_layout_release() {
        return this.c;
    }

    public final int getPositionInLine$foundation_layout_release() {
        return this.b;
    }

    public final void setLineIndex$foundation_layout_release(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: setMaxCrossAxisSize-0680j_4$foundation_layout_release, reason: not valid java name */
    public final void m3008setMaxCrossAxisSize0680j_4$foundation_layout_release(float f) {
        this.d = f;
    }

    /* JADX INFO: renamed from: setMaxMainAxisSize-0680j_4$foundation_layout_release, reason: not valid java name */
    public final void m3009setMaxMainAxisSize0680j_4$foundation_layout_release(float f) {
        this.c = f;
    }

    public final void setPositionInLine$foundation_layout_release(int i) {
        this.b = i;
    }

    /* JADX INFO: renamed from: update-4j6BHR0$foundation_layout_release, reason: not valid java name */
    public final void m3010update4j6BHR0$foundation_layout_release(int i, int i2, float f, float f2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
    }

    private kw5(int i, int i2, float f, float f2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
    }

    public /* synthetic */ kw5(int i, int i2, float f, float f2, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? yf4.m5426constructorimpl(0) : f, (i3 & 8) != 0 ? yf4.m5426constructorimpl(0) : f2, null);
    }
}
