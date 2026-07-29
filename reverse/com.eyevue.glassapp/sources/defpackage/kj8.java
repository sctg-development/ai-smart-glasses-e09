package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.d;
import androidx.compose.ui.layout.t;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,321:1\n92#2:322\n92#2:324\n264#3:323\n264#3:325\n306#4,2:326\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n*L\n78#1:322\n49#1:324\n78#1:323\n49#1:325\n157#1:326,2\n*E\n"})
public final class kj8 extends nxa {

    @dza
    public static final a R1 = new a(null);
    public static final int S1 = 0;

    @dza
    public static final pvb T1;

    @dza
    public jj8 N1;

    @k1b
    public ku2 O1;

    @k1b
    public c99 P1;

    @k1b
    public d Q1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final pvb getModifierBoundsPaint() {
            return kj8.T1;
        }

        private a() {
        }
    }

    @p9f({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n1#1,321:1\n451#2,3:322\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n*L\n91#1:322,3\n*E\n"})
    public final class b extends c99 {
        public b() {
            super(kj8.this);
        }

        @Override // defpackage.b99
        public int calculateAlignmentLine(@dza pm pmVar) {
            int iCalculateAlignmentAndPlaceChildAsNeeded = lj8.calculateAlignmentAndPlaceChildAsNeeded(this, pmVar);
            i().put(pmVar, Integer.valueOf(iCalculateAlignmentAndPlaceChildAsNeeded));
            return iCalculateAlignmentAndPlaceChildAsNeeded;
        }

        @Override // defpackage.c99, defpackage.l08
        public int maxIntrinsicHeight(int i) {
            jj8 layoutModifierNode = kj8.this.getLayoutModifierNode();
            c99 lookaheadDelegate = kj8.this.getWrappedNonNull().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // defpackage.c99, defpackage.l08
        public int maxIntrinsicWidth(int i) {
            jj8 layoutModifierNode = kj8.this.getLayoutModifierNode();
            c99 lookaheadDelegate = kj8.this.getWrappedNonNull().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicWidth(this, lookaheadDelegate, i);
        }

        @Override // defpackage.fy9
        @dza
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public t mo1911measureBRTryo0(long j) {
            kj8 kj8Var = kj8.this;
            g(j);
            kj8Var.m2917setLookaheadConstraints_Sx5XlM$ui_release(ku2.m2950boximpl(j));
            jj8 layoutModifierNode = kj8Var.getLayoutModifierNode();
            c99 lookaheadDelegate = kj8Var.getWrappedNonNull().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            set_measureResult(layoutModifierNode.mo236measure3p2s80s(this, lookaheadDelegate, j));
            return this;
        }

        @Override // defpackage.c99, defpackage.l08
        public int minIntrinsicHeight(int i) {
            jj8 layoutModifierNode = kj8.this.getLayoutModifierNode();
            c99 lookaheadDelegate = kj8.this.getWrappedNonNull().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // defpackage.c99, defpackage.l08
        public int minIntrinsicWidth(int i) {
            jj8 layoutModifierNode = kj8.this.getLayoutModifierNode();
            c99 lookaheadDelegate = kj8.this.getWrappedNonNull().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicWidth(this, lookaheadDelegate, i);
        }
    }

    public static final class c implements jy9 {
        public final /* synthetic */ jy9 a;
        public final int b;
        public final int c;

        public c(jy9 jy9Var, kj8 kj8Var) {
            this.a = jy9Var;
            c99 lookaheadDelegate = kj8Var.getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            this.b = lookaheadDelegate.getWidth();
            c99 lookaheadDelegate2 = kj8Var.getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate2);
            this.c = lookaheadDelegate2.getHeight();
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.a.getAlignmentLines();
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.c;
        }

        @Override // defpackage.jy9
        @k1b
        public gm6<hud, u1h> getRulers() {
            return this.a.getRulers();
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.b;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
            this.a.placeChildren();
        }
    }

    static {
        pvb pvbVarPaint = tt.Paint();
        pvbVarPaint.mo3888setColor8_81llA(e92.b.m1611getBlue0d7_KjU());
        pvbVarPaint.setStrokeWidth(1.0f);
        pvbVarPaint.mo3892setStylek9PVt8s(yvb.b.m5569getStrokeTiuSbCo());
        T1 = pvbVarPaint;
    }

    public kj8(@dza qj8 qj8Var, @dza jj8 jj8Var) {
        super(qj8Var);
        this.N1 = jj8Var;
        d dVar = null;
        this.P1 = qj8Var.getLookaheadRoot$ui_release() != null ? new b() : null;
        if ((jj8Var.getNode().getKindSet$ui_release() & qxa.m4014constructorimpl(512)) != 0) {
            t08.checkNotNull(jj8Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            dVar = new d(this, (androidx.compose.ui.layout.b) jj8Var);
        }
        this.Q1 = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    private final void onAfterPlaceAt() {
        boolean z;
        if (isShallowPlacing$ui_release()) {
            return;
        }
        onPlaced();
        d dVar = this.Q1;
        if (dVar != null) {
            androidx.compose.ui.layout.b approachNode = dVar.getApproachNode();
            t.a placementScope = getPlacementScope();
            c99 lookaheadDelegate = getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            if (approachNode.isPlacementApproachInProgress(placementScope, lookaheadDelegate.getLookaheadLayoutCoordinates()) || dVar.getApproachMeasureRequired$ui_release()) {
                z = false;
            } else {
                long jMo1626getSizeYbymL2g = mo1626getSizeYbymL2g();
                c99 lookaheadDelegate2 = getLookaheadDelegate();
                if (xu7.m5245equalsimpl(jMo1626getSizeYbymL2g, lookaheadDelegate2 != null ? xu7.m5240boximpl(lookaheadDelegate2.m1006getSizeYbymL2g$ui_release()) : null)) {
                    long jMo1626getSizeYbymL2g2 = getWrappedNonNull().mo1626getSizeYbymL2g();
                    c99 lookaheadDelegate3 = getWrappedNonNull().getLookaheadDelegate();
                    if (xu7.m5245equalsimpl(jMo1626getSizeYbymL2g2, lookaheadDelegate3 != null ? xu7.m5240boximpl(lookaheadDelegate3.m1006getSizeYbymL2g$ui_release()) : null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
            getWrappedNonNull().setForcePlaceWithLookaheadOffset$ui_release(z);
        }
        getMeasureResult$ui_release().placeChildren();
        getWrappedNonNull().setForcePlaceWithLookaheadOffset$ui_release(false);
    }

    @Override // defpackage.b99
    public int calculateAlignmentLine(@dza pm pmVar) {
        c99 lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.getCachedAlignmentLine$ui_release(pmVar) : lj8.calculateAlignmentAndPlaceChildAsNeeded(this, pmVar);
    }

    @Override // defpackage.nxa, androidx.compose.ui.layout.t
    public void d(long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
        super.d(j, f, gm6Var);
        onAfterPlaceAt();
    }

    @Override // defpackage.nxa, androidx.compose.ui.layout.t
    public void e(long j, float f, @dza gx6 gx6Var) {
        super.e(j, f, gx6Var);
        onAfterPlaceAt();
    }

    @Override // defpackage.nxa
    public void ensureLookaheadDelegateCreated() {
        if (getLookaheadDelegate() == null) {
            p(new b());
        }
    }

    @dza
    public final jj8 getLayoutModifierNode() {
        return this.N1;
    }

    @k1b
    /* JADX INFO: renamed from: getLookaheadConstraints-DWUhwKw$ui_release, reason: not valid java name */
    public final ku2 m2916getLookaheadConstraintsDWUhwKw$ui_release() {
        return this.O1;
    }

    @Override // defpackage.nxa
    @k1b
    public c99 getLookaheadDelegate() {
        return this.P1;
    }

    @Override // defpackage.nxa
    @dza
    public e.d getTail() {
        return this.N1.getNode();
    }

    @dza
    public final nxa getWrappedNonNull() {
        nxa wrapped$ui_release = getWrapped$ui_release();
        t08.checkNotNull(wrapped$ui_release);
        return wrapped$ui_release;
    }

    @Override // defpackage.l08
    public int maxIntrinsicHeight(int i) {
        d dVar = this.Q1;
        return dVar != null ? dVar.getApproachNode().maxApproachIntrinsicHeight(dVar, getWrappedNonNull(), i) : this.N1.maxIntrinsicHeight(this, getWrappedNonNull(), i);
    }

    @Override // defpackage.l08
    public int maxIntrinsicWidth(int i) {
        d dVar = this.Q1;
        return dVar != null ? dVar.getApproachNode().maxApproachIntrinsicWidth(dVar, getWrappedNonNull(), i) : this.N1.maxIntrinsicWidth(this, getWrappedNonNull(), i);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    @Override // defpackage.fy9
    @dza
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public t mo1911measureBRTryo0(long j) {
        jy9 jy9VarMo236measure3p2s80s;
        boolean z;
        if (getForceMeasureWithLookaheadConstraints$ui_release()) {
            ku2 ku2Var = this.O1;
            if (ku2Var == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j = ku2Var.m2968unboximpl();
        }
        g(j);
        d dVar = this.Q1;
        if (dVar != null) {
            androidx.compose.ui.layout.b approachNode = dVar.getApproachNode();
            dVar.setApproachMeasureRequired$ui_release(approachNode.mo235isMeasurementApproachInProgressozmzZPI(dVar.mo640getLookaheadSizeYbymL2g()) || !ku2.m2954equalsimpl(j, m2916getLookaheadConstraintsDWUhwKw$ui_release()));
            if (!dVar.getApproachMeasureRequired$ui_release()) {
                getWrappedNonNull().setForceMeasureWithLookaheadConstraints$ui_release(true);
            }
            jy9VarMo236measure3p2s80s = approachNode.mo234approachMeasure3p2s80s(dVar, getWrappedNonNull(), j);
            getWrappedNonNull().setForceMeasureWithLookaheadConstraints$ui_release(false);
            int width = jy9VarMo236measure3p2s80s.getWidth();
            c99 lookaheadDelegate = getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            if (width == lookaheadDelegate.getWidth()) {
                int height = jy9VarMo236measure3p2s80s.getHeight();
                c99 lookaheadDelegate2 = getLookaheadDelegate();
                t08.checkNotNull(lookaheadDelegate2);
                z = height == lookaheadDelegate2.getHeight();
            }
            if (!dVar.getApproachMeasureRequired$ui_release()) {
                long jMo1626getSizeYbymL2g = getWrappedNonNull().mo1626getSizeYbymL2g();
                c99 lookaheadDelegate3 = getWrappedNonNull().getLookaheadDelegate();
                if (xu7.m5245equalsimpl(jMo1626getSizeYbymL2g, lookaheadDelegate3 != null ? xu7.m5240boximpl(lookaheadDelegate3.m1006getSizeYbymL2g$ui_release()) : null) && !z) {
                    jy9VarMo236measure3p2s80s = new c(jy9VarMo236measure3p2s80s, this);
                }
            }
        } else {
            jy9VarMo236measure3p2s80s = getLayoutModifierNode().mo236measure3p2s80s(this, getWrappedNonNull(), j);
        }
        setMeasureResult$ui_release(jy9VarMo236measure3p2s80s);
        onMeasured();
        return this;
    }

    @Override // defpackage.l08
    public int minIntrinsicHeight(int i) {
        d dVar = this.Q1;
        return dVar != null ? dVar.getApproachNode().minApproachIntrinsicHeight(dVar, getWrappedNonNull(), i) : this.N1.minIntrinsicHeight(this, getWrappedNonNull(), i);
    }

    @Override // defpackage.l08
    public int minIntrinsicWidth(int i) {
        d dVar = this.Q1;
        return dVar != null ? dVar.getApproachNode().minApproachIntrinsicWidth(dVar, getWrappedNonNull(), i) : this.N1.minIntrinsicWidth(this, getWrappedNonNull(), i);
    }

    @Override // defpackage.nxa
    public void p(@k1b c99 c99Var) {
        this.P1 = c99Var;
    }

    @Override // defpackage.nxa
    public void performDraw(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        getWrappedNonNull().draw(cp1Var, gx6Var);
        if (uj8.requireOwner(getLayoutNode()).getShowLayoutBounds()) {
            k(cp1Var, T1);
        }
    }

    public final void setLayoutModifierNode$ui_release(@dza jj8 jj8Var) {
        if (!t08.areEqual(jj8Var, this.N1)) {
            e.d node = jj8Var.getNode();
            if ((node.getKindSet$ui_release() & qxa.m4014constructorimpl(512)) != 0) {
                t08.checkNotNull(jj8Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                androidx.compose.ui.layout.b bVar = (androidx.compose.ui.layout.b) jj8Var;
                d dVar = this.Q1;
                if (dVar != null) {
                    dVar.setApproachNode(bVar);
                } else {
                    dVar = new d(this, bVar);
                }
                this.Q1 = dVar;
            } else {
                this.Q1 = null;
            }
        }
        this.N1 = jj8Var;
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-_Sx5XlM$ui_release, reason: not valid java name */
    public final void m2917setLookaheadConstraints_Sx5XlM$ui_release(@k1b ku2 ku2Var) {
        this.O1 = ku2Var;
    }
}
