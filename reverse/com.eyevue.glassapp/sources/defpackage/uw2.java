package defpackage;

import androidx.compose.animation.a;
import androidx.compose.animation.g;
import androidx.compose.animation.h;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,899:1\n76#2:900\n109#2,2:901\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n*L\n201#1:900\n201#1:901,2\n*E\n"})
public final class uw2 {
    public static final int e = 8;

    @dza
    public final g a;

    @dza
    public final h b;

    @dza
    public final loa c;

    @k1b
    public g4f d;

    public uw2(@dza g gVar, @dza h hVar, float f, @k1b g4f g4fVar) {
        this.a = gVar;
        this.b = hVar;
        this.c = vtc.mutableFloatStateOf(f);
        this.d = g4fVar;
    }

    @dza
    public final h getInitialContentExit() {
        return this.b;
    }

    @k1b
    public final g4f getSizeTransform() {
        return this.d;
    }

    @dza
    public final g getTargetContentEnter() {
        return this.a;
    }

    public final float getTargetContentZIndex() {
        return this.c.getFloatValue();
    }

    public final void setSizeTransform$animation_release(@k1b g4f g4fVar) {
        this.d = g4fVar;
    }

    public final void setTargetContentZIndex(float f) {
        this.c.setFloatValue(f);
    }

    public /* synthetic */ uw2(g gVar, h hVar, float f, g4f g4fVar, int i, oo3 oo3Var) {
        this(gVar, hVar, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? a.SizeTransform$default(false, null, 3, null) : g4fVar);
    }
}
