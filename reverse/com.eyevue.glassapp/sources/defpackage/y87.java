package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class y87 implements hj8 {

    @dza
    public final j3g a;
    public final int b;

    @dza
    public final rng c;

    @dza
    public final dm6<e5g> d;

    @p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier$measure$1\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,371:1\n26#2:372\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier$measure$1\n*L\n209#1:372\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ n a;
        public final /* synthetic */ y87 b;
        public final /* synthetic */ t c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, y87 y87Var, t tVar, int i) {
            super(1);
            this.a = nVar;
            this.b = y87Var;
            this.c = tVar;
            this.d = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            n nVar = this.a;
            int cursorOffset = this.b.getCursorOffset();
            rng transformedText = this.b.getTransformedText();
            e5g e5gVarInvoke = this.b.getTextLayoutResultProvider().invoke();
            this.b.getScrollerPosition().update(xqb.Horizontal, i3g.getCursorRectInScroller(nVar, cursorOffset, transformedText, e5gVarInvoke != null ? e5gVarInvoke.getValue() : null, this.a.getLayoutDirection() == ti8.Rtl, this.c.getWidth()), this.d, this.c.getWidth());
            t.a.placeRelative$default(aVar, this.c, Math.round(-this.b.getScrollerPosition().getOffset()), 0, 0.0f, 4, null);
        }
    }

    public y87(@dza j3g j3gVar, int i, @dza rng rngVar, @dza dm6<e5g> dm6Var) {
        this.a = j3gVar;
        this.b = i;
        this.c = rngVar;
        this.d = dm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ y87 copy$default(y87 y87Var, j3g j3gVar, int i, rng rngVar, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j3gVar = y87Var.a;
        }
        if ((i2 & 2) != 0) {
            i = y87Var.b;
        }
        if ((i2 & 4) != 0) {
            rngVar = y87Var.c;
        }
        if ((i2 & 8) != 0) {
            dm6Var = y87Var.d;
        }
        return y87Var.copy(j3gVar, i, rngVar, dm6Var);
    }

    @dza
    public final j3g component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @dza
    public final rng component3() {
        return this.c;
    }

    @dza
    public final dm6<e5g> component4() {
        return this.d;
    }

    @dza
    public final y87 copy(@dza j3g j3gVar, int i, @dza rng rngVar, @dza dm6<e5g> dm6Var) {
        return new y87(j3gVar, i, rngVar, dm6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y87)) {
            return false;
        }
        y87 y87Var = (y87) obj;
        return t08.areEqual(this.a, y87Var.a) && this.b == y87Var.b && t08.areEqual(this.c, y87Var.c) && t08.areEqual(this.d, y87Var.d);
    }

    public final int getCursorOffset() {
        return this.b;
    }

    @dza
    public final j3g getScrollerPosition() {
        return this.a;
    }

    @dza
    public final dm6<e5g> getTextLayoutResultProvider() {
        return this.d;
    }

    @dza
    public final rng getTransformedText() {
        return this.c;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @Override // defpackage.hj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo214measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(fy9Var.maxIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)) < ku2.m2962getMaxWidthimpl(j) ? j : ku2.m2953copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        int iMin = Math.min(tVarMo1911measureBRTryo0.getWidth(), ku2.m2962getMaxWidthimpl(j));
        return n.layout$default(nVar, iMin, tVarMo1911measureBRTryo0.getHeight(), null, new a(nVar, this, tVarMo1911measureBRTryo0, iMin), 4, null);
    }

    @dza
    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ')';
    }
}
