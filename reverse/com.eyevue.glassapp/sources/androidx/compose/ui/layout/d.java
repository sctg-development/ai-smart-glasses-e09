package androidx.compose.ui.layout;

import defpackage.c99;
import defpackage.cg4;
import defpackage.ddf;
import defpackage.dza;
import defpackage.e99;
import defpackage.edf;
import defpackage.gm6;
import defpackage.hud;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.kj8;
import defpackage.ku2;
import defpackage.nxa;
import defpackage.ocd;
import defpackage.op7;
import defpackage.p40;
import defpackage.p9f;
import defpackage.pm;
import defpackage.qj8;
import defpackage.ri8;
import defpackage.t08;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.yu7;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nApproachMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,120:1\n1#2:121\n341#3:122\n342#3:128\n345#3:130\n42#4,5:123\n48#4:129\n*S KotlinDebug\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n*L\n102#1:122\n102#1:128\n102#1:130\n102#1:123,5\n102#1:129\n*E\n"})
public final class d implements p40, n, k {
    public static final int d = 0;

    @dza
    public final kj8 a;

    @dza
    public b b;
    public boolean c;

    public static final class a implements jy9 {
        public final int a;
        public final int b;

        @dza
        public final Map<pm, Integer> c;

        @k1b
        public final gm6<hud, u1h> d;
        public final /* synthetic */ gm6<t.a, u1h> e;
        public final /* synthetic */ d f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i, int i2, Map<pm, Integer> map, gm6<? super hud, u1h> gm6Var, gm6<? super t.a, u1h> gm6Var2, d dVar) {
            this.e = gm6Var2;
            this.f = dVar;
            this.a = i;
            this.b = i2;
            this.c = map;
            this.d = gm6Var;
        }

        public static /* synthetic */ void getAlignmentLines$annotations() {
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.c;
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.b;
        }

        @Override // defpackage.jy9
        @k1b
        public gm6<hud, u1h> getRulers() {
            return this.d;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
            this.e.invoke(this.f.getCoordinator().getPlacementScope());
        }
    }

    public d(@dza kj8 kj8Var, @dza b bVar) {
        this.a = kj8Var;
        this.b = bVar;
    }

    public final boolean getApproachMeasureRequired$ui_release() {
        return this.c;
    }

    @dza
    public final b getApproachNode() {
        return this.b;
    }

    @dza
    public final kj8 getCoordinator() {
        return this.a;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.a.getFontScale();
    }

    @Override // defpackage.n08
    @dza
    public ti8 getLayoutDirection() {
        return this.a.getLayoutDirection();
    }

    @Override // defpackage.o40
    /* JADX INFO: renamed from: getLookaheadConstraints-msEJaDk */
    public long mo639getLookaheadConstraintsmsEJaDk() {
        ku2 ku2VarM2916getLookaheadConstraintsDWUhwKw$ui_release = this.a.m2916getLookaheadConstraintsDWUhwKw$ui_release();
        if (ku2VarM2916getLookaheadConstraintsDWUhwKw$ui_release != null) {
            return ku2VarM2916getLookaheadConstraintsDWUhwKw$ui_release.m2968unboximpl();
        }
        throw new IllegalArgumentException("Error: Lookahead constraints requested before lookahead measure.");
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 getLookaheadScopeCoordinates(@dza t.a aVar) {
        nxa innerCoordinator$ui_release;
        qj8 lookaheadRoot$ui_release = this.a.getLayoutNode().getLookaheadRoot$ui_release();
        if (lookaheadRoot$ui_release == null) {
            throw new IllegalArgumentException("Error: Requesting LookaheadScopeCoordinates is not permitted from outside of a LookaheadScope.");
        }
        if (!lookaheadRoot$ui_release.isVirtualLookaheadRoot$ui_release()) {
            return lookaheadRoot$ui_release.getOuterCoordinator$ui_release();
        }
        qj8 parent$ui_release = lookaheadRoot$ui_release.getParent$ui_release();
        return (parent$ui_release == null || (innerCoordinator$ui_release = parent$ui_release.getInnerCoordinator$ui_release()) == null) ? lookaheadRoot$ui_release.getChildren$ui_release().get(0).getOuterCoordinator$ui_release() : innerCoordinator$ui_release;
    }

    @Override // defpackage.o40
    /* JADX INFO: renamed from: getLookaheadSize-YbymL2g */
    public long mo640getLookaheadSizeYbymL2g() {
        c99 lookaheadDelegate = this.a.getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        jy9 measureResult$ui_release = lookaheadDelegate.getMeasureResult$ui_release();
        return yu7.IntSize(measureResult$ui_release.getWidth(), measureResult$ui_release.getHeight());
    }

    @Override // defpackage.n08
    public boolean isLookingAhead() {
        return false;
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @dza gm6<? super t.a, u1h> gm6Var) {
        return this.a.layout(i, i2, map, gm6Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo641roundToPxR2X_6o(long j) {
        return this.a.mo641roundToPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo642roundToPx0680j_4(float f) {
        return this.a.mo642roundToPx0680j_4(f);
    }

    public final void setApproachMeasureRequired$ui_release(boolean z) {
        this.c = z;
    }

    public final void setApproachNode(@dza b bVar) {
        this.b = bVar;
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo643toDpGaN1DYA(long j) {
        return this.a.mo643toDpGaN1DYA(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo644toDpu2uoSUM(float f) {
        return this.a.mo644toDpu2uoSUM(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo646toDpSizekrfVVM(long j) {
        return this.a.mo646toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 toLookaheadCoordinates(@dza ri8 ri8Var) {
        e99 lookaheadLayoutCoordinates;
        if (ri8Var instanceof e99) {
            return ri8Var;
        }
        if (ri8Var instanceof nxa) {
            c99 lookaheadDelegate = ((nxa) ri8Var).getLookaheadDelegate();
            return (lookaheadDelegate == null || (lookaheadLayoutCoordinates = lookaheadDelegate.getLookaheadLayoutCoordinates()) == null) ? ri8Var : lookaheadLayoutCoordinates;
        }
        throw new IllegalArgumentException("Unsupported LayoutCoordinates: " + ri8Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo647toPxR2X_6o(long j) {
        return this.a.mo647toPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo648toPx0680j_4(float f) {
        return this.a.mo648toPx0680j_4(f);
    }

    @Override // defpackage.cz3
    @dza
    @edf
    public ocd toRect(@dza cg4 cg4Var) {
        return this.a.toRect(cg4Var);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo649toSizeXkaWNTQ(long j) {
        return this.a.mo649toSizeXkaWNTQ(j);
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo650toSp0xMU5do(float f) {
        return this.a.mo650toSp0xMU5do(f);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo651toSpkPz2Gy4(float f) {
        return this.a.mo651toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
        if (!((i & (-16777216)) == 0 && ((-16777216) & i2) == 0)) {
            op7.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i, i2, map, gm6Var, gm6Var2, this);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo645toDpu2uoSUM(int i) {
        return this.a.mo645toDpu2uoSUM(i);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo652toSpkPz2Gy4(int i) {
        return this.a.mo652toSpkPz2Gy4(i);
    }
}
