package defpackage;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1#2:876\n*E\n"})
public final class tn4 {

    @dza
    public final Context a;
    public final int b;
    public long c = xu7.b.m5253getZeroYbymL2g();

    @k1b
    public EdgeEffect d;

    @k1b
    public EdgeEffect e;

    @k1b
    public EdgeEffect f;

    @k1b
    public EdgeEffect g;

    @k1b
    public EdgeEffect h;

    @k1b
    public EdgeEffect i;

    @k1b
    public EdgeEffect j;

    @k1b
    public EdgeEffect k;

    public tn4(@dza Context context, @m92 int i) {
        this.a = context;
        this.b = i;
    }

    private final EdgeEffect createEdgeEffect() {
        EdgeEffect edgeEffectCreate = sn4.a.create(this.a);
        edgeEffectCreate.setColor(this.b);
        if (!xu7.m5246equalsimpl0(this.c, xu7.b.m5253getZeroYbymL2g())) {
            edgeEffectCreate.setSize(xu7.m5248getWidthimpl(this.c), xu7.m5247getHeightimpl(this.c));
        }
        return edgeEffectCreate;
    }

    private final boolean isAnimating(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    private final boolean isStretched(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(sn4.a.getDistanceCompat(edgeEffect) == 0.0f);
    }

    public final void forEachEffect(@dza gm6<? super EdgeEffect, u1h> gm6Var) {
        EdgeEffect edgeEffect = this.d;
        if (edgeEffect != null) {
            gm6Var.invoke(edgeEffect);
        }
        EdgeEffect edgeEffect2 = this.e;
        if (edgeEffect2 != null) {
            gm6Var.invoke(edgeEffect2);
        }
        EdgeEffect edgeEffect3 = this.f;
        if (edgeEffect3 != null) {
            gm6Var.invoke(edgeEffect3);
        }
        EdgeEffect edgeEffect4 = this.g;
        if (edgeEffect4 != null) {
            gm6Var.invoke(edgeEffect4);
        }
    }

    @dza
    public final EdgeEffect getOrCreateBottomEffect() {
        EdgeEffect edgeEffect = this.e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.e = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateBottomEffectNegation() {
        EdgeEffect edgeEffect = this.i;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.i = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateLeftEffect() {
        EdgeEffect edgeEffect = this.f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.f = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateLeftEffectNegation() {
        EdgeEffect edgeEffect = this.j;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.j = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateRightEffect() {
        EdgeEffect edgeEffect = this.g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.g = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateRightEffectNegation() {
        EdgeEffect edgeEffect = this.k;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.k = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateTopEffect() {
        EdgeEffect edgeEffect = this.d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.d = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    @dza
    public final EdgeEffect getOrCreateTopEffectNegation() {
        EdgeEffect edgeEffect = this.h;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectCreateEdgeEffect = createEdgeEffect();
        this.h = edgeEffectCreateEdgeEffect;
        return edgeEffectCreateEdgeEffect;
    }

    public final boolean isBottomAnimating() {
        return isAnimating(this.e);
    }

    public final boolean isBottomNegationStretched() {
        return isStretched(this.i);
    }

    public final boolean isBottomStretched() {
        return isStretched(this.e);
    }

    public final boolean isLeftAnimating() {
        return isAnimating(this.f);
    }

    public final boolean isLeftNegationStretched() {
        return isStretched(this.j);
    }

    public final boolean isLeftStretched() {
        return isStretched(this.f);
    }

    public final boolean isRightAnimating() {
        return isAnimating(this.g);
    }

    public final boolean isRightNegationStretched() {
        return isStretched(this.k);
    }

    public final boolean isRightStretched() {
        return isStretched(this.g);
    }

    public final boolean isTopAnimating() {
        return isAnimating(this.d);
    }

    public final boolean isTopNegationStretched() {
        return isStretched(this.h);
    }

    public final boolean isTopStretched() {
        return isStretched(this.d);
    }

    /* JADX INFO: renamed from: setSize-ozmzZPI, reason: not valid java name */
    public final void m4506setSizeozmzZPI(long j) {
        this.c = j;
        EdgeEffect edgeEffect = this.d;
        if (edgeEffect != null) {
            edgeEffect.setSize(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
        }
        EdgeEffect edgeEffect2 = this.e;
        if (edgeEffect2 != null) {
            edgeEffect2.setSize(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
        }
        EdgeEffect edgeEffect3 = this.f;
        if (edgeEffect3 != null) {
            edgeEffect3.setSize(xu7.m5247getHeightimpl(j), xu7.m5248getWidthimpl(j));
        }
        EdgeEffect edgeEffect4 = this.g;
        if (edgeEffect4 != null) {
            edgeEffect4.setSize(xu7.m5247getHeightimpl(j), xu7.m5248getWidthimpl(j));
        }
        EdgeEffect edgeEffect5 = this.h;
        if (edgeEffect5 != null) {
            edgeEffect5.setSize(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
        }
        EdgeEffect edgeEffect6 = this.i;
        if (edgeEffect6 != null) {
            edgeEffect6.setSize(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
        }
        EdgeEffect edgeEffect7 = this.j;
        if (edgeEffect7 != null) {
            edgeEffect7.setSize(xu7.m5247getHeightimpl(j), xu7.m5248getWidthimpl(j));
        }
        EdgeEffect edgeEffect8 = this.k;
        if (edgeEffect8 != null) {
            edgeEffect8.setSize(xu7.m5247getHeightimpl(j), xu7.m5248getWidthimpl(j));
        }
    }
}
