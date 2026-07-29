package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMeasureAndLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 5 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 6 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,746:1\n487#1:774\n488#1:780\n490#1,12:782\n503#1,6:801\n487#1:807\n488#1:813\n490#1,19:815\n487#1:853\n488#1:859\n490#1:861\n491#1:867\n493#1:869\n494#1:875\n497#1,12:877\n1208#2:747\n1187#2,2:748\n1208#2:750\n1187#2,2:751\n96#3,7:753\n96#3,7:760\n42#3,7:767\n96#3,5:775\n102#3:781\n96#3,5:808\n102#3:814\n96#3,7:846\n96#3,5:854\n102#3:860\n96#3,5:862\n102#3:868\n96#3,5:870\n102#3:876\n96#3,7:901\n96#3,7:908\n96#3,7:915\n42#3,7:946\n96#3,7:953\n178#4,2:794\n180#4,4:797\n102#5:796\n203#6:834\n203#6:889\n203#6:960\n460#7,11:835\n460#7,11:890\n728#7,2:922\n460#7,11:924\n460#7,11:935\n460#7,11:961\n*S KotlinDebug\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n*L\n387#1:774\n387#1:780\n387#1:782,12\n387#1:801,6\n408#1:807\n408#1:813\n408#1:815,19\n447#1:853\n447#1:859\n447#1:861\n447#1:867\n447#1:869\n447#1:875\n447#1:877,12\n75#1:747\n75#1:748,2\n96#1:750\n96#1:751,2\n83#1:753,7\n105#1:760,7\n139#1:767,7\n387#1:775,5\n387#1:781\n408#1:808,5\n408#1:814\n446#1:846,7\n447#1:854,5\n447#1:860\n447#1:862,5\n447#1:868\n447#1:870,5\n447#1:876\n487#1:901,7\n490#1:908,7\n493#1:915,7\n640#1:946,7\n645#1:953,7\n389#1:794,2\n389#1:797,4\n389#1:796\n426#1:834\n475#1:889\n665#1:960\n426#1:835,11\n475#1:890,11\n511#1:922,2\n515#1:924,11\n591#1:935,11\n665#1:961,11\n*E\n"})
public final class gy9 {
    public static final int k = 8;

    @dza
    public final qj8 a;

    @dza
    public final wz3 b;
    public boolean c;
    public boolean d;

    @dza
    public final hnb e;

    @dza
    public final pqa<gtb.b> f;
    public long g;

    @dza
    public final pqa<a> h;

    @k1b
    public ku2 i;

    @k1b
    public final bk8 j;

    @ddf(parameters = 0)
    public static final class a {
        public static final int d = 8;

        @dza
        public final qj8 a;
        public final boolean b;
        public final boolean c;

        public a(@dza qj8 qj8Var, boolean z, boolean z2) {
            this.a = qj8Var;
            this.b = z;
            this.c = z2;
        }

        @dza
        public final qj8 getNode() {
            return this.a;
        }

        public final boolean isForced() {
            return this.c;
        }

