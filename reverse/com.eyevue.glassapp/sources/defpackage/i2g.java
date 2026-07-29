package defpackage;

import androidx.compose.foundation.l;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,627:1\n1#2:628\n708#3:629\n696#3:630\n256#4:631\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode\n*L\n491#1:629\n491#1:630\n508#1:631\n*E\n"})
public final class i2g extends ex3 implements jj8, th4, sn2, cv6, qee {
    public static final int v1 = 8;
    public boolean g1;
    public boolean h1;

    @dza
    public h5g i1;

    @dza
    public sng j1;

    @dza
    public n3g k1;

    @dza
    public qc1 l1;
    public boolean m1;

    @dza
    public l n1;

    @dza
    public xqb o1;

    @k1b
    public s68 q1;

    @k1b
    public e6g r1;
    public int t1;

    @dza
    public final c3g u1;

    @dza
    public final ha3 p1 = new ha3();

    @dza
    public ocd s1 = new ocd(-1.0f, -1.0f, -1.0f, -1.0f);

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ n b;
        public final /* synthetic */ int c;
        public final /* synthetic */ t d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, int i, t tVar) {
            super(1);
            this.b = nVar;
            this.c = i;
            this.d = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            i2g.this.m2256updateScrollStatetIlFzwE(this.b, this.c, this.d.getWidth(), i2g.this.j1.getVisualText().m1756getSelectiond9O1mEE(), this.b.getLayoutDirection());
            t.a.placeRelative$default(aVar, this.d, -i2g.this.n1.getValue(), 0, 0.0f, 4, null);
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ n b;
        public final /* synthetic */ int c;
        public final /* synthetic */ t d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n nVar, int i, t tVar) {
            super(1);
            this.b = nVar;
            this.c = i;
            this.d = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            i2g.this.m2256updateScrollStatetIlFzwE(this.b, this.c, this.d.getHeight(), i2g.this.j1.getVisualText().m1756getSelectiond9O1mEE(), this.b.getLayoutDirection());
            t.a.placeRelative$default(aVar, this.d, 0, -i2g.this.n1.getValue(), 0.0f, 4, null);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", f = "TextFieldCoreModifier.kt", i = {}, l = {563}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        @p9f({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode$startCursorJob$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,627:1\n1#2:628\n*E\n"})
        public static final class a extends ah8 implements dm6<Integer> {
            public final /* synthetic */ i2g a;
            public final /* synthetic */ gdd.f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(i2g i2gVar, gdd.f fVar) {
                super(0);
                this.a = i2gVar;
                this.b = fVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Integer invoke() {
                this.a.j1.getVisualText();
                Integer numValueOf = Integer.valueOf(((this.a.isAttached() && ((vsh) tn2.currentValueOf(this.a, yn2.getLocalWindowInfo())).isWindowFocused()) ? 1 : 2) * this.b.a);
                this.b.a *= -1;
                return numValueOf;
            }
        }

        @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2", f = "TextFieldCoreModifier.kt", i = {}, l = {565}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<Integer, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ int b;
            public final /* synthetic */ i2g c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(i2g i2gVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = i2gVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                b bVar = new b(this.c, uy2Var);
                bVar.b = ((Number) obj).intValue();
                return bVar;
            }

            @k1b
            public final Object invoke(int i, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(Integer.valueOf(i), uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (Math.abs(this.b) == 1) {
                        ha3 ha3Var = this.c.p1;
                        this.a = 1;
                        if (ha3Var.snapToVisibleAndAnimate(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(Integer num, uy2<? super u1h> uy2Var) {
                return invoke(num.intValue(), uy2Var);
            }
        }

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return i2g.this.new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gdd.f fVar = new gdd.f();
                fVar.a = 1;
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new a(i2g.this, fVar));
                b bVar = new b(i2g.this, null);
                this.a = 1;
                if (mv5.collectLatest(iu5VarSnapshotFlow, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", i = {}, l = {448, 451}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ float c;
        public final /* synthetic */ ocd d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, ocd ocdVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = f;
            this.d = ocdVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return i2g.this.new d(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            l lVar = i2g.this.n1;
            float fRoundToNext = h2g.roundToNext(this.c);
            this.a = 1;
            if (y8e.scrollBy(lVar, fRoundToNext, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            vb1 bringIntoViewRequester = i2g.this.i1.getBringIntoViewRequester();
            ocd ocdVar = this.d;
            this.a = 2;
            if (bringIntoViewRequester.bringIntoView(ocdVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    public i2g(boolean z, boolean z2, @dza h5g h5gVar, @dza sng sngVar, @dza n3g n3gVar, @dza qc1 qc1Var, boolean z3, @dza l lVar, @dza xqb xqbVar) {
        this.g1 = z;
        this.h1 = z2;
        this.i1 = h5gVar;
        this.j1 = sngVar;
        this.k1 = n3gVar;
        this.l1 = qc1Var;
        this.m1 = z3;
        this.n1 = lVar;
        this.o1 = xqbVar;
        this.u1 = (c3g) a(gv.textFieldMagnifierNode(this.j1, this.k1, this.i1, this.g1 || this.h1));
    }

    /* JADX INFO: renamed from: calculateOffsetToFollow-72CqOWE, reason: not valid java name */
    private final int m2252calculateOffsetToFollow72CqOWE(long j, int i) {
        e6g e6gVar = this.r1;
        if (e6gVar == null || e6g.m1548getEndimpl(j) != e6g.m1548getEndimpl(e6gVar.m1557unboximpl())) {
            return e6g.m1548getEndimpl(j);
        }
        e6g e6gVar2 = this.r1;
        if (e6gVar2 == null || e6g.m1553getStartimpl(j) != e6g.m1553getStartimpl(e6gVar2.m1557unboximpl())) {
            return e6g.m1553getStartimpl(j);
        }
        if (i != this.t1) {
            return e6g.m1553getStartimpl(j);
        }
        return -1;
    }

    private final void drawCursor(wh4 wh4Var) {
        float cursorAlpha = this.p1.getCursorAlpha();
        if (cursorAlpha != 0.0f && getShowCursor()) {
            ocd cursorRect = this.k1.getCursorRect();
            wh4.m5061drawLine1RTmtNc$default(wh4Var, this.l1, cursorRect.m3561getTopCenterF1C5BW0(), cursorRect.m3554getBottomCenterF1C5BW0(), cursorRect.getWidth(), 0, null, cursorAlpha, null, 0, 432, null);
        }
    }

    private final void drawHighlight(wh4 wh4Var, zvb<e4g, e6g> zvbVar, d5g d5gVar) {
        int iM1528unboximpl = zvbVar.component1().m1528unboximpl();
        long jM1557unboximpl = zvbVar.component2().m1557unboximpl();
        if (e6g.m1547getCollapsedimpl(jM1557unboximpl)) {
            return;
        }
        w1c pathForRange = d5gVar.getPathForRange(e6g.m1551getMinimpl(jM1557unboximpl), e6g.m1550getMaximpl(jM1557unboximpl));
        if (!e4g.m1525equalsimpl0(iM1528unboximpl, e4g.b.m1529getHandwritingDeletePreviewsxJuwY())) {
            wh4.m5066drawPathLG529CI$default(wh4Var, pathForRange, ((m6g) tn2.currentValueOf(this, n6g.getLocalTextSelectionColors())).m3221getBackgroundColor0d7_KjU(), 0.0f, null, null, 0, 60, null);
            return;
        }
        qc1 brush = d5gVar.getLayoutInput().getStyle().getBrush();
        if (brush != null) {
            wh4.m5065drawPathGBMwjPU$default(wh4Var, pathForRange, brush, 0.2f, null, null, 0, 56, null);
            return;
        }
        long jM4291getColor0d7_KjU = d5gVar.getLayoutInput().getStyle().m4291getColor0d7_KjU();
        if (jM4291getColor0d7_KjU == 16) {
            jM4291getColor0d7_KjU = e92.b.m1610getBlack0d7_KjU();
        }
        long j = jM4291getColor0d7_KjU;
        wh4.m5066drawPathLG529CI$default(wh4Var, pathForRange, e92.m1583copywmQWz5c$default(j, e92.m1586getAlphaimpl(j) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: drawSelection-Sb-Bc2M, reason: not valid java name */
    private final void m2253drawSelectionSbBc2M(wh4 wh4Var, long j, d5g d5gVar) {
        int iM1551getMinimpl = e6g.m1551getMinimpl(j);
        int iM1550getMaximpl = e6g.m1550getMaximpl(j);
        if (iM1551getMinimpl != iM1550getMaximpl) {
            wh4.m5066drawPathLG529CI$default(wh4Var, d5gVar.getPathForRange(iM1551getMinimpl, iM1550getMaximpl), ((m6g) tn2.currentValueOf(this, n6g.getLocalTextSelectionColors())).m3221getBackgroundColor0d7_KjU(), 0.0f, null, null, 0, 60, null);
        }
    }

    private final void drawText(wh4 wh4Var, d5g d5gVar) {
        y5g.a.paint(wh4Var.getDrawContext().getCanvas(), d5gVar);
    }

    private final boolean getShowCursor() {
        return this.m1 && (this.g1 || this.h1) && h2g.isSpecified(this.l1);
    }

    /* JADX INFO: renamed from: measureHorizontalScroll-3p2s80s, reason: not valid java name */
    private final jy9 m2254measureHorizontalScroll3p2s80s(n nVar, fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        int iMin = Math.min(tVarMo1911measureBRTryo0.getWidth(), ku2.m2962getMaxWidthimpl(j));
        return n.layout$default(nVar, iMin, tVarMo1911measureBRTryo0.getHeight(), null, new a(nVar, iMin, tVarMo1911measureBRTryo0), 4, null);
    }

    /* JADX INFO: renamed from: measureVerticalScroll-3p2s80s, reason: not valid java name */
    private final jy9 m2255measureVerticalScroll3p2s80s(n nVar, fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        int iMin = Math.min(tVarMo1911measureBRTryo0.getHeight(), ku2.m2961getMaxHeightimpl(j));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), iMin, null, new b(nVar, iMin, tVarMo1911measureBRTryo0), 4, null);
    }

    private final void startCursorJob() {
        this.q1 = of1.launch$default(getCoroutineScope(), null, null, new c(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX INFO: renamed from: updateScrollState-tIlFzwE, reason: not valid java name */
    public final void m2256updateScrollStatetIlFzwE(cz3 cz3Var, int i, int i2, long j, ti8 ti8Var) {
        d5g layoutResult;
        float f;
        this.n1.setMaxValue$foundation_release(i2 - i);
        int iM2252calculateOffsetToFollow72CqOWE = m2252calculateOffsetToFollow72CqOWE(j, i2);
        if (iM2252calculateOffsetToFollow72CqOWE < 0 || !getShowCursor() || (layoutResult = this.i1.getLayoutResult()) == null) {
            return;
        }
        ocd cursorRect = layoutResult.getCursorRect(y6d.coerceIn(iM2252calculateOffsetToFollow72CqOWE, (m32<Integer>) new lu7(0, layoutResult.getLayoutInput().getText().length())));
        ocd cursorRectInScroller = h2g.getCursorRectInScroller(cz3Var, cursorRect, ti8Var == ti8.Rtl, i2);
        if (cursorRectInScroller.getLeft() == this.s1.getLeft() && cursorRectInScroller.getTop() == this.s1.getTop() && i2 == this.t1) {
            return;
        }
        boolean z = this.o1 == xqb.Vertical;
        float top = z ? cursorRectInScroller.getTop() : cursorRectInScroller.getLeft();
        float bottom = z ? cursorRectInScroller.getBottom() : cursorRectInScroller.getRight();
        int value = this.n1.getValue();
        float f2 = value + i;
        if (bottom > f2) {
            f = bottom - f2;
        } else {
            float f3 = value;
            if (top >= f3 || bottom - top <= i) {
                f = (top >= f3 || bottom - top > ((float) i)) ? 0.0f : top - f3;
            } else {
                f = bottom - f2;
            }
        }
        this.r1 = e6g.m1541boximpl(j);
        this.s1 = cursorRectInScroller;
        this.t1 = i2;
        of1.launch$default(getCoroutineScope(), null, v13.UNDISPATCHED, new d(f, cursorRect, null), 1, null);
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        this.u1.applySemantics(dfeVar);
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        lv2Var.drawContent();
        f2g visualText = this.j1.getVisualText();
        d5g layoutResult = this.i1.getLayoutResult();
        if (layoutResult == null) {
            return;
        }
        zvb<e4g, e6g> highlight = visualText.getHighlight();
        if (highlight != null) {
            drawHighlight(lv2Var, highlight, layoutResult);
        }
        if (e6g.m1547getCollapsedimpl(visualText.m1756getSelectiond9O1mEE())) {
            drawText(lv2Var, layoutResult);
            if (visualText.shouldShowSelection()) {
                drawCursor(lv2Var);
            }
        } else {
            if (visualText.shouldShowSelection()) {
                m2253drawSelectionSbBc2M(lv2Var, visualText.m1756getSelectiond9O1mEE(), layoutResult);
            }
            drawText(lv2Var, layoutResult);
        }
        this.u1.draw(lv2Var);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return this.o1 == xqb.Vertical ? m2255measureVerticalScroll3p2s80s(nVar, fy9Var, j) : m2254measureHorizontalScroll3p2s80s(nVar, fy9Var, j);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        if (this.g1 && getShowCursor()) {
            startCursorJob();
        }
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.i1.setCoreNodeCoordinates(ri8Var);
        this.u1.onGloballyPositioned(ri8Var);
    }

    public final void updateNode(boolean z, boolean z2, @dza h5g h5gVar, @dza sng sngVar, @dza n3g n3gVar, @dza qc1 qc1Var, boolean z3, @dza l lVar, @dza xqb xqbVar) {
        boolean showCursor = getShowCursor();
        boolean z4 = this.g1;
        sng sngVar2 = this.j1;
        h5g h5gVar2 = this.i1;
        n3g n3gVar2 = this.k1;
        l lVar2 = this.n1;
        this.g1 = z;
        this.h1 = z2;
        this.i1 = h5gVar;
        this.j1 = sngVar;
        this.k1 = n3gVar;
        this.l1 = qc1Var;
        this.m1 = z3;
        this.n1 = lVar;
        this.o1 = xqbVar;
        this.u1.update(sngVar, n3gVar, h5gVar, z || z2);
        if (!getShowCursor()) {
            s68 s68Var = this.q1;
            if (s68Var != null) {
                s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
            }
            this.q1 = null;
            this.p1.cancelAndHide();
        } else if (!z4 || !t08.areEqual(sngVar2, sngVar) || !showCursor) {
            startCursorJob();
        }
        if (t08.areEqual(sngVar2, sngVar) && t08.areEqual(h5gVar2, h5gVar) && t08.areEqual(n3gVar2, n3gVar) && t08.areEqual(lVar2, lVar)) {
            return;
        }
        mj8.invalidateMeasurement(this);
    }
}
