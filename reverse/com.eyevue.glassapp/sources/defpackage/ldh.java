package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class ldh implements hj8 {

    @dza
    public final j3g a;
    public final int b;

    @dza
    public final rng c;

    @dza
    public final dm6<e5g> d;

    @p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/VerticalScrollLayoutModifier$measure$1\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,371:1\n26#2:372\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/VerticalScrollLayoutModifier$measure$1\n*L\n165#1:372\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ n a;
        public final /* synthetic */ ldh b;
        public final /* synthetic */ t c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, ldh ldhVar, t tVar, int i) {
            super(1);
            this.a = nVar;
            this.b = ldhVar;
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
            this.b.getScrollerPosition().update(xqb.Vertical, i3g.getCursorRectInScroller(nVar, cursorOffset, transformedText, e5gVarInvoke != null ? e5gVarInvoke.getValue() : null, false, this.c.getWidth()), this.d, this.c.getHeight());
            t.a.placeRelative$default(aVar, this.c, 0, Math.round(-this.b.getScrollerPosition().getOffset()), 0.0f, 4, null);
        }
    }

    public ldh(@dza j3g j3gVar, int i, @dza rng rngVar, @dza dm6<e5g> dm6Var) {
        this.a = j3gVar;
        this.b = i;
        this.c = rngVar;
        this.d = dm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ldh copy$default(ldh ldhVar, j3g j3gVar, int i, rng rngVar, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j3gVar = ldhVar.a;
        }
        if ((i2 & 2) != 0) {
            i = ldhVar.b;
        }
        if ((i2 & 4) != 0) {
            rngVar = ldhVar.c;
        }
        if ((i2 & 8) != 0) {
            dm6Var = ldhVar.d;
        }
        return ldhVar.copy(j3gVar, i, rngVar, dm6Var);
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
    public final ldh copy(@dza j3g j3gVar, int i, @dza rng rngVar, @dza dm6<e5g> dm6Var) {
        return new ldh(j3gVar, i, rngVar, dm6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ldh)) {
            return false;
        }
        ldh ldhVar = (ldh) obj;
        return t08.areEqual(this.a, ldhVar.a) && this.b == ldhVar.b && t08.areEqual(this.c, ldhVar.c) && t08.areEqual(this.d, ldhVar.d);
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
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        int iMin = Math.min(tVarMo1911measureBRTryo0.getHeight(), ku2.m2961getMaxHeightimpl(j));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), iMin, null, new a(nVar, this, tVarMo1911measureBRTryo0, iMin), 4, null);
    }

    @dza
    public String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.a + ", cursorOffset=" + this.b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.d + ')';
    }
}