        public final boolean isLookahead() {
            return this.b;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qj8.e.values().length];
            try {
                iArr[qj8.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qj8.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qj8.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[qj8.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[qj8.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public gy9(@dza qj8 qj8Var) {
        this.a = qj8Var;
        gtb.a aVar = gtb.P;
        wz3 wz3Var = new wz3(aVar.getEnableExtraAssertions());
        this.b = wz3Var;
        this.e = new hnb();
        this.f = new pqa<>(new gtb.b[16], 0);
        this.g = 1L;
        pqa<a> pqaVar = new pqa<>(new a[16], 0);
        this.h = pqaVar;
        this.j = aVar.getEnableExtraAssertions() ? new bk8(qj8Var, wz3Var, pqaVar.asMutableList()) : null;
    }

    public static /* synthetic */ boolean a(gy9 gy9Var, qj8 qj8Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return gy9Var.remeasureAndRelayoutIfNeeded(qj8Var, z, z2);
    }

    private final void callOnLayoutCompletedListeners() {
        pqa<gtb.b> pqaVar = this.f;
        int size = pqaVar.getSize();
        if (size > 0) {
            gtb.b[] content = pqaVar.getContent();
            int i = 0;
            do {
                content[i].onLayoutComplete();
                i++;
            } while (i < size);
        }
        this.f.clear();
    }

    public static /* synthetic */ void dispatchOnPositionedCallbacks$default(gy9 gy9Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        gy9Var.dispatchOnPositionedCallbacks(z);
    }

    /* JADX INFO: renamed from: doLookaheadRemeasure-sdFAvZA, reason: not valid java name */
    private final boolean m2112doLookaheadRemeasuresdFAvZA(qj8 qj8Var, ku2 ku2Var) {
        if (qj8Var.getLookaheadRoot$ui_release() == null) {
            return false;
        }
        boolean zM3986lookaheadRemeasure_Sx5XlM$ui_release = ku2Var != null ? qj8Var.m3986lookaheadRemeasure_Sx5XlM$ui_release(ku2Var) : qj8.m3982lookaheadRemeasure_Sx5XlM$ui_release$default(qj8Var, null, 1, null);
        qj8 parent$ui_release = qj8Var.getParent$ui_release();
        if (zM3986lookaheadRemeasure_Sx5XlM$ui_release && parent$ui_release != null) {
            if (parent$ui_release.getLookaheadRoot$ui_release() == null) {
                qj8.requestRemeasure$ui_release$default(parent$ui_release, false, false, false, 3, null);
            } else if (qj8Var.getMeasuredByParentInLookahead$ui_release() == qj8.g.InMeasureBlock) {
                qj8.requestLookaheadRemeasure$ui_release$default(parent$ui_release, false, false, false, 3, null);
            } else if (qj8Var.getMeasuredByParentInLookahead$ui_release() == qj8.g.InLayoutBlock) {
                qj8.requestLookaheadRelayout$ui_release$default(parent$ui_release, false, 1, null);
            }
        }
        return zM3986lookaheadRemeasure_Sx5XlM$ui_release;
    }

    /* JADX INFO: renamed from: doRemeasure-sdFAvZA, reason: not valid java name */
    private final boolean m2113doRemeasuresdFAvZA(qj8 qj8Var, ku2 ku2Var) {
        boolean zM3987remeasure_Sx5XlM$ui_release = ku2Var != null ? qj8Var.m3987remeasure_Sx5XlM$ui_release(ku2Var) : qj8.m3983remeasure_Sx5XlM$ui_release$default(qj8Var, null, 1, null);
        qj8 parent$ui_release = qj8Var.getParent$ui_release();
        if (zM3987remeasure_Sx5XlM$ui_release && parent$ui_release != null) {
            if (qj8Var.getMeasuredByParent$ui_release() == qj8.g.InMeasureBlock) {
                qj8.requestRemeasure$ui_release$default(parent$ui_release, false, false, false, 3, null);
            } else if (qj8Var.getMeasuredByParent$ui_release() == qj8.g.InLayoutBlock) {
                qj8.requestRelayout$ui_release$default(parent$ui_release, false, 1, null);
            }
        }
        return zM3987remeasure_Sx5XlM$ui_release;
    }

    private final void drainPostponedMeasureRequests() {
        if (this.h.isNotEmpty()) {
            pqa<a> pqaVar = this.h;
            int size = pqaVar.getSize();
            if (size > 0) {
                a[] content = pqaVar.getContent();
                int i = 0;
                do {
                    a aVar = content[i];
                    if (aVar.getNode().isAttached()) {
                        if (aVar.isLookahead()) {
                            qj8.requestLookaheadRemeasure$ui_release$default(aVar.getNode(), aVar.isForced(), false, false, 2, null);
                        } else {
                            qj8.requestRemeasure$ui_release$default(aVar.getNode(), aVar.isForced(), false, false, 2, null);
                        }
                    }
                    i++;
                } while (i < size);
            }
            this.h.clear();
        }
    }

    private final void ensureSubtreeLookaheadReplaced(qj8 qj8Var) {
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                qj8 qj8Var2 = content[i];
                if (t08.areEqual(qj8Var2.isPlacedInLookahead(), Boolean.TRUE) && !qj8Var2.isDeactivated()) {
                    if (this.b.contains(qj8Var2, true)) {
                        qj8Var2.lookaheadReplace$ui_release();
                    }
                    ensureSubtreeLookaheadReplaced(qj8Var2);
                }
                i++;
            } while (i < size);
        }
    }

    private final void forceMeasureTheSubtreeInternal(qj8 qj8Var, boolean z) {
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                qj8 qj8Var2 = content[i];
                if ((!z && getMeasureAffectsParent(qj8Var2)) || (z && getMeasureAffectsParentLookahead(qj8Var2))) {
                    if (wj8.isOutMostLookaheadRoot(qj8Var2) && !z) {
                        if (qj8Var2.getLookaheadMeasurePending$ui_release() && this.b.contains(qj8Var2, true)) {
                            remeasureAndRelayoutIfNeeded(qj8Var2, true, false);
                        } else {
                            forceMeasureTheSubtree(qj8Var2, true);
                        }
                    }
                    onlyRemeasureIfScheduled(qj8Var2, z);
                    if (!measurePending(qj8Var2, z)) {
                        forceMeasureTheSubtreeInternal(qj8Var2, z);
                    }
                }
                i++;
            } while (i < size);
        }
        onlyRemeasureIfScheduled(qj8Var, z);
    }

