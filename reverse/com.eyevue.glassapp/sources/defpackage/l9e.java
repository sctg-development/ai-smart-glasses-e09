package defpackage;

import androidx.compose.foundation.l;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class l9e extends e.d implements jj8 {
    public static final int g1 = 8;

    @dza
    public l X;
    public boolean Y;
    public boolean Z;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ int b;
        public final /* synthetic */ t c;

        /* JADX INFO: renamed from: l9e$a$a, reason: collision with other inner class name */
        public static final class C0499a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ t a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0499a(t tVar, int i, int i2) {
                super(1);
                this.a = tVar;
                this.b = i;
                this.c = i2;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                t.a.placeRelativeWithLayer$default(aVar, this.a, this.b, this.c, 0.0f, (gm6) null, 12, (Object) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, t tVar) {
            super(1);
            this.b = i;
            this.c = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            int iCoerceIn = y6d.coerceIn(l9e.this.getScrollerState().getValue(), 0, this.b);
            int i = l9e.this.isReversed() ? iCoerceIn - this.b : -iCoerceIn;
            aVar.withMotionFrameOfReferencePlacement(new C0499a(this.c, l9e.this.isVertical() ? 0 : i, l9e.this.isVertical() ? i : 0));
        }
    }

    public l9e(@dza l lVar, boolean z, boolean z2) {
        this.X = lVar;
        this.Y = z;
        this.Z = z2;
    }

    @dza
    public final l getScrollerState() {
        return this.X;
    }

    public final boolean isReversed() {
        return this.Y;
    }

    public final boolean isVertical() {
        return this.Z;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.Z ? l08Var.maxIntrinsicHeight(i) : l08Var.maxIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.Z ? l08Var.maxIntrinsicWidth(Integer.MAX_VALUE) : l08Var.maxIntrinsicWidth(i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        cw1.m1108checkScrollableContainerConstraintsK40F9xA(j, this.Z ? xqb.Vertical : xqb.Horizontal);
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, 0, this.Z ? ku2.m2962getMaxWidthimpl(j) : Integer.MAX_VALUE, 0, this.Z ? Integer.MAX_VALUE : ku2.m2961getMaxHeightimpl(j), 5, null));
        int iCoerceAtMost = y6d.coerceAtMost(tVarMo1911measureBRTryo0.getWidth(), ku2.m2962getMaxWidthimpl(j));
        int iCoerceAtMost2 = y6d.coerceAtMost(tVarMo1911measureBRTryo0.getHeight(), ku2.m2961getMaxHeightimpl(j));
        int height = tVarMo1911measureBRTryo0.getHeight() - iCoerceAtMost2;
        int width = tVarMo1911measureBRTryo0.getWidth() - iCoerceAtMost;
        if (!this.Z) {
            height = width;
        }
        this.X.setMaxValue$foundation_release(height);
        this.X.setViewportSize$foundation_release(this.Z ? iCoerceAtMost2 : iCoerceAtMost);
        return n.layout$default(nVar, iCoerceAtMost, iCoerceAtMost2, null, new a(height, tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.Z ? l08Var.minIntrinsicHeight(i) : l08Var.minIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.Z ? l08Var.minIntrinsicWidth(Integer.MAX_VALUE) : l08Var.minIntrinsicWidth(i);
    }

    public final void setReversed(boolean z) {
        this.Y = z;
    }

    public final void setScrollerState(@dza l lVar) {
        this.X = lVar;
    }

    public final void setVertical(boolean z) {
        this.Z = z;
    }
}
