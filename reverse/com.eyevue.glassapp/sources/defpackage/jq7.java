package defpackage;

import androidx.compose.ui.graphics.c;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n+ 2 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n1#1,266:1\n306#2,2:267\n203#3:269\n460#4,11:270\n460#4,11:281\n222#4,11:294\n184#5,2:292\n186#5,2:305\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n*L\n128#1:267,2\n130#1:269\n130#1:270,11\n194#1:281,11\n230#1:294,11\n227#1:292,2\n227#1:305,2\n*E\n"})
public final class jq7 extends nxa {

    @dza
    public static final a P1 = new a(null);
    public static final int Q1 = 0;

    @dza
    public static final pvb R1;

    @dza
    public final zwf N1;

    @k1b
    public c99 O1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final pvb getInnerBoundsPaint() {
            return jq7.R1;
        }

        private a() {
        }
    }

    @p9f({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,266:1\n451#2,2:267\n453#2:281\n203#3:269\n460#4,11:270\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n*L\n76#1:267,2\n76#1:281\n78#1:269\n78#1:270,11\n*E\n"})
    public final class b extends c99 {
        public b() {
            super(jq7.this);
        }

        @Override // defpackage.b99
        public int calculateAlignmentLine(@dza pm pmVar) {
            Integer num = getAlignmentLinesOwner().calculateAlignmentLines().get(pmVar);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            i().put(pmVar, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // defpackage.c99
        public void j() {
            vj8.a lookaheadPassDelegate$ui_release = getLayoutNode().getLookaheadPassDelegate$ui_release();
            t08.checkNotNull(lookaheadPassDelegate$ui_release);
            lookaheadPassDelegate$ui_release.onNodePlaced$ui_release();
        }

        @Override // defpackage.c99, defpackage.l08
        public int maxIntrinsicHeight(int i) {
            return getLayoutNode().maxLookaheadIntrinsicHeight(i);
        }

        @Override // defpackage.c99, defpackage.l08
        public int maxIntrinsicWidth(int i) {
            return getLayoutNode().maxLookaheadIntrinsicWidth(i);
        }

        @Override // defpackage.fy9
        @dza
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public t mo1911measureBRTryo0(long j) {
            g(j);
            pqa<qj8> pqaVar = getLayoutNode().get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    vj8.a lookaheadPassDelegate$ui_release = content[i].getLookaheadPassDelegate$ui_release();
                    t08.checkNotNull(lookaheadPassDelegate$ui_release);
                    lookaheadPassDelegate$ui_release.setMeasuredByParent$ui_release(qj8.g.NotUsed);
                    i++;
                } while (i < size);
            }
            set_measureResult(getLayoutNode().getMeasurePolicy().mo188measure3p2s80s(this, getLayoutNode().getChildLookaheadMeasurables$ui_release(), j));
            return this;
        }

        @Override // defpackage.c99, defpackage.l08
        public int minIntrinsicHeight(int i) {
            return getLayoutNode().minLookaheadIntrinsicHeight(i);
        }

        @Override // defpackage.c99, defpackage.l08
        public int minIntrinsicWidth(int i) {
            return getLayoutNode().minLookaheadIntrinsicWidth(i);
        }
    }

    static {
        pvb pvbVarPaint = tt.Paint();
        pvbVarPaint.mo3888setColor8_81llA(e92.b.m1618getRed0d7_KjU());
        pvbVarPaint.setStrokeWidth(1.0f);
        pvbVarPaint.mo3892setStylek9PVt8s(yvb.b.m5569getStrokeTiuSbCo());
        R1 = pvbVarPaint;
    }

    public jq7(@dza qj8 qj8Var) {
        super(qj8Var);
        this.N1 = new zwf();
        getTail().updateCoordinator$ui_release(this);
        this.O1 = qj8Var.getLookaheadRoot$ui_release() != null ? new b() : null;
    }

    public static /* synthetic */ void getTail$annotations() {
    }

    private final void onAfterPlaceAt() {
        if (isShallowPlacing$ui_release()) {
            return;
        }
        onPlaced();
        getLayoutNode().getMeasurePassDelegate$ui_release().onNodePlaced$ui_release();
    }

    @Override // defpackage.b99
    public int calculateAlignmentLine(@dza pm pmVar) {
        c99 lookaheadDelegate = getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.calculateAlignmentLine(pmVar);
        }
        Integer num = getAlignmentLinesOwner().calculateAlignmentLines().get(pmVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.nxa, androidx.compose.ui.layout.t
    public void d(long j, float f, @k1b gm6<? super c, u1h> gm6Var) {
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

    @Override // defpackage.nxa
    @k1b
    public c99 getLookaheadDelegate() {
        return this.O1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    @Override // defpackage.nxa
    /* JADX INFO: renamed from: hitTestChild-YqVAtuI, reason: not valid java name */
    public void mo2486hitTestChildYqVAtuI(@dza nxa.f fVar, long j, @dza r77 r77Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (fVar.shouldHitTestChildren(getLayoutNode())) {
            if (t(j)) {
                z3 = z2;
            } else {
                if (z) {
                    float fJ = j(j, m3510getMinimumTouchTargetSizeNHjbRc());
                    if (!Float.isInfinite(fJ) && !Float.isNaN(fJ)) {
                        z3 = false;
                    }
                }
                z3 = z2;
            }
            z4 = true;
        } else {
            z3 = z2;
        }
        if (z4) {
            int i = r77Var.c;
            pqa<qj8> zSortedChildren = getLayoutNode().getZSortedChildren();
            int size = zSortedChildren.getSize();
            if (size > 0) {
                qj8[] content = zSortedChildren.getContent();
                int i2 = size - 1;
                do {
                    qj8 qj8Var = content[i2];
                    if (qj8Var.isPlaced()) {
                        fVar.mo3518childHitTestYqVAtuI(qj8Var, j, r77Var, z, z3);
                        if (!r77Var.hasHit()) {
                            i2--;
                        } else {
                            if (!r77Var.getShouldSharePointerInputWithSibling()) {
                                break;
                            }
                            r77Var.acceptHits();
                            i2--;
                        }
                    } else {
                        i2--;
                    }
                } while (i2 >= 0);
            }
            r77Var.c = i;
        }
    }

    @Override // defpackage.l08
    public int maxIntrinsicHeight(int i) {
        return getLayoutNode().maxIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int maxIntrinsicWidth(int i) {
        return getLayoutNode().maxIntrinsicWidth(i);
    }

    @Override // defpackage.fy9
    @dza
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public t mo1911measureBRTryo0(long j) {
        if (getForceMeasureWithLookaheadConstraints$ui_release()) {
            c99 lookaheadDelegate = getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            j = lookaheadDelegate.m1005getConstraintsmsEJaDk$ui_release();
        }
        g(j);
        pqa<qj8> pqaVar = getLayoutNode().get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                content[i].getMeasurePassDelegate$ui_release().setMeasuredByParent$ui_release(qj8.g.NotUsed);
                i++;
            } while (i < size);
        }
        setMeasureResult$ui_release(getLayoutNode().getMeasurePolicy().mo188measure3p2s80s(this, getLayoutNode().getChildMeasurables$ui_release(), j));
        onMeasured();
        return this;
    }

    @Override // defpackage.l08
    public int minIntrinsicHeight(int i) {
        return getLayoutNode().minIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int minIntrinsicWidth(int i) {
        return getLayoutNode().minIntrinsicWidth(i);
    }

    @Override // defpackage.nxa
    public void p(@k1b c99 c99Var) {
        this.O1 = c99Var;
    }

    @Override // defpackage.nxa
    public void performDraw(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        gtb gtbVarRequireOwner = uj8.requireOwner(getLayoutNode());
        pqa<qj8> zSortedChildren = getLayoutNode().getZSortedChildren();
        int size = zSortedChildren.getSize();
        if (size > 0) {
            qj8[] content = zSortedChildren.getContent();
            int i = 0;
            do {
                qj8 qj8Var = content[i];
                if (qj8Var.isPlaced()) {
                    qj8Var.draw$ui_release(cp1Var, gx6Var);
                }
                i++;
            } while (i < size);
        }
        if (gtbVarRequireOwner.getShowLayoutBounds()) {
            k(cp1Var, R1);
        }
    }

    @Override // defpackage.nxa
    @dza
    public zwf getTail() {
        return this.N1;
    }
}