    private final boolean getCanAffectParent(qj8 qj8Var) {
        return qj8Var.getMeasurePending$ui_release() && getMeasureAffectsParent(qj8Var);
    }

    private final boolean getCanAffectParentInLookahead(qj8 qj8Var) {
        return qj8Var.getLookaheadMeasurePending$ui_release() && getMeasureAffectsParentLookahead(qj8Var);
    }

    private final boolean getMeasureAffectsParent(qj8 qj8Var) {
        return qj8Var.getMeasuredByParent$ui_release() == qj8.g.InMeasureBlock || qj8Var.getLayoutDelegate$ui_release().getAlignmentLinesOwner$ui_release().getAlignmentLines().getRequired$ui_release();
    }

    private final boolean getMeasureAffectsParentLookahead(qj8 qj8Var) {
        tm alignmentLines;
        if (qj8Var.getMeasuredByParentInLookahead$ui_release() == qj8.g.InMeasureBlock) {
            return true;
        }
        um lookaheadAlignmentLinesOwner$ui_release = qj8Var.getLayoutDelegate$ui_release().getLookaheadAlignmentLinesOwner$ui_release();
        return (lookaheadAlignmentLinesOwner$ui_release == null || (alignmentLines = lookaheadAlignmentLinesOwner$ui_release.getAlignmentLines()) == null || !alignmentLines.getRequired$ui_release()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean measureAndLayout$default(gy9 gy9Var, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        return gy9Var.measureAndLayout(dm6Var);
    }

    private final boolean measurePending(qj8 qj8Var, boolean z) {
        return z ? qj8Var.getLookaheadMeasurePending$ui_release() : qj8Var.getMeasurePending$ui_release();
    }

    private final void onlyRemeasureIfScheduled(qj8 qj8Var, boolean z) {
        if (measurePending(qj8Var, z) && this.b.contains(qj8Var, z)) {
            remeasureAndRelayoutIfNeeded(qj8Var, z, false);
        }
    }

    private final void performMeasureAndLayout(boolean z, dm6<u1h> dm6Var) {
        if (!this.a.isAttached()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!this.a.isPlaced()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if (this.i != null) {
            this.c = true;
            this.d = z;
            try {
                dm6Var.invoke();
                wp7.finallyStart(1);
                this.c = false;
                this.d = false;
                wp7.finallyEnd(1);
                bk8 bk8Var = this.j;
                if (bk8Var != null) {
                    bk8Var.assertConsistent();
                }
            } catch (Throwable th) {
                wp7.finallyStart(1);
                this.c = false;
                this.d = false;
                wp7.finallyEnd(1);
                throw th;
            }
        }
    }

    private final boolean remeasureAndRelayoutIfNeeded(qj8 qj8Var, boolean z, boolean z2) {
        ku2 ku2Var;
        qj8 parent$ui_release;
        boolean zM2112doLookaheadRemeasuresdFAvZA = false;
        if (qj8Var.isDeactivated()) {
            return false;
        }
        if (qj8Var.isPlaced() || qj8Var.isPlacedByParent() || getCanAffectParent(qj8Var) || t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE) || getCanAffectParentInLookahead(qj8Var) || qj8Var.getAlignmentLinesRequired$ui_release()) {
            if (qj8Var == this.a) {
                ku2Var = this.i;
                t08.checkNotNull(ku2Var);
            } else {
                ku2Var = null;
            }
            if (z) {
                zM2112doLookaheadRemeasuresdFAvZA = qj8Var.getLookaheadMeasurePending$ui_release() ? m2112doLookaheadRemeasuresdFAvZA(qj8Var, ku2Var) : false;
                if (z2 && ((zM2112doLookaheadRemeasuresdFAvZA || qj8Var.getLookaheadLayoutPending$ui_release()) && t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE))) {
                    qj8Var.lookaheadReplace$ui_release();
                }
            } else {
                boolean zM2113doRemeasuresdFAvZA = qj8Var.getMeasurePending$ui_release() ? m2113doRemeasuresdFAvZA(qj8Var, ku2Var) : false;
                if (z2 && qj8Var.getLayoutPending$ui_release() && (qj8Var == this.a || ((parent$ui_release = qj8Var.getParent$ui_release()) != null && parent$ui_release.isPlaced() && qj8Var.isPlacedByParent()))) {
                    if (qj8Var == this.a) {
                        qj8Var.place$ui_release(0, 0);
                    } else {
                        qj8Var.replace$ui_release();
                    }
                    this.e.onNodePositioned(qj8Var);
                    bk8 bk8Var = this.j;
                    if (bk8Var != null) {
                        bk8Var.assertConsistent();
                    }
                }
                zM2112doLookaheadRemeasuresdFAvZA = zM2113doRemeasuresdFAvZA;
            }
            drainPostponedMeasureRequests();
        }
        return zM2112doLookaheadRemeasuresdFAvZA;
    }

    private final void remeasureLookaheadRootsInSubtree(qj8 qj8Var) {
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                qj8 qj8Var2 = content[i];
                if (getMeasureAffectsParent(qj8Var2)) {
                    if (wj8.isOutMostLookaheadRoot(qj8Var2)) {
                        remeasureOnly(qj8Var2, true);
                    } else {
                        remeasureLookaheadRootsInSubtree(qj8Var2);
                    }
                }
                i++;
            } while (i < size);
        }
    }

