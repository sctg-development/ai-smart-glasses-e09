package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class n2g {

    @dza
    public static final a a = new a(null);
    public static final int b = 0;

    @p9f({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,436:1\n1#2:437\n702#3:438\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegate$Companion\n*L\n148#1:438\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: n2g$a$a, reason: collision with other inner class name */
        public static final class C0549a extends ah8 implements gm6<List<? extends go4>, u1h> {
            public final /* synthetic */ jo4 a;
            public final /* synthetic */ gm6<v3g, u1h> b;
            public final /* synthetic */ gdd.h<u4g> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0549a(jo4 jo4Var, gm6<? super v3g, u1h> gm6Var, gdd.h<u4g> hVar) {
                super(1);
                this.a = jo4Var;
                this.b = gm6Var;
                this.c = hVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(List<? extends go4> list) {
                invoke2(list);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza List<? extends go4> list) {
                n2g.a.onEditCommand$foundation_release(list, this.a, this.b, this.c.a);
            }
        }

        public static final class b extends ah8 implements gm6<nq9, u1h> {
            public final /* synthetic */ ri8 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ri8 ri8Var) {
                super(1);
                this.a = ri8Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(nq9 nq9Var) {
                m3333invoke58bKbWc(nq9Var.m3460unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
            public final void m3333invoke58bKbWc(@dza float[] fArr) {
                if (this.a.isAttached()) {
                    si8.findRootCoordinates(this.a).mo1633transformFromEL8BTi8(this.a, fArr);
                }
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: drawHighlight-Le-punE, reason: not valid java name */
        private final void m3327drawHighlightLepunE(cp1 cp1Var, long j, pib pibVar, d5g d5gVar, pvb pvbVar) {
            int iOriginalToTransformed = pibVar.originalToTransformed(e6g.m1551getMinimpl(j));
            int iOriginalToTransformed2 = pibVar.originalToTransformed(e6g.m1550getMaximpl(j));
            if (iOriginalToTransformed != iOriginalToTransformed2) {
                cp1Var.drawPath(d5gVar.getPathForRange(iOriginalToTransformed, iOriginalToTransformed2), pvbVar);
            }
        }

        /* JADX INFO: renamed from: layout-_EkL_-Y$foundation_release$default, reason: not valid java name */
        public static /* synthetic */ msg m3328layout_EkL_Y$foundation_release$default(a aVar, q1g q1gVar, long j, ti8 ti8Var, d5g d5gVar, int i, Object obj) {
            if ((i & 8) != 0) {
                d5gVar = null;
            }
            return aVar.m3331layout_EkL_Y$foundation_release(q1gVar, j, ti8Var, d5gVar);
        }

        @dza
        /* JADX INFO: renamed from: applyCompositionDecoration-72CqOWE, reason: not valid java name */
        public final rng m3329applyCompositionDecoration72CqOWE(long j, @dza rng rngVar) {
            int iOriginalToTransformed = rngVar.getOffsetMapping().originalToTransformed(e6g.m1553getStartimpl(j));
            int iOriginalToTransformed2 = rngVar.getOffsetMapping().originalToTransformed(e6g.m1548getEndimpl(j));
            int iMin = Math.min(iOriginalToTransformed, iOriginalToTransformed2);
            int iMax = Math.max(iOriginalToTransformed, iOriginalToTransformed2);
            iz.a aVar = new iz.a(rngVar.getText());
            aVar.addStyle(new eaf(0L, 0L, (rd6) null, (nd6) null, (od6) null, (lc6) null, (String) null, 0L, (et0) null, (b4g) null, (r19) null, 0L, o1g.b.getUnderline(), (dpe) null, (ogc) null, (fi4) null, 61439, (oo3) null), iMin, iMax);
            return new rng(aVar.toAnnotatedString(), rngVar.getOffsetMapping());
        }

        @lb8
        /* JADX INFO: renamed from: draw-Q1vqE60$foundation_release, reason: not valid java name */
        public final void m3330drawQ1vqE60$foundation_release(@dza cp1 cp1Var, @dza v3g v3gVar, long j, long j2, @dza pib pibVar, @dza d5g d5gVar, @dza pvb pvbVar, long j3) {
            if (!e6g.m1547getCollapsedimpl(j)) {
                pvbVar.mo3888setColor8_81llA(j3);
                m3327drawHighlightLepunE(cp1Var, j, pibVar, d5gVar, pvbVar);
            } else if (!e6g.m1547getCollapsedimpl(j2)) {
                e92 e92VarM1574boximpl = e92.m1574boximpl(d5gVar.getLayoutInput().getStyle().m4291getColor0d7_KjU());
                if (e92VarM1574boximpl.m1594unboximpl() == 16) {
                    e92VarM1574boximpl = null;
                }
                long jM1594unboximpl = e92VarM1574boximpl != null ? e92VarM1574boximpl.m1594unboximpl() : e92.b.m1610getBlack0d7_KjU();
                pvbVar.mo3888setColor8_81llA(e92.m1583copywmQWz5c$default(jM1594unboximpl, e92.m1586getAlphaimpl(jM1594unboximpl) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                m3327drawHighlightLepunE(cp1Var, j2, pibVar, d5gVar, pvbVar);
            } else if (!e6g.m1547getCollapsedimpl(v3gVar.m4833getSelectiond9O1mEE())) {
                pvbVar.mo3888setColor8_81llA(j3);
                m3327drawHighlightLepunE(cp1Var, v3gVar.m4833getSelectiond9O1mEE(), pibVar, d5gVar, pvbVar);
            }
            y5g.a.paint(cp1Var, d5gVar);
        }

        @lb8
        @dza
        /* JADX INFO: renamed from: layout-_EkL_-Y$foundation_release, reason: not valid java name */
        public final msg<Integer, Integer, d5g> m3331layout_EkL_Y$foundation_release(@dza q1g q1gVar, long j, @dza ti8 ti8Var, @k1b d5g d5gVar) {
            d5g d5gVarM3905layoutNN6EwU = q1gVar.m3905layoutNN6EwU(j, ti8Var, d5gVar);
            return new msg<>(Integer.valueOf(xu7.m5248getWidthimpl(d5gVarM3905layoutNN6EwU.m1244getSizeYbymL2g())), Integer.valueOf(xu7.m5247getHeightimpl(d5gVarM3905layoutNN6EwU.m1244getSizeYbymL2g())), d5gVarM3905layoutNN6EwU);
        }

        @lb8
        public final void notifyFocusedRect$foundation_release(@dza v3g v3gVar, @dza q1g q1gVar, @dza d5g d5gVar, @dza ri8 ri8Var, @dza u4g u4gVar, boolean z, @dza pib pibVar) {
            ocd boundingBox;
            if (z) {
                int iOriginalToTransformed = pibVar.originalToTransformed(e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()));
                if (iOriginalToTransformed < d5gVar.getLayoutInput().getText().length()) {
                    boundingBox = d5gVar.getBoundingBox(iOriginalToTransformed);
                } else {
                    boundingBox = iOriginalToTransformed != 0 ? d5gVar.getBoundingBox(iOriginalToTransformed - 1) : new ocd(0.0f, 0.0f, 1.0f, xu7.m5247getHeightimpl(o2g.computeSizeForDefaultText$default(q1gVar.getStyle(), q1gVar.getDensity(), q1gVar.getFontFamilyResolver(), null, 0, 24, null)));
                }
                long jMo1629localToRootMKHz9U = ri8Var.mo1629localToRootMKHz9U(oib.Offset(boundingBox.getLeft(), boundingBox.getTop()));
                u4gVar.notifyFocusedRect(ucd.m4651Recttz77jQw(oib.Offset(kib.m2899getXimpl(jMo1629localToRootMKHz9U), kib.m2900getYimpl(jMo1629localToRootMKHz9U)), c4f.Size(boundingBox.getWidth(), boundingBox.getHeight())));
            }
        }

        @lb8
        public final void onBlur$foundation_release(@dza u4g u4gVar, @dza jo4 jo4Var, @dza gm6<? super v3g, u1h> gm6Var) {
            gm6Var.invoke(v3g.m4828copy3r_uNRQ$default(jo4Var.toTextFieldValue(), (iz) null, 0L, (e6g) null, 3, (Object) null));
            u4gVar.dispose();
        }

        @lb8
        public final void onEditCommand$foundation_release(@dza List<? extends go4> list, @dza jo4 jo4Var, @dza gm6<? super v3g, u1h> gm6Var, @k1b u4g u4gVar) {
            v3g v3gVarApply = jo4Var.apply(list);
            if (u4gVar != null) {
                u4gVar.updateState(null, v3gVarApply);
            }
            gm6Var.invoke(v3gVarApply);
        }

        @lb8
        @dza
        public final u4g onFocus$foundation_release(@dza o4g o4gVar, @dza v3g v3gVar, @dza jo4 jo4Var, @dza tj7 tj7Var, @dza gm6<? super v3g, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
            return restartInput$foundation_release(o4gVar, v3gVar, jo4Var, tj7Var, gm6Var, gm6Var2);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, u4g] */
        @lb8
        @dza
        public final u4g restartInput$foundation_release(@dza o4g o4gVar, @dza v3g v3gVar, @dza jo4 jo4Var, @dza tj7 tj7Var, @dza gm6<? super v3g, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
            gdd.h hVar = new gdd.h();
            ?? StartInput = o4gVar.startInput(v3gVar, tj7Var, new C0549a(jo4Var, gm6Var, hVar), gm6Var2);
            hVar.a = StartInput;
            return StartInput;
        }

        @lb8
        /* JADX INFO: renamed from: setCursorOffset-ULxng0E$foundation_release, reason: not valid java name */
        public final void m3332setCursorOffsetULxng0E$foundation_release(long j, @dza e5g e5gVar, @dza jo4 jo4Var, @dza pib pibVar, @dza gm6<? super v3g, u1h> gm6Var) {
            gm6Var.invoke(v3g.m4828copy3r_uNRQ$default(jo4Var.toTextFieldValue(), (iz) null, f6g.TextRange(pibVar.transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(e5gVar, j, false, 2, null))), (e6g) null, 5, (Object) null));
        }

        @lb8
        public final void updateTextLayoutResult$foundation_release(@dza u4g u4gVar, @dza v3g v3gVar, @dza pib pibVar, @dza e5g e5gVar) {
            ri8 decorationBoxCoordinates;
            ri8 innerTextFieldCoordinates = e5gVar.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.isAttached() || (decorationBoxCoordinates = e5gVar.getDecorationBoxCoordinates()) == null) {
                return;
            }
            u4gVar.updateTextLayoutResult(v3gVar, pibVar, e5gVar.getValue(), new b(innerTextFieldCoordinates), zde.visibleBounds(innerTextFieldCoordinates), innerTextFieldCoordinates.localBoundingBoxOf(decorationBoxCoordinates, false));
        }

        private a() {
        }
    }
}
