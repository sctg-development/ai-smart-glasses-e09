package defpackage;

import androidx.compose.ui.focus.l;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1099:1\n81#2:1100\n107#2,2:1101\n81#2:1103\n107#2,2:1104\n81#2:1106\n107#2,2:1107\n81#2:1109\n107#2,2:1110\n81#2:1112\n107#2,2:1113\n1#3:1115\n148#4:1116\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n89#1:1100\n89#1:1101,2\n126#1:1103\n126#1:1104,2\n131#1:1106\n131#1:1107,2\n161#1:1109\n161#1:1110,2\n167#1:1112\n167#1:1113,2\n863#1:1116\n*E\n"})
public final class k3g {
    public static final int w = 8;

    @k1b
    public final b1h a;

    @dza
    public pib b;

    @dza
    public gm6<? super v3g, u1h> c;

    @k1b
    public dr8 d;

    @dza
    public final jqa e;

    @dza
    public rkh f;

    @k1b
    public p22 g;

    @k1b
    public u6g h;

    @k1b
    public d47 i;

    @k1b
    public l j;

    @dza
    public final jqa k;

    @dza
    public final jqa l;
    public long m;

    @k1b
    public Integer n;
    public long o;

    @dza
    public final jqa p;

    @dza
    public final jqa q;
    public int r;

    @dza
    public v3g s;

    @k1b
    public ude t;

    @dza
    public final x1g u;

    @dza
    public final yja v;

    public static final class a implements x1g {
        public a() {
        }