    private final void remeasureOnly(qj8 qj8Var, boolean z) {
        ku2 ku2Var;
        if (qj8Var.isDeactivated()) {
            return;
        }
        if (qj8Var == this.a) {
            ku2Var = this.i;
            t08.checkNotNull(ku2Var);
        } else {
            ku2Var = null;
        }
        if (z) {
            m2112doLookaheadRemeasuresdFAvZA(qj8Var, ku2Var);
        } else {
            m2113doRemeasuresdFAvZA(qj8Var, ku2Var);
        }
    }

    public static /* synthetic */ boolean requestLookaheadRelayout$default(gy9 gy9Var, qj8 qj8Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return gy9Var.requestLookaheadRelayout(qj8Var, z);
    }

    public static /* synthetic */ boolean requestLookaheadRemeasure$default(gy9 gy9Var, qj8 qj8Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return gy9Var.requestLookaheadRemeasure(qj8Var, z);
    }

    public static /* synthetic */ boolean requestRelayout$default(gy9 gy9Var, qj8 qj8Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return gy9Var.requestRelayout(qj8Var, z);
    }

    public static /* synthetic */ boolean requestRemeasure$default(gy9 gy9Var, qj8 qj8Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return gy9Var.requestRemeasure(qj8Var, z);
    }

    public final void dispatchOnPositionedCallbacks(boolean z) {
        if (z) {
            this.e.onRootNodePositioned(this.a);
        }
        this.e.dispatch();
    }

