package defpackage;

import androidx.compose.ui.graphics.c;
import androidx.compose.ui.layout.t;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,491:1\n1#2:492\n*E\n"})
public abstract class c99 extends b99 implements fy9 {
    public static final int m1 = 0;

    @dza
    public final nxa g1;

    @k1b
    public Map<pm, Integer> i1;

    @k1b
    public jy9 k1;
    public long h1 = gu7.b.m2089getZeronOccac();

    @dza
    public final e99 j1 = new e99(this);

    @dza
    public final Map<pm, Integer> l1 = new LinkedHashMap();

    public c99(@dza nxa nxaVar) {
        this.g1 = nxaVar;
    }

    /* JADX INFO: renamed from: placeSelf--gyyYBs, reason: not valid java name */
    private final void m1004placeSelfgyyYBs(long j) {
        if (!gu7.m2078equalsimpl0(mo876getPositionnOccac(), j)) {
            m1010setPositiongyyYBs(j);
            vj8.a lookaheadPassDelegate$ui_release = getLayoutNode().getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
            if (lookaheadPassDelegate$ui_release != null) {
                lookaheadPassDelegate$ui_release.notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
            }
            h(this.g1);
        }
        if (isPlacingForAlignment$ui_release()) {
            return;
        }
        captureRulers$ui_release(getMeasureResult$ui_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_measureResult(jy9 jy9Var) {
        u1h u1hVar;
        Map<pm, Integer> map;
        if (jy9Var != null) {
            f(yu7.IntSize(jy9Var.getWidth(), jy9Var.getHeight()));
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            f(xu7.b.m5253getZeroYbymL2g());
        }
        if (!t08.areEqual(this.k1, jy9Var) && jy9Var != null && ((((map = this.i1) != null && !map.isEmpty()) || !jy9Var.getAlignmentLines().isEmpty()) && !t08.areEqual(jy9Var.getAlignmentLines(), this.i1))) {
            getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            Map linkedHashMap = this.i1;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.i1 = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(jy9Var.getAlignmentLines());
        }
        this.k1 = jy9Var;
    }

    @Override // androidx.compose.ui.layout.t
    public final void d(long j, float f, @k1b gm6<? super c, u1h> gm6Var) {
        m1004placeSelfgyyYBs(j);
        if (isShallowPlacing$ui_release()) {
            return;
        }
        j();
    }

    @Override // defpackage.b99
    @dza
    public um getAlignmentLinesOwner() {
        um lookaheadAlignmentLinesOwner$ui_release = this.g1.getLayoutNode().getLayoutDelegate$ui_release().getLookaheadAlignmentLinesOwner$ui_release();
        t08.checkNotNull(lookaheadAlignmentLinesOwner$ui_release);
        return lookaheadAlignmentLinesOwner$ui_release;
    }

    public final int getCachedAlignmentLine$ui_release(@dza pm pmVar) {
        Integer num = this.l1.get(pmVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.b99
    @k1b
    public b99 getChild() {
        nxa wrapped$ui_release = this.g1.getWrapped$ui_release();
        if (wrapped$ui_release != null) {
            return wrapped$ui_release.getLookaheadDelegate();
        }
        return null;
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk$ui_release, reason: not valid java name */
    public final long m1005getConstraintsmsEJaDk$ui_release() {
        return c();
    }

    @Override // defpackage.b99
    @dza
    public ri8 getCoordinates() {
        return this.j1;
    }

    @dza
    public final nxa getCoordinator() {
        return this.g1;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.g1.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.g1.getFontScale();
    }

    @Override // defpackage.b99
    public boolean getHasMeasureResult() {
        return this.k1 != null;
    }

    @Override // defpackage.n08
    @dza
    public ti8 getLayoutDirection() {
        return this.g1.getLayoutDirection();
    }

    @Override // defpackage.b99, defpackage.ly9
    @dza
    public qj8 getLayoutNode() {
        return this.g1.getLayoutNode();
    }

    @dza
    public final e99 getLookaheadLayoutCoordinates() {
        return this.j1;
    }

    @Override // defpackage.b99
    @dza
    public jy9 getMeasureResult$ui_release() {
        jy9 jy9Var = this.k1;
        if (jy9Var != null) {
            return jy9Var;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.b99
    @k1b
    public b99 getParent() {
        nxa wrappedBy$ui_release = this.g1.getWrappedBy$ui_release();
        if (wrappedBy$ui_release != null) {
            return wrappedBy$ui_release.getLookaheadDelegate();
        }
        return null;
    }

    @Override // defpackage.oy9, defpackage.l08
    @k1b
    public Object getParentData() {
        return this.g1.getParentData();
    }

    @Override // defpackage.b99
    /* JADX INFO: renamed from: getPosition-nOcc-ac */
    public long mo876getPositionnOccac() {
        return this.h1;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g$ui_release, reason: not valid java name */
    public final long m1006getSizeYbymL2g$ui_release() {
        return yu7.IntSize(getWidth(), getHeight());
    }

    @dza
    public final Map<pm, Integer> i() {
        return this.l1;
    }

    @Override // defpackage.b99, defpackage.n08
    public boolean isLookingAhead() {
        return true;
    }

    public void j() {
        getMeasureResult$ui_release().placeChildren();
    }

    @Override // defpackage.l08
    public int maxIntrinsicHeight(int i) {
        nxa wrapped$ui_release = this.g1.getWrapped$ui_release();
        t08.checkNotNull(wrapped$ui_release);
        c99 lookaheadDelegate = wrapped$ui_release.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.maxIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int maxIntrinsicWidth(int i) {
        nxa wrapped$ui_release = this.g1.getWrapped$ui_release();
        t08.checkNotNull(wrapped$ui_release);
        c99 lookaheadDelegate = wrapped$ui_release.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.maxIntrinsicWidth(i);
    }

    @Override // defpackage.l08
    public int minIntrinsicHeight(int i) {
        nxa wrapped$ui_release = this.g1.getWrapped$ui_release();
        t08.checkNotNull(wrapped$ui_release);
        c99 lookaheadDelegate = wrapped$ui_release.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.minIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int minIntrinsicWidth(int i) {
        nxa wrapped$ui_release = this.g1.getWrapped$ui_release();
        t08.checkNotNull(wrapped$ui_release);
        c99 lookaheadDelegate = wrapped$ui_release.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.minIntrinsicWidth(i);
    }

    @dza
    /* JADX INFO: renamed from: performingMeasure-K40F9xA, reason: not valid java name */
    public final t m1007performingMeasureK40F9xA(long j, @dza dm6<? extends jy9> dm6Var) {
        g(j);
        set_measureResult(dm6Var.invoke());
        return this;
    }

    /* JADX INFO: renamed from: placeSelfApparentToRealOffset--gyyYBs$ui_release, reason: not valid java name */
    public final void m1008placeSelfApparentToRealOffsetgyyYBs$ui_release(long j) {
        m1004placeSelfgyyYBs(gu7.m2083plusqkQi6aY(j, a()));
    }

    /* JADX INFO: renamed from: positionIn-iSbpLlY$ui_release, reason: not valid java name */
    public final long m1009positionIniSbpLlY$ui_release(@dza c99 c99Var, boolean z) {
        long jM2089getZeronOccac = gu7.b.m2089getZeronOccac();
        c99 lookaheadDelegate = this;
        while (!t08.areEqual(lookaheadDelegate, c99Var)) {
            if (!lookaheadDelegate.isPlacedUnderMotionFrameOfReference() || !z) {
                jM2089getZeronOccac = gu7.m2083plusqkQi6aY(jM2089getZeronOccac, lookaheadDelegate.mo876getPositionnOccac());
            }
            nxa wrappedBy$ui_release = lookaheadDelegate.g1.getWrappedBy$ui_release();
            t08.checkNotNull(wrappedBy$ui_release);
            lookaheadDelegate = wrappedBy$ui_release.getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
        }
        return jM2089getZeronOccac;
    }

    @Override // defpackage.b99
    public void replace$ui_release() {
        d(mo876getPositionnOccac(), 0.0f, null);
    }

    /* JADX INFO: renamed from: setPosition--gyyYBs, reason: not valid java name */
    public void m1010setPositiongyyYBs(long j) {
        this.h1 = j;
    }
}