        @Override // defpackage.x1g
        public void onCancel() {
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M, reason: not valid java name */
        public void mo2554onDownk4lQ0M(long j) {
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M, reason: not valid java name */
        public void mo2555onDragk4lQ0M(long j) {
            e5g layoutResult;
            d47 hapticFeedBack;
            k3g k3gVar = k3g.this;
            k3gVar.o = kib.m2904plusMKHz9U(k3gVar.o, j);
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release == null || (layoutResult = state$foundation_release.getLayoutResult()) == null) {
                return;
            }
            k3g k3gVar2 = k3g.this;
            k3gVar2.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(kib.m2904plusMKHz9U(k3gVar2.m, k3gVar2.o)));
            pib offsetMapping$foundation_release = k3gVar2.getOffsetMapping$foundation_release();
            kib kibVarM2549getCurrentDragPosition_m7T9E = k3gVar2.m2549getCurrentDragPosition_m7T9E();
            t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E);
            int iTransformedToOriginal = offsetMapping$foundation_release.transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, kibVarM2549getCurrentDragPosition_m7T9E.m2909unboximpl(), false, 2, null));
            long jTextRange = f6g.TextRange(iTransformedToOriginal, iTransformedToOriginal);
            if (e6g.m1546equalsimpl0(jTextRange, k3gVar2.getValue$foundation_release().m4833getSelectiond9O1mEE())) {
                return;
            }
            dr8 state$foundation_release2 = k3gVar2.getState$foundation_release();
            if ((state$foundation_release2 == null || state$foundation_release2.isInTouchMode()) && (hapticFeedBack = k3gVar2.getHapticFeedBack()) != null) {
                hapticFeedBack.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
            }
            k3gVar2.getOnValueChange$foundation_release().invoke(k3gVar2.m2543createTextFieldValueFDrldGo(k3gVar2.getValue$foundation_release().getAnnotatedString(), jTextRange));
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M, reason: not valid java name */
        public void mo2556onStartk4lQ0M(long j) {
            e5g layoutResult;
            long jM4489getAdjustedCoordinatesk4lQ0M = tde.m4489getAdjustedCoordinatesk4lQ0M(k3g.this.m2551getHandlePositiontuRUvjQ$foundation_release(true));
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release == null || (layoutResult = state$foundation_release.getLayoutResult()) == null) {
                return;
            }
            long jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release(jM4489getAdjustedCoordinatesk4lQ0M);
            k3g.this.m = jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
            k3g.this.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
            k3g.this.o = kib.b.m2915getZeroF1C5BW0();
            k3g.this.setDraggingHandle(s17.Cursor);
            k3g.this.updateFloatingToolbar(false);
        }

        @Override // defpackage.x1g
        public void onStop() {
            k3g.this.setDraggingHandle(null);
            k3g.this.m2545setCurrentDragPosition_kEHs6E(null);
        }

        @Override // defpackage.x1g
        public void onUp() {
            k3g.this.setDraggingHandle(null);
            k3g.this.m2545setCurrentDragPosition_kEHs6E(null);
        }
    }

    public static final class b implements x1g {
        public final /* synthetic */ boolean b;

        public b(boolean z) {
            this.b = z;
        }

        @Override // defpackage.x1g
        public void onCancel() {
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo2554onDownk4lQ0M(long j) {
            e5g layoutResult;
            k3g.this.setDraggingHandle(this.b ? s17.SelectionStart : s17.SelectionEnd);
            long jM4489getAdjustedCoordinatesk4lQ0M = tde.m4489getAdjustedCoordinatesk4lQ0M(k3g.this.m2551getHandlePositiontuRUvjQ$foundation_release(this.b));
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release == null || (layoutResult = state$foundation_release.getLayoutResult()) == null) {
                return;
            }
            long jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release(jM4489getAdjustedCoordinatesk4lQ0M);
            k3g.this.m = jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
            k3g.this.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(jM1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
            k3g.this.o = kib.b.m2915getZeroF1C5BW0();
            k3g.this.r = -1;
            dr8 state$foundation_release2 = k3g.this.getState$foundation_release();
            if (state$foundation_release2 != null) {
                state$foundation_release2.setInTouchMode(true);
            }
            k3g.this.updateFloatingToolbar(false);
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo2555onDragk4lQ0M(long j) {
            k3g k3gVar = k3g.this;
            k3gVar.o = kib.m2904plusMKHz9U(k3gVar.o, j);
            k3g k3gVar2 = k3g.this;
            k3gVar2.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(kib.m2904plusMKHz9U(k3gVar2.m, k3g.this.o)));
            k3g k3gVar3 = k3g.this;
            v3g value$foundation_release = k3gVar3.getValue$foundation_release();
            kib kibVarM2549getCurrentDragPosition_m7T9E = k3g.this.m2549getCurrentDragPosition_m7T9E();
            t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E);
            k3gVar3.m2546updateSelection8UEBfa8(value$foundation_release, kibVarM2549getCurrentDragPosition_m7T9E.m2909unboximpl(), false, this.b, lde.a.getCharacterWithWordAccelerate(), true);
            k3g.this.updateFloatingToolbar(false);
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo2556onStartk4lQ0M(long j) {
        }

        @Override // defpackage.x1g
        public void onStop() {
            k3g.this.setDraggingHandle(null);
            k3g.this.m2545setCurrentDragPosition_kEHs6E(null);
            k3g.this.updateFloatingToolbar(true);
        }

        @Override // defpackage.x1g
        public void onUp() {
            k3g.this.setDraggingHandle(null);
            k3g.this.m2545setCurrentDragPosition_kEHs6E(null);
            k3g.this.updateFloatingToolbar(true);
        }
    }

    public static final class c implements yja {
        public c() {
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onDrag-3MmeM6k, reason: not valid java name */
        public boolean mo2557onDrag3MmeM6k(long j, @dza lde ldeVar) {
            dr8 state$foundation_release;
            if (!k3g.this.getEnabled() || k3g.this.getValue$foundation_release().getText().length() == 0 || (state$foundation_release = k3g.this.getState$foundation_release()) == null || state$foundation_release.getLayoutResult() == null) {
                return false;
            }
            updateMouseSelection(k3g.this.getValue$foundation_release(), j, false, ldeVar);
            return true;
        }

        @Override // defpackage.yja
        public void onDragDone() {
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtend-k-4lQ0M, reason: not valid java name */
        public boolean mo2558onExtendk4lQ0M(long j) {
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release == null || state$foundation_release.getLayoutResult() == null || !k3g.this.getEnabled()) {
                return false;
            }
            k3g.this.r = -1;
            updateMouseSelection(k3g.this.getValue$foundation_release(), j, false, lde.a.getNone());
            return true;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M, reason: not valid java name */
        public boolean mo2559onExtendDragk4lQ0M(long j) {
            dr8 state$foundation_release;
            if (!k3g.this.getEnabled() || k3g.this.getValue$foundation_release().getText().length() == 0 || (state$foundation_release = k3g.this.getState$foundation_release()) == null || state$foundation_release.getLayoutResult() == null) {
                return false;
            }
            updateMouseSelection(k3g.this.getValue$foundation_release(), j, false, lde.a.getNone());
            return true;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onStart-3MmeM6k, reason: not valid java name */
        public boolean mo2560onStart3MmeM6k(long j, @dza lde ldeVar) {
            dr8 state$foundation_release;
            if (!k3g.this.getEnabled() || k3g.this.getValue$foundation_release().getText().length() == 0 || (state$foundation_release = k3g.this.getState$foundation_release()) == null || state$foundation_release.getLayoutResult() == null) {
                return false;
            }
            l focusRequester = k3g.this.getFocusRequester();
            if (focusRequester != null) {
                focusRequester.requestFocus();
            }
            k3g.this.m = j;
            k3g.this.r = -1;
            k3g.enterSelectionMode$foundation_release$default(k3g.this, false, 1, null);
            updateMouseSelection(k3g.this.getValue$foundation_release(), k3g.this.m, true, ldeVar);
            return true;
        }

        public final void updateMouseSelection(@dza v3g v3gVar, long j, boolean z, @dza lde ldeVar) {
            k3g.this.setHandleState(e6g.m1547getCollapsedimpl(k3g.this.m2546updateSelection8UEBfa8(v3gVar, j, z, false, ldeVar, false)) ? v17.Cursor : v17.Selection);
        }
    }

    public static final class d extends ah8 implements gm6<v3g, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v3g v3gVar) {
            invoke2(v3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v3g v3gVar) {
        }
    }

    public static final class e extends ah8 implements dm6<u1h> {
        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            k3g.copy$foundation_release$default(k3g.this, false, 1, null);
            k3g.this.hideSelectionToolbar$foundation_release();
        }
    }

    public static final class f extends ah8 implements dm6<u1h> {
        public f() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            k3g.this.cut$foundation_release();
            k3g.this.hideSelectionToolbar$foundation_release();
        }
    }

    public static final class g extends ah8 implements dm6<u1h> {
        public g() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            k3g.this.paste$foundation_release();
            k3g.this.hideSelectionToolbar$foundation_release();
        }
    }

    public static final class h extends ah8 implements dm6<u1h> {
        public h() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            k3g.this.selectAll$foundation_release();
        }
    }

    public static final class i implements x1g {
        public i() {
        }

        private final void onEnd() {
            k3g.this.setDraggingHandle(null);
            k3g.this.m2545setCurrentDragPosition_kEHs6E(null);
            k3g.this.updateFloatingToolbar(true);
            k3g.this.n = null;
            boolean zM1547getCollapsedimpl = e6g.m1547getCollapsedimpl(k3g.this.getValue$foundation_release().m4833getSelectiond9O1mEE());
            k3g.this.setHandleState(zM1547getCollapsedimpl ? v17.Cursor : v17.Selection);
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release != null) {
                state$foundation_release.setShowSelectionHandleStart(!zM1547getCollapsedimpl && l3g.isSelectionHandleInVisibleBound(k3g.this, true));
            }
            dr8 state$foundation_release2 = k3g.this.getState$foundation_release();
            if (state$foundation_release2 != null) {
                state$foundation_release2.setShowSelectionHandleEnd(!zM1547getCollapsedimpl && l3g.isSelectionHandleInVisibleBound(k3g.this, false));
            }
            dr8 state$foundation_release3 = k3g.this.getState$foundation_release();
            if (state$foundation_release3 == null) {
                return;
            }
            state$foundation_release3.setShowCursorHandle(zM1547getCollapsedimpl && l3g.isSelectionHandleInVisibleBound(k3g.this, true));
        }

        @Override // defpackage.x1g
        public void onCancel() {
            onEnd();
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo2554onDownk4lQ0M(long j) {
        }

        /* JADX WARN: Code duplicated, block: B:20:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo2555onDragk4lQ0M(long j) {
            e5g layoutResult;
            Integer num;
            int iM1537getOffsetForPosition3MmeM6k;
            long jM2546updateSelection8UEBfa8;
            if (!k3g.this.getEnabled() || k3g.this.getValue$foundation_release().getText().length() == 0) {
                return;
            }
            k3g k3gVar = k3g.this;
            k3gVar.o = kib.m2904plusMKHz9U(k3gVar.o, j);
            dr8 state$foundation_release = k3g.this.getState$foundation_release();
            if (state$foundation_release != null && (layoutResult = state$foundation_release.getLayoutResult()) != null) {
                k3g k3gVar2 = k3g.this;
                k3gVar2.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(kib.m2904plusMKHz9U(k3gVar2.m, k3gVar2.o)));
                if (k3gVar2.n == null) {
                    kib kibVarM2549getCurrentDragPosition_m7T9E = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                    t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E);
                    if (layoutResult.m1538isPositionOnTextk4lQ0M(kibVarM2549getCurrentDragPosition_m7T9E.m2909unboximpl())) {
                        num = k3gVar2.n;
                        if (num != null) {
                            iM1537getOffsetForPosition3MmeM6k = num.intValue();
                        } else {
                            iM1537getOffsetForPosition3MmeM6k = layoutResult.m1537getOffsetForPosition3MmeM6k(k3gVar2.m, false);
                        }
                        kib kibVarM2549getCurrentDragPosition_m7T9E2 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                        t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E2);
                        int iM1537getOffsetForPosition3MmeM6k2 = layoutResult.m1537getOffsetForPosition3MmeM6k(kibVarM2549getCurrentDragPosition_m7T9E2.m2909unboximpl(), false);
                        if (k3gVar2.n != null && iM1537getOffsetForPosition3MmeM6k == iM1537getOffsetForPosition3MmeM6k2) {
                            return;
                        }
                        v3g value$foundation_release = k3gVar2.getValue$foundation_release();
                        kib kibVarM2549getCurrentDragPosition_m7T9E3 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                        t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E3);
                        jM2546updateSelection8UEBfa8 = k3gVar2.m2546updateSelection8UEBfa8(value$foundation_release, kibVarM2549getCurrentDragPosition_m7T9E3.m2909unboximpl(), false, false, lde.a.getWord(), true);
                    } else {
                        int iTransformedToOriginal = k3gVar2.getOffsetMapping$foundation_release().transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, k3gVar2.m, false, 2, null));
                        pib offsetMapping$foundation_release = k3gVar2.getOffsetMapping$foundation_release();
                        kib kibVarM2549getCurrentDragPosition_m7T9E4 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                        t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E4);
                        lde none = iTransformedToOriginal == offsetMapping$foundation_release.transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, kibVarM2549getCurrentDragPosition_m7T9E4.m2909unboximpl(), false, 2, null)) ? lde.a.getNone() : lde.a.getWord();
                        v3g value$foundation_release2 = k3gVar2.getValue$foundation_release();
                        kib kibVarM2549getCurrentDragPosition_m7T9E5 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                        t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E5);
                        jM2546updateSelection8UEBfa8 = k3gVar2.m2546updateSelection8UEBfa8(value$foundation_release2, kibVarM2549getCurrentDragPosition_m7T9E5.m2909unboximpl(), false, false, none, true);
                    }
                } else {
                    num = k3gVar2.n;
                    if (num != null) {
                        iM1537getOffsetForPosition3MmeM6k = num.intValue();
                    } else {
                        iM1537getOffsetForPosition3MmeM6k = layoutResult.m1537getOffsetForPosition3MmeM6k(k3gVar2.m, false);
                    }
                    kib kibVarM2549getCurrentDragPosition_m7T9E6 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                    t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E6);
                    int iM1537getOffsetForPosition3MmeM6k3 = layoutResult.m1537getOffsetForPosition3MmeM6k(kibVarM2549getCurrentDragPosition_m7T9E6.m2909unboximpl(), false);
                    if (k3gVar2.n != null) {
                    }
                    v3g value$foundation_release3 = k3gVar2.getValue$foundation_release();
                    kib kibVarM2549getCurrentDragPosition_m7T9E7 = k3gVar2.m2549getCurrentDragPosition_m7T9E();
                    t08.checkNotNull(kibVarM2549getCurrentDragPosition_m7T9E7);
                    jM2546updateSelection8UEBfa8 = k3gVar2.m2546updateSelection8UEBfa8(value$foundation_release3, kibVarM2549getCurrentDragPosition_m7T9E7.m2909unboximpl(), false, false, lde.a.getWord(), true);
                }
                e6g.m1541boximpl(jM2546updateSelection8UEBfa8);
            }
            k3g.this.updateFloatingToolbar(false);
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo2556onStartk4lQ0M(long j) {
            e5g layoutResult;
            e5g layoutResult2;
            if (k3g.this.getEnabled() && k3g.this.getDraggingHandle() == null) {
                k3g.this.setDraggingHandle(s17.SelectionEnd);
                k3g.this.r = -1;
                k3g.this.hideSelectionToolbar$foundation_release();
                dr8 state$foundation_release = k3g.this.getState$foundation_release();
                if (state$foundation_release == null || (layoutResult2 = state$foundation_release.getLayoutResult()) == null || !layoutResult2.m1538isPositionOnTextk4lQ0M(j)) {
                    dr8 state$foundation_release2 = k3g.this.getState$foundation_release();
                    if (state$foundation_release2 != null && (layoutResult = state$foundation_release2.getLayoutResult()) != null) {
                        k3g k3gVar = k3g.this;
                        int iTransformedToOriginal = k3gVar.getOffsetMapping$foundation_release().transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, j, false, 2, null));
                        v3g v3gVarM2543createTextFieldValueFDrldGo = k3gVar.m2543createTextFieldValueFDrldGo(k3gVar.getValue$foundation_release().getAnnotatedString(), f6g.TextRange(iTransformedToOriginal, iTransformedToOriginal));
                        k3gVar.enterSelectionMode$foundation_release(false);
                        d47 hapticFeedBack = k3gVar.getHapticFeedBack();
                        if (hapticFeedBack != null) {
                            hapticFeedBack.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
                        }
                        k3gVar.getOnValueChange$foundation_release().invoke(v3gVarM2543createTextFieldValueFDrldGo);
                    }
                } else {
                    if (k3g.this.getValue$foundation_release().getText().length() == 0) {
                        return;
                    }
                    k3g.this.enterSelectionMode$foundation_release(false);
                    k3g k3gVar2 = k3g.this;
                    k3g.this.n = Integer.valueOf(e6g.m1553getStartimpl(k3gVar2.m2546updateSelection8UEBfa8(v3g.m4828copy3r_uNRQ$default(k3gVar2.getValue$foundation_release(), (iz) null, e6g.b.m1558getZerod9O1mEE(), (e6g) null, 5, (Object) null), j, true, false, lde.a.getWord(), true)));
                }
                k3g.this.setHandleState(v17.None);
                k3g.this.m = j;
                k3g k3gVar3 = k3g.this;
                k3gVar3.m2545setCurrentDragPosition_kEHs6E(kib.m2888boximpl(k3gVar3.m));
                k3g.this.o = kib.b.m2915getZeroF1C5BW0();
            }
        }

        @Override // defpackage.x1g
        public void onStop() {
            onEnd();
        }

        @Override // defpackage.x1g
        public void onUp() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k3g() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void copy$foundation_release$default(k3g k3gVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        k3gVar.copy$foundation_release(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public final v3g m2543createTextFieldValueFDrldGo(iz izVar, long j) {
        return new v3g(izVar, j, (e6g) null, 4, (oo3) null);
    }

    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation_release$default, reason: not valid java name */
    public static /* synthetic */ void m2544deselect_kEHs6E$foundation_release$default(k3g k3gVar, kib kibVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            kibVar = null;
        }
        k3gVar.m2548deselect_kEHs6E$foundation_release(kibVar);
    }

    public static /* synthetic */ void enterSelectionMode$foundation_release$default(k3g k3gVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        k3gVar.enterSelectionMode$foundation_release(z);
    }

    private final ocd getContentRect() {
        float fM2900getYimpl;
        ri8 layoutCoordinates;
        d5g value;
        ocd cursorRect;
        ri8 layoutCoordinates2;
        d5g value2;
        ocd cursorRect2;
        ri8 layoutCoordinates3;
        ri8 layoutCoordinates4;
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            if (dr8Var.isLayoutResultStale()) {
                dr8Var = null;
            }
            if (dr8Var != null) {
                int iOriginalToTransformed = this.b.originalToTransformed(e6g.m1553getStartimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()));
                int iOriginalToTransformed2 = this.b.originalToTransformed(e6g.m1548getEndimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()));
                dr8 dr8Var2 = this.d;
                long jM2915getZeroF1C5BW0 = (dr8Var2 == null || (layoutCoordinates4 = dr8Var2.getLayoutCoordinates()) == null) ? kib.b.m2915getZeroF1C5BW0() : layoutCoordinates4.mo1629localToRootMKHz9U(m2551getHandlePositiontuRUvjQ$foundation_release(true));
                dr8 dr8Var3 = this.d;
                long jM2915getZeroF1C5BW1 = (dr8Var3 == null || (layoutCoordinates3 = dr8Var3.getLayoutCoordinates()) == null) ? kib.b.m2915getZeroF1C5BW0() : layoutCoordinates3.mo1629localToRootMKHz9U(m2551getHandlePositiontuRUvjQ$foundation_release(false));
                dr8 dr8Var4 = this.d;
                float fM2900getYimpl2 = 0.0f;
                if (dr8Var4 == null || (layoutCoordinates2 = dr8Var4.getLayoutCoordinates()) == null) {
                    fM2900getYimpl = 0.0f;
                } else {
                    e5g layoutResult = dr8Var.getLayoutResult();
                    fM2900getYimpl = kib.m2900getYimpl(layoutCoordinates2.mo1629localToRootMKHz9U(oib.Offset(0.0f, (layoutResult == null || (value2 = layoutResult.getValue()) == null || (cursorRect2 = value2.getCursorRect(iOriginalToTransformed)) == null) ? 0.0f : cursorRect2.getTop())));
                }
                dr8 dr8Var5 = this.d;
                if (dr8Var5 != null && (layoutCoordinates = dr8Var5.getLayoutCoordinates()) != null) {
                    e5g layoutResult2 = dr8Var.getLayoutResult();
                    fM2900getYimpl2 = kib.m2900getYimpl(layoutCoordinates.mo1629localToRootMKHz9U(oib.Offset(0.0f, (layoutResult2 == null || (value = layoutResult2.getValue()) == null || (cursorRect = value.getCursorRect(iOriginalToTransformed2)) == null) ? 0.0f : cursorRect.getTop())));
                }
                return new ocd(Math.min(kib.m2899getXimpl(jM2915getZeroF1C5BW0), kib.m2899getXimpl(jM2915getZeroF1C5BW1)), Math.min(fM2900getYimpl, fM2900getYimpl2), Math.max(kib.m2899getXimpl(jM2915getZeroF1C5BW0), kib.m2899getXimpl(jM2915getZeroF1C5BW1)), Math.max(kib.m2900getYimpl(jM2915getZeroF1C5BW0), kib.m2900getYimpl(jM2915getZeroF1C5BW1)) + (yf4.m5426constructorimpl(25) * dr8Var.getTextDelegate().getDensity().getDensity()));
            }
        }
        return ocd.e.getZero();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public final void m2545setCurrentDragPosition_kEHs6E(kib kibVar) {
        this.q.setValue(kibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingHandle(s17 s17Var) {
        this.p.setValue(s17Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHandleState(v17 v17Var) {
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            if (dr8Var.getHandleState() == v17Var) {
                dr8Var = null;
            }
            if (dr8Var != null) {
                dr8Var.setHandleState(v17Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFloatingToolbar(boolean z) {
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.setShowFloatingToolbar(z);
        }
        if (z) {
            showSelectionToolbar$foundation_release();
        } else {
            hideSelectionToolbar$foundation_release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateSelection-8UEBfa8, reason: not valid java name */
    public final long m2546updateSelection8UEBfa8(v3g v3gVar, long j, boolean z, boolean z2, lde ldeVar, boolean z3) {
        e5g layoutResult;
        d47 d47Var;
        int i2;
        dr8 dr8Var = this.d;
        if (dr8Var == null || (layoutResult = dr8Var.getLayoutResult()) == null) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        long jTextRange = f6g.TextRange(this.b.originalToTransformed(e6g.m1553getStartimpl(v3gVar.m4833getSelectiond9O1mEE())), this.b.originalToTransformed(e6g.m1548getEndimpl(v3gVar.m4833getSelectiond9O1mEE())));
        boolean z4 = false;
        int iM1537getOffsetForPosition3MmeM6k = layoutResult.m1537getOffsetForPosition3MmeM6k(j, false);
        int iM1553getStartimpl = (z2 || z) ? iM1537getOffsetForPosition3MmeM6k : e6g.m1553getStartimpl(jTextRange);
        int iM1548getEndimpl = (!z2 || z) ? iM1537getOffsetForPosition3MmeM6k : e6g.m1548getEndimpl(jTextRange);
        ude udeVar = this.t;
        int i3 = -1;
        if (!z && udeVar != null && (i2 = this.r) != -1) {
            i3 = i2;
        }
        ude udeVarM5031getTextFieldSelectionLayoutRcvTLA = wde.m5031getTextFieldSelectionLayoutRcvTLA(layoutResult.getValue(), iM1553getStartimpl, iM1548getEndimpl, i3, jTextRange, z, z2);
        if (!udeVarM5031getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(udeVar)) {
            return v3gVar.m4833getSelectiond9O1mEE();
        }
        this.t = udeVarM5031getTextFieldSelectionLayoutRcvTLA;
        this.r = iM1537getOffsetForPosition3MmeM6k;
        fde fdeVarAdjust = ldeVar.adjust(udeVarM5031getTextFieldSelectionLayoutRcvTLA);
        long jTextRange2 = f6g.TextRange(this.b.transformedToOriginal(fdeVarAdjust.getStart().getOffset()), this.b.transformedToOriginal(fdeVarAdjust.getEnd().getOffset()));
        if (e6g.m1546equalsimpl0(jTextRange2, v3gVar.m4833getSelectiond9O1mEE())) {
            return v3gVar.m4833getSelectiond9O1mEE();
        }
        boolean z5 = e6g.m1552getReversedimpl(jTextRange2) != e6g.m1552getReversedimpl(v3gVar.m4833getSelectiond9O1mEE()) && e6g.m1546equalsimpl0(f6g.TextRange(e6g.m1548getEndimpl(jTextRange2), e6g.m1553getStartimpl(jTextRange2)), v3gVar.m4833getSelectiond9O1mEE());
        boolean z6 = e6g.m1547getCollapsedimpl(jTextRange2) && e6g.m1547getCollapsedimpl(v3gVar.m4833getSelectiond9O1mEE());
        if (z3 && v3gVar.getText().length() > 0 && !z5 && !z6 && (d47Var = this.i) != null) {
            d47Var.mo1222performHapticFeedbackCdsT49E(f47.b.m1765getTextHandleMove5zf0vsI());
        }
        this.c.invoke(m2543createTextFieldValueFDrldGo(v3gVar.getAnnotatedString(), jTextRange2));
        if (!z3) {
            updateFloatingToolbar(!e6g.m1547getCollapsedimpl(jTextRange2));
        }
        dr8 dr8Var2 = this.d;
        if (dr8Var2 != null) {
            dr8Var2.setInTouchMode(z3);
        }
        dr8 dr8Var3 = this.d;
        if (dr8Var3 != null) {
            dr8Var3.setShowSelectionHandleStart(!e6g.m1547getCollapsedimpl(jTextRange2) && l3g.isSelectionHandleInVisibleBound(this, true));
        }
        dr8 dr8Var4 = this.d;
        if (dr8Var4 != null) {
            dr8Var4.setShowSelectionHandleEnd(!e6g.m1547getCollapsedimpl(jTextRange2) && l3g.isSelectionHandleInVisibleBound(this, false));
        }
        dr8 dr8Var5 = this.d;
        if (dr8Var5 != null) {
            if (e6g.m1547getCollapsedimpl(jTextRange2) && l3g.isSelectionHandleInVisibleBound(this, true)) {
                z4 = true;
            }
            dr8Var5.setShowCursorHandle(z4);
        }
        return jTextRange2;
    }

    public final void clearPreviewHighlight$foundation_release() {
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.m1481setDeletionPreviewHighlightRange5zctL8(e6g.b.m1558getZerod9O1mEE());
        }
        dr8 dr8Var2 = this.d;
        if (dr8Var2 == null) {
            return;
        }
        dr8Var2.m1484setSelectionPreviewHighlightRange5zctL8(e6g.b.m1558getZerod9O1mEE());
    }

    /* JADX INFO: renamed from: contextMenuOpenAdjustment-k-4lQ0M, reason: not valid java name */
    public final void m2547contextMenuOpenAdjustmentk4lQ0M(long j) {
        e5g layoutResult;
        dr8 dr8Var = this.d;
        if (dr8Var == null || (layoutResult = dr8Var.getLayoutResult()) == null) {
            return;
        }
        if (e6g.m1544containsimpl(getValue$foundation_release().m4833getSelectiond9O1mEE(), e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, j, false, 2, null))) {
            return;
        }
        this.r = -1;
        m2546updateSelection8UEBfa8(getValue$foundation_release(), j, true, false, lde.a.getWord(), false);
    }

    public final void copy$foundation_release(boolean z) {
        if (e6g.m1547getCollapsedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE())) {
            return;
        }
        p22 p22Var = this.g;
        if (p22Var != null) {
            p22Var.setText(w3g.getSelectedText(getValue$foundation_release()));
        }
        if (z) {
            int iM1550getMaximpl = e6g.m1550getMaximpl(getValue$foundation_release().m4833getSelectiond9O1mEE());
            this.c.invoke(m2543createTextFieldValueFDrldGo(getValue$foundation_release().getAnnotatedString(), f6g.TextRange(iM1550getMaximpl, iM1550getMaximpl)));
            setHandleState(v17.None);
        }
    }

    @dza
    public final x1g cursorDragObserver$foundation_release() {
        return new a();
    }

    public final void cut$foundation_release() {
        if (e6g.m1547getCollapsedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE())) {
            return;
        }
        p22 p22Var = this.g;
        if (p22Var != null) {
            p22Var.setText(w3g.getSelectedText(getValue$foundation_release()));
        }
        iz izVarPlus = w3g.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()).plus(w3g.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()));
        int iM1551getMinimpl = e6g.m1551getMinimpl(getValue$foundation_release().m4833getSelectiond9O1mEE());
        this.c.invoke(m2543createTextFieldValueFDrldGo(izVarPlus, f6g.TextRange(iM1551getMinimpl, iM1551getMinimpl)));
        setHandleState(v17.None);
        b1h b1hVar = this.a;
        if (b1hVar != null) {
            b1hVar.forceNextSnapshot();
        }
    }

    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation_release, reason: not valid java name */
    public final void m2548deselect_kEHs6E$foundation_release(@k1b kib kibVar) {
        if (!e6g.m1547getCollapsedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE())) {
            dr8 dr8Var = this.d;
            e5g layoutResult = dr8Var != null ? dr8Var.getLayoutResult() : null;
            this.c.invoke(v3g.m4828copy3r_uNRQ$default(getValue$foundation_release(), (iz) null, f6g.TextRange((kibVar == null || layoutResult == null) ? e6g.m1550getMaximpl(getValue$foundation_release().m4833getSelectiond9O1mEE()) : this.b.transformedToOriginal(e5g.m1536getOffsetForPosition3MmeM6k$default(layoutResult, kibVar.m2909unboximpl(), false, 2, null))), (e6g) null, 5, (Object) null));
        }
        setHandleState((kibVar == null || getValue$foundation_release().getText().length() <= 0) ? v17.None : v17.Cursor);
        updateFloatingToolbar(false);
    }

    public final void enterSelectionMode$foundation_release(boolean z) {
        l lVar;
        dr8 dr8Var = this.d;
        if (dr8Var != null && !dr8Var.getHasFocus() && (lVar = this.j) != null) {
            lVar.requestFocus();
        }
        this.s = getValue$foundation_release();
        updateFloatingToolbar(z);
        setHandleState(v17.Selection);
    }

    public final void exitSelectionMode$foundation_release() {
        updateFloatingToolbar(false);
        setHandleState(v17.None);
    }

    @k1b
    public final p22 getClipboardManager$foundation_release() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final kib m2549getCurrentDragPosition_m7T9E() {
        return (kib) this.q.getValue();
    }

    /* JADX INFO: renamed from: getCursorPosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m2550getCursorPositiontuRUvjQ$foundation_release(@dza cz3 cz3Var) {
        int iOriginalToTransformed = this.b.originalToTransformed(e6g.m1553getStartimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()));
        dr8 dr8Var = this.d;
        e5g layoutResult = dr8Var != null ? dr8Var.getLayoutResult() : null;
        t08.checkNotNull(layoutResult);
        d5g value = layoutResult.getValue();
        ocd cursorRect = value.getCursorRect(y6d.coerceIn(iOriginalToTransformed, 0, value.getLayoutInput().getText().length()));
        return oib.Offset(cursorRect.getLeft() + (cz3Var.mo648toPx0680j_4(j2g.getDefaultCursorThickness()) / 2), cursorRect.getBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final s17 getDraggingHandle() {
        return (s17) this.p.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEditable() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEnabled() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    @k1b
    public final l getFocusRequester() {
        return this.j;
    }

    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m2551getHandlePositiontuRUvjQ$foundation_release(boolean z) {
        e5g layoutResult;
        d5g value;
        dr8 dr8Var = this.d;
        if (dr8Var == null || (layoutResult = dr8Var.getLayoutResult()) == null || (value = layoutResult.getValue()) == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        iz transformedText$foundation_release = getTransformedText$foundation_release();
        if (transformedText$foundation_release == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        if (!t08.areEqual(transformedText$foundation_release.getText(), value.getLayoutInput().getText().getText())) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        long jM4833getSelectiond9O1mEE = getValue$foundation_release().m4833getSelectiond9O1mEE();
        return o6g.getSelectionHandleCoordinates(value, this.b.originalToTransformed(z ? e6g.m1553getStartimpl(jM4833getSelectiond9O1mEE) : e6g.m1548getEndimpl(jM4833getSelectiond9O1mEE)), z, e6g.m1552getReversedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()));
    }

    @k1b
    public final d47 getHapticFeedBack() {
        return this.i;
    }

    @dza
    public final yja getMouseSelectionObserver$foundation_release() {
        return this.v;
    }

    @dza
    public final pib getOffsetMapping$foundation_release() {
        return this.b;
    }

    @dza
    public final gm6<v3g, u1h> getOnValueChange$foundation_release() {
        return this.c;
    }

    @k1b
    public final dr8 getState$foundation_release() {
        return this.d;
    }

    @k1b
    public final u6g getTextToolbar() {
        return this.h;
    }

    @dza
    public final x1g getTouchSelectionObserver$foundation_release() {
        return this.u;
    }

    @k1b
    public final iz getTransformedText$foundation_release() {
        q1g textDelegate;
        dr8 dr8Var = this.d;
        if (dr8Var == null || (textDelegate = dr8Var.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    @k1b
    public final b1h getUndoManager() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final v3g getValue$foundation_release() {
        return (v3g) this.e.getValue();
    }

    @dza
    public final rkh getVisualTransformation$foundation_release() {
        return this.f;
    }

    @dza
    public final x1g handleDragObserver$foundation_release(boolean z) {
        return new b(z);
    }

    public final void hideSelectionToolbar$foundation_release() {
        u6g u6gVar;
        u6g u6gVar2 = this.h;
        if ((u6gVar2 != null ? u6gVar2.getStatus() : null) != x6g.Shown || (u6gVar = this.h) == null) {
            return;
        }
        u6gVar.hide();
    }

    public final boolean isTextChanged$foundation_release() {
        return !t08.areEqual(this.s.getText(), getValue$foundation_release().getText());
    }

    public final void paste$foundation_release() {
        iz text;
        p22 p22Var = this.g;
        if (p22Var == null || (text = p22Var.getText()) == null) {
            return;
        }
        iz izVarPlus = w3g.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()).plus(text).plus(w3g.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().getText().length()));
        int iM1551getMinimpl = e6g.m1551getMinimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()) + text.length();
        this.c.invoke(m2543createTextFieldValueFDrldGo(izVarPlus, f6g.TextRange(iM1551getMinimpl, iM1551getMinimpl)));
        setHandleState(v17.None);
        b1h b1hVar = this.a;
        if (b1hVar != null) {
            b1hVar.forceNextSnapshot();
        }
    }

    public final void selectAll$foundation_release() {
        v3g v3gVarM2543createTextFieldValueFDrldGo = m2543createTextFieldValueFDrldGo(getValue$foundation_release().getAnnotatedString(), f6g.TextRange(0, getValue$foundation_release().getText().length()));
        this.c.invoke(v3gVarM2543createTextFieldValueFDrldGo);
        this.s = v3g.m4828copy3r_uNRQ$default(this.s, (iz) null, v3gVarM2543createTextFieldValueFDrldGo.m4833getSelectiond9O1mEE(), (e6g) null, 5, (Object) null);
        enterSelectionMode$foundation_release(true);
    }

    public final void setClipboardManager$foundation_release(@k1b p22 p22Var) {
        this.g = p22Var;
    }

    /* JADX INFO: renamed from: setDeletionPreviewHighlight-5zc-tL8$foundation_release, reason: not valid java name */
    public final void m2552setDeletionPreviewHighlight5zctL8$foundation_release(long j) {
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.m1481setDeletionPreviewHighlightRange5zctL8(j);
        }
        dr8 dr8Var2 = this.d;
        if (dr8Var2 != null) {
            dr8Var2.m1484setSelectionPreviewHighlightRange5zctL8(e6g.b.m1558getZerod9O1mEE());
        }
        if (e6g.m1547getCollapsedimpl(j)) {
            return;
        }
        exitSelectionMode$foundation_release();
    }

    public final void setEditable(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void setEnabled(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void setFocusRequester(@k1b l lVar) {
        this.j = lVar;
    }

    public final void setHapticFeedBack(@k1b d47 d47Var) {
        this.i = d47Var;
    }

    public final void setOffsetMapping$foundation_release(@dza pib pibVar) {
        this.b = pibVar;
    }

    public final void setOnValueChange$foundation_release(@dza gm6<? super v3g, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX INFO: renamed from: setSelectionPreviewHighlight-5zc-tL8$foundation_release, reason: not valid java name */
    public final void m2553setSelectionPreviewHighlight5zctL8$foundation_release(long j) {
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.m1484setSelectionPreviewHighlightRange5zctL8(j);
        }
        dr8 dr8Var2 = this.d;
        if (dr8Var2 != null) {
            dr8Var2.m1481setDeletionPreviewHighlightRange5zctL8(e6g.b.m1558getZerod9O1mEE());
        }
        if (e6g.m1547getCollapsedimpl(j)) {
            return;
        }
        exitSelectionMode$foundation_release();
    }

    public final void setState$foundation_release(@k1b dr8 dr8Var) {
        this.d = dr8Var;
    }

    public final void setTextToolbar(@k1b u6g u6gVar) {
        this.h = u6gVar;
    }

    public final void setValue$foundation_release(@dza v3g v3gVar) {
        this.e.setValue(v3gVar);
    }

    public final void setVisualTransformation$foundation_release(@dza rkh rkhVar) {
        this.f = rkhVar;
    }

    public final void showSelectionToolbar$foundation_release() {
        p22 p22Var;
        if (getEnabled()) {
            dr8 dr8Var = this.d;
            if (dr8Var == null || dr8Var.isInTouchMode()) {
                boolean z = this.f instanceof u1c;
                e eVar = (e6g.m1547getCollapsedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()) || z) ? null : new e();
                f fVar = (e6g.m1547getCollapsedimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()) || !getEditable() || z) ? null : new f();
                g gVar = (getEditable() && (p22Var = this.g) != null && p22Var.hasText()) ? new g() : null;
                h hVar = e6g.m1549getLengthimpl(getValue$foundation_release().m4833getSelectiond9O1mEE()) != getValue$foundation_release().getText().length() ? new h() : null;
                u6g u6gVar = this.h;
                if (u6gVar != null) {
                    u6gVar.showMenu(getContentRect(), eVar, gVar, fVar, hVar);
                }
            }
        }
    }

    public k3g(@k1b b1h b1hVar) {
        this.a = b1hVar;
        this.b = cah.getValidatingEmptyOffsetMappingIdentity();
        this.c = d.a;
        int i2 = 7;
        oo3 oo3Var = null;
        e6g e6gVar = null;
        this.e = o7f.mutableStateOf$default(new v3g((String) null, 0L, e6gVar, i2, oo3Var), null, 2, null);
        this.f = rkh.a.getNone();
        Boolean bool = Boolean.TRUE;
        this.k = o7f.mutableStateOf$default(bool, null, 2, null);
        this.l = o7f.mutableStateOf$default(bool, null, 2, null);
        kib.a aVar = kib.b;
        this.m = aVar.m2915getZeroF1C5BW0();
        this.o = aVar.m2915getZeroF1C5BW0();
        this.p = o7f.mutableStateOf$default(null, null, 2, null);
        this.q = o7f.mutableStateOf$default(null, null, 2, null);
        this.r = -1;
        this.s = new v3g((String) null, 0L, e6gVar, i2, oo3Var);
        this.u = new i();
        this.v = new c();
    }

    public /* synthetic */ k3g(b1h b1hVar, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? null : b1hVar);
    }
}