    public final void forceMeasureTheSubtree(@dza qj8 qj8Var, boolean z) {
        if (this.b.isEmpty(z)) {
            return;
        }
        if (!this.c) {
            op7.throwIllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (measurePending(qj8Var, z)) {
            op7.throwIllegalArgumentException("node not yet measured");
        }
        forceMeasureTheSubtreeInternal(qj8Var, z);
    }

    public final boolean getHasPendingMeasureOrLayout() {
        return this.b.isNotEmpty();
    }

    public final boolean getHasPendingOnPositionedCallbacks() {
        return this.e.isNotEmpty();
    }

    public final long getMeasureIteration() {
        if (!this.c) {
            op7.throwIllegalArgumentException("measureIteration should be only used during the measure/layout pass");
        }
        return this.g;
    }

    public final boolean measureAndLayout(@k1b dm6<u1h> dm6Var) {
        boolean z;
        if (!this.a.isAttached()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!this.a.isPlaced()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        boolean z2 = false;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                if (this.b.isNotEmpty()) {
                    wz3 wz3Var = this.b;
                    z = false;
                    while (wz3Var.isNotEmpty()) {
                        boolean zIsEmpty = wz3Var.a.isEmpty();
                        boolean z3 = !zIsEmpty;
                        qj8 qj8VarPop = (!zIsEmpty ? wz3Var.a : wz3Var.b).pop();
                        boolean zA = a(this, qj8VarPop, z3, false, 4, null);
                        if (qj8VarPop == this.a && zA) {
                            z = true;
                        }
                    }
                    if (dm6Var != null) {
                        dm6Var.invoke();
                    }
                } else {
                    z = false;
                }
                this.c = false;
                this.d = false;
                bk8 bk8Var = this.j;
                if (bk8Var != null) {
                    bk8Var.assertConsistent();
                }
                z2 = z;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        }
        callOnLayoutCompletedListeners();
        return z2;
    }

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m2114measureAndLayout0kLqBqw(@dza qj8 qj8Var, long j) {
        if (qj8Var.isDeactivated()) {
            return;
        }
        if (t08.areEqual(qj8Var, this.a)) {
            op7.throwIllegalArgumentException("measureAndLayout called on root");
        }
        if (!this.a.isAttached()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!this.a.isPlaced()) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.c) {
            op7.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if (this.i != null) {
            this.c = true;
            this.d = false;
            try {
                this.b.remove(qj8Var);
                if (m2112doLookaheadRemeasuresdFAvZA(qj8Var, ku2.m2950boximpl(j)) || qj8Var.getLookaheadLayoutPending$ui_release()) {
                    if (t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE)) {
                        qj8Var.lookaheadReplace$ui_release();
                    }
                }
                ensureSubtreeLookaheadReplaced(qj8Var);
                m2113doRemeasuresdFAvZA(qj8Var, ku2.m2950boximpl(j));
                if (qj8Var.getLayoutPending$ui_release() && qj8Var.isPlaced()) {
                    qj8Var.replace$ui_release();
                    this.e.onNodePositioned(qj8Var);
                }
                drainPostponedMeasureRequests();
                this.c = false;
                this.d = false;
                bk8 bk8Var = this.j;
                if (bk8Var != null) {
                    bk8Var.assertConsistent();
                }
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        }
        callOnLayoutCompletedListeners();
    }

    public final void measureOnly() {
        if (this.b.isNotEmpty()) {
            if (!this.a.isAttached()) {
                op7.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!this.a.isPlaced()) {
                op7.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.c) {
                op7.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if (!this.b.isEmpty(true)) {
                        if (this.a.getLookaheadRoot$ui_release() != null) {
                            remeasureOnly(this.a, true);
                        } else {
                            remeasureLookaheadRootsInSubtree(this.a);
                        }
                    }
                    remeasureOnly(this.a, false);
                    this.c = false;
                    this.d = false;
                    bk8 bk8Var = this.j;
                    if (bk8Var != null) {
                        bk8Var.assertConsistent();
                    }
                } catch (Throwable th) {
                    this.c = false;
                    this.d = false;
                    throw th;
                }
            }
        }
    }

    public final void onNodeDetached(@dza qj8 qj8Var) {
        this.b.remove(qj8Var);
        this.e.remove(qj8Var);
    }

    public final void registerOnLayoutCompletedListener(@dza gtb.b bVar) {
        this.f.add(bVar);
    }

