package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,252:1\n148#2:253\n81#3:254\n81#3:255\n107#3,2:256\n81#3:258\n107#3,2:259\n81#3:261\n107#3,2:262\n81#3:264\n107#3,2:265\n*S KotlinDebug\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutState\n*L\n80#1:253\n46#1:254\n73#1:255\n73#1:256,2\n74#1:258\n74#1:259,2\n75#1:261\n75#1:262,2\n80#1:264\n80#1:265,2\n*E\n"})
public final class h5g {
    public static final int i = 8;

    @dza
    public z2g a;

    @k1b
    public wm6<? super cz3, ? super dm6<d5g>, u1h> b;

    @dza
    public final z2g c;

    @dza
    public final jqa d;

    @dza
    public final jqa e;

    @dza
    public final jqa f;

    @dza
    public final jqa g;

    @dza
    public final vb1 h;

    public static final class a extends ah8 implements dm6<d5g> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final d5g invoke() {
            return h5g.this.a.getValue();
        }
    }

    public h5g() {
        z2g z2gVar = new z2g();
        this.a = z2gVar;
        this.c = z2gVar;
        this.d = j7f.mutableStateOf(null, j7f.neverEqualPolicy());
        this.e = j7f.mutableStateOf(null, j7f.neverEqualPolicy());
        this.f = j7f.mutableStateOf(null, j7f.neverEqualPolicy());
        this.g = o7f.mutableStateOf$default(yf4.m5424boximpl(yf4.m5426constructorimpl(0)), null, 2, null);
        this.h = xb1.BringIntoViewRequester();
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k$default, reason: not valid java name */
    public static /* synthetic */ int m2131getOffsetForPosition3MmeM6k$default(h5g h5gVar, long j, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return h5gVar.m2134getOffsetForPosition3MmeM6k(j, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX INFO: renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(long j) {
        ocd zero;
        ri8 textLayoutNodeCoordinates = getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null) {
            zero = ocd.e.getZero();
        } else {
            if (textLayoutNodeCoordinates.isAttached()) {
                ri8 decoratorNodeCoordinates = getDecoratorNodeCoordinates();
                zero = null;
                if (decoratorNodeCoordinates != null) {
                    zero = ri8.localBoundingBoxOf$default(decoratorNodeCoordinates, textLayoutNodeCoordinates, false, 2, null);
                }
            } else {
                zero = ocd.e.getZero();
            }
            if (zero == null) {
                zero = ocd.e.getZero();
            }
        }
        return i5g.m2257coerceIn3MmeM6k(j, zero);
    }

    @dza
    public final vb1 getBringIntoViewRequester() {
        return this.h;
    }

    @k1b
    public final ri8 getCoreNodeCoordinates() {
        return (ri8) this.e.getValue();
    }

    @k1b
    public final ri8 getDecoratorNodeCoordinates() {
        return (ri8) this.f.getValue();
    }

    @k1b
    public final d5g getLayoutResult() {
        return this.c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMinHeightForSingleLineField-D9Ej5fM, reason: not valid java name */
    public final float m2133getMinHeightForSingleLineFieldD9Ej5fM() {
        return ((yf4) this.g.getValue()).m5440unboximpl();
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m2134getOffsetForPosition3MmeM6k(long j, boolean z) {
        d5g layoutResult = getLayoutResult();
        if (layoutResult == null) {
            return -1;
        }
        if (z) {
            j = m2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(j);
        }
        return layoutResult.m1243getOffsetForPositionk4lQ0M(i5g.m2258fromDecorationToTextLayoutUv8p0NA(this, j));
    }

    @k1b
    public final wm6<cz3, dm6<d5g>, u1h> getOnTextLayout() {
        return this.b;
    }

    @k1b
    public final ri8 getTextLayoutNodeCoordinates() {
        return (ri8) this.d.getValue();
    }

    /* JADX INFO: renamed from: isPositionOnText-k-4lQ0M, reason: not valid java name */
    public final boolean m2135isPositionOnTextk4lQ0M(long j) {
        d5g layoutResult = getLayoutResult();
        if (layoutResult == null) {
            return false;
        }
        long jM2258fromDecorationToTextLayoutUv8p0NA = i5g.m2258fromDecorationToTextLayoutUv8p0NA(this, m2132coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(j));
        int lineForVerticalPosition = layoutResult.getLineForVerticalPosition(kib.m2900getYimpl(jM2258fromDecorationToTextLayoutUv8p0NA));
        return kib.m2899getXimpl(jM2258fromDecorationToTextLayoutUv8p0NA) >= layoutResult.getLineLeft(lineForVerticalPosition) && kib.m2899getXimpl(jM2258fromDecorationToTextLayoutUv8p0NA) <= layoutResult.getLineRight(lineForVerticalPosition);
    }

    @dza
    /* JADX INFO: renamed from: layoutWithNewMeasureInputs--hBUhpc, reason: not valid java name */
    public final d5g m2136layoutWithNewMeasureInputshBUhpc(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza lc6.b bVar, long j) {
        d5g d5gVarM5571layoutWithNewMeasureInputshBUhpc = this.a.m5571layoutWithNewMeasureInputshBUhpc(cz3Var, ti8Var, bVar, j);
        wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var = this.b;
        if (wm6Var != null) {
            wm6Var.invoke(cz3Var, new a());
        }
        return d5gVarM5571layoutWithNewMeasureInputshBUhpc;
    }

    public final void setCoreNodeCoordinates(@k1b ri8 ri8Var) {
        this.e.setValue(ri8Var);
    }

    public final void setDecoratorNodeCoordinates(@k1b ri8 ri8Var) {
        this.f.setValue(ri8Var);
    }

    /* JADX INFO: renamed from: setMinHeightForSingleLineField-0680j_4, reason: not valid java name */
    public final void m2137setMinHeightForSingleLineField0680j_4(float f) {
        this.g.setValue(yf4.m5424boximpl(f));
    }

    public final void setOnTextLayout(@k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var) {
        this.b = wm6Var;
    }

    public final void setTextLayoutNodeCoordinates(@k1b ri8 ri8Var) {
        this.d.setValue(ri8Var);
    }

    public final void updateNonMeasureInputs(@dza sng sngVar, @dza s6g s6gVar, boolean z, boolean z2) {
        this.a.updateNonMeasureInputs(sngVar, s6gVar, z, z2);
    }
}