    public final boolean requestLookaheadRelayout(@dza qj8 qj8Var, boolean z) {
        int i = b.a[qj8Var.getLayoutState$ui_release().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new ixa();
                    }
                }
            }
            if ((qj8Var.getLookaheadMeasurePending$ui_release() || qj8Var.getLookaheadLayoutPending$ui_release()) && !z) {
                bk8 bk8Var = this.j;
                if (bk8Var == null) {
                    return false;
                }
                bk8Var.assertConsistent();
                return false;
            }
            qj8Var.markLookaheadLayoutPending$ui_release();
            qj8Var.markLayoutPending$ui_release();
            if (qj8Var.isDeactivated()) {
                return false;
            }
            qj8 parent$ui_release = qj8Var.getParent$ui_release();
            if (t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE) && ((parent$ui_release == null || !parent$ui_release.getLookaheadMeasurePending$ui_release()) && (parent$ui_release == null || !parent$ui_release.getLookaheadLayoutPending$ui_release()))) {
                this.b.add(qj8Var, true);
            } else if (qj8Var.isPlaced() && ((parent$ui_release == null || !parent$ui_release.getLayoutPending$ui_release()) && (parent$ui_release == null || !parent$ui_release.getMeasurePending$ui_release()))) {
                this.b.add(qj8Var, false);
            }
            return !this.d;
        }
        bk8 bk8Var2 = this.j;
        if (bk8Var2 == null) {
            return false;
        }
        bk8Var2.assertConsistent();
        return false;
    }

    public final boolean requestLookaheadRemeasure(@dza qj8 qj8Var, boolean z) {
        qj8 parent$ui_release;
        qj8 parent$ui_release2;
        if (!(qj8Var.getLookaheadRoot$ui_release() != null)) {
            op7.throwIllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i = b.a[qj8Var.getLayoutState$ui_release().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3 || i == 4) {
            this.h.add(new a(qj8Var, true, z));
            bk8 bk8Var = this.j;
            if (bk8Var == null) {
                return false;
            }
            bk8Var.assertConsistent();
            return false;
        }
        if (i != 5) {
            throw new ixa();
        }
        if (qj8Var.getLookaheadMeasurePending$ui_release() && !z) {
            return false;
        }
        qj8Var.markLookaheadMeasurePending$ui_release();
        qj8Var.markMeasurePending$ui_release();
        if (qj8Var.isDeactivated()) {
            return false;
        }
        if ((t08.areEqual(qj8Var.isPlacedInLookahead(), Boolean.TRUE) || getCanAffectParentInLookahead(qj8Var)) && ((parent$ui_release = qj8Var.getParent$ui_release()) == null || !parent$ui_release.getLookaheadMeasurePending$ui_release())) {
            this.b.add(qj8Var, true);
        } else if ((qj8Var.isPlaced() || getCanAffectParent(qj8Var)) && ((parent$ui_release2 = qj8Var.getParent$ui_release()) == null || !parent$ui_release2.getMeasurePending$ui_release())) {
            this.b.add(qj8Var, false);
        }
        return !this.d;
    }

    public final void requestOnPositionedCallback(@dza qj8 qj8Var) {
        this.e.onNodePositioned(qj8Var);
    }

    public final boolean requestRelayout(@dza qj8 qj8Var, boolean z) {
        int i = b.a[qj8Var.getLayoutState$ui_release().ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            bk8 bk8Var = this.j;
            if (bk8Var != null) {
                bk8Var.assertConsistent();
            }
        } else {
            if (i != 5) {
                throw new ixa();
            }
            if (!z && qj8Var.isPlaced() == qj8Var.isPlacedByParent() && (qj8Var.getMeasurePending$ui_release() || qj8Var.getLayoutPending$ui_release())) {
                bk8 bk8Var2 = this.j;
                if (bk8Var2 != null) {
                    bk8Var2.assertConsistent();
                }
            } else {
                qj8Var.markLayoutPending$ui_release();
                if (!qj8Var.isDeactivated() && qj8Var.isPlacedByParent()) {
                    qj8 parent$ui_release = qj8Var.getParent$ui_release();
                    if ((parent$ui_release == null || !parent$ui_release.getLayoutPending$ui_release()) && (parent$ui_release == null || !parent$ui_release.getMeasurePending$ui_release())) {
                        this.b.add(qj8Var, false);
                    }
                    if (!this.d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean requestRemeasure(@dza qj8 qj8Var, boolean z) {
        int i = b.a[qj8Var.getLayoutState$ui_release().ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                this.h.add(new a(qj8Var, false, z));
                bk8 bk8Var = this.j;
                if (bk8Var != null) {
                    bk8Var.assertConsistent();
                }
            } else {
                if (i != 5) {
                    throw new ixa();
                }
                if (!qj8Var.getMeasurePending$ui_release() || z) {
                    qj8Var.markMeasurePending$ui_release();
                    if (!qj8Var.isDeactivated() && (qj8Var.isPlaced() || getCanAffectParent(qj8Var))) {
                        qj8 parent$ui_release = qj8Var.getParent$ui_release();
                        if (parent$ui_release == null || !parent$ui_release.getMeasurePending$ui_release()) {
                            this.b.add(qj8Var, false);
                        }
                        if (!this.d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: updateRootConstraints-BRTryo0, reason: not valid java name */
    public final void m2115updateRootConstraintsBRTryo0(long j) {
        ku2 ku2Var = this.i;
        if (ku2Var == null ? false : ku2.m2955equalsimpl0(ku2Var.m2968unboximpl(), j)) {
            return;
        }
        if (this.c) {
            op7.throwIllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.i = ku2.m2950boximpl(j);
        if (this.a.getLookaheadRoot$ui_release() != null) {
            this.a.markLookaheadMeasurePending$ui_release();
        }
        this.a.markMeasurePending$ui_release();
        wz3 wz3Var = this.b;
        qj8 qj8Var = this.a;
        wz3Var.add(qj8Var, qj8Var.getLookaheadRoot$ui_release() != null);
    }
}
