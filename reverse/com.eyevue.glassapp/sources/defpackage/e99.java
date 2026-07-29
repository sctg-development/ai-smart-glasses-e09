package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLookaheadLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,187:1\n1#2:188\n42#3,7:189\n42#3,7:196\n175#4:203\n175#4:204\n*S KotlinDebug\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n*L\n44#1:189,7\n51#1:196,7\n113#1:203\n129#1:204\n*E\n"})
public final class e99 implements ri8 {
    public static final int b = 0;

    @dza
    public final c99 a;

    public e99(@dza c99 c99Var) {
        this.a = c99Var;
    }

    /* JADX INFO: renamed from: getLookaheadOffset-F1C5BW0, reason: not valid java name */
    private final long m1625getLookaheadOffsetF1C5BW0() {
        c99 rootLookaheadDelegate = f99.getRootLookaheadDelegate(this.a);
        ri8 coordinates = rootLookaheadDelegate.getCoordinates();
        kib.a aVar = kib.b;
        return kib.m2903minusMKHz9U(mo1627localPositionOfR5De75A(coordinates, aVar.m2915getZeroF1C5BW0()), getCoordinator().mo1627localPositionOfR5De75A(rootLookaheadDelegate.getCoordinator(), aVar.m2915getZeroF1C5BW0()));
    }

    @Override // defpackage.ri8
    public int get(@dza pm pmVar) {
        return this.a.get(pmVar);
    }

    @dza
    public final nxa getCoordinator() {
        return this.a.getCoordinator();
    }

    @Override // defpackage.ri8
    public boolean getIntroducesMotionFrameOfReference() {
        return this.a.isPlacedUnderMotionFrameOfReference();
    }

    @dza
    public final c99 getLookaheadDelegate() {
        return this.a;
    }

    @Override // defpackage.ri8
    @k1b
    public ri8 getParentCoordinates() {
        c99 lookaheadDelegate;
        if (!isAttached()) {
            op7.throwIllegalStateException(nxa.E1);
        }
        nxa wrappedBy$ui_release = getCoordinator().getWrappedBy$ui_release();
        if (wrappedBy$ui_release == null || (lookaheadDelegate = wrappedBy$ui_release.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // defpackage.ri8
    @k1b
    public ri8 getParentLayoutCoordinates() {
        c99 lookaheadDelegate;
        if (!isAttached()) {
            op7.throwIllegalStateException(nxa.E1);
        }
        nxa wrappedBy$ui_release = getCoordinator().getLayoutNode().getOuterCoordinator$ui_release().getWrappedBy$ui_release();
        if (wrappedBy$ui_release == null || (lookaheadDelegate = wrappedBy$ui_release.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // defpackage.ri8
    @dza
    public Set<pm> getProvidedAlignmentLines() {
        return getCoordinator().getProvidedAlignmentLines();
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public long mo1626getSizeYbymL2g() {
        c99 c99Var = this.a;
        return yu7.IntSize(c99Var.getWidth(), c99Var.getHeight());
    }

    @Override // defpackage.ri8
    public boolean isAttached() {
        return getCoordinator().isAttached();
    }

    @Override // defpackage.ri8
    @dza
    public ocd localBoundingBoxOf(@dza ri8 ri8Var, boolean z) {
        return getCoordinator().localBoundingBoxOf(ri8Var, z);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localPositionOf-R5De75A, reason: not valid java name */
    public long mo1627localPositionOfR5De75A(@dza ri8 ri8Var, long j) {
        return mo1628localPositionOfS_NoaFU(ri8Var, j, true);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localPositionOf-S_NoaFU, reason: not valid java name */
    public long mo1628localPositionOfS_NoaFU(@dza ri8 ri8Var, long j, boolean z) {
        if (!(ri8Var instanceof e99)) {
            c99 rootLookaheadDelegate = f99.getRootLookaheadDelegate(this.a);
            return kib.m2904plusMKHz9U(mo1628localPositionOfS_NoaFU(rootLookaheadDelegate.getLookaheadLayoutCoordinates(), j, z), rootLookaheadDelegate.getCoordinator().getCoordinates().mo1628localPositionOfS_NoaFU(ri8Var, kib.b.m2915getZeroF1C5BW0(), z));
        }
        c99 c99Var = ((e99) ri8Var).a;
        c99Var.getCoordinator().onCoordinatesUsed$ui_release();
        c99 lookaheadDelegate = getCoordinator().findCommonAncestor$ui_release(c99Var.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            long jM2082minusqkQi6aY = gu7.m2082minusqkQi6aY(gu7.m2083plusqkQi6aY(c99Var.m1009positionIniSbpLlY$ui_release(lookaheadDelegate, !z), hu7.m2238roundk4lQ0M(j)), this.a.m1009positionIniSbpLlY$ui_release(lookaheadDelegate, !z));
            return oib.Offset(gu7.m2079getXimpl(jM2082minusqkQi6aY), gu7.m2080getYimpl(jM2082minusqkQi6aY));
        }
        c99 rootLookaheadDelegate2 = f99.getRootLookaheadDelegate(c99Var);
        long jM2083plusqkQi6aY = gu7.m2083plusqkQi6aY(gu7.m2083plusqkQi6aY(c99Var.m1009positionIniSbpLlY$ui_release(rootLookaheadDelegate2, !z), rootLookaheadDelegate2.mo876getPositionnOccac()), hu7.m2238roundk4lQ0M(j));
        c99 rootLookaheadDelegate3 = f99.getRootLookaheadDelegate(this.a);
        long jM2082minusqkQi6aY2 = gu7.m2082minusqkQi6aY(jM2083plusqkQi6aY, gu7.m2083plusqkQi6aY(this.a.m1009positionIniSbpLlY$ui_release(rootLookaheadDelegate3, !z), rootLookaheadDelegate3.mo876getPositionnOccac()));
        long jOffset = oib.Offset(gu7.m2079getXimpl(jM2082minusqkQi6aY2), gu7.m2080getYimpl(jM2082minusqkQi6aY2));
        nxa wrappedBy$ui_release = rootLookaheadDelegate3.getCoordinator().getWrappedBy$ui_release();
        t08.checkNotNull(wrappedBy$ui_release);
        nxa wrappedBy$ui_release2 = rootLookaheadDelegate2.getCoordinator().getWrappedBy$ui_release();
        t08.checkNotNull(wrappedBy$ui_release2);
        return wrappedBy$ui_release.mo1628localPositionOfS_NoaFU(wrappedBy$ui_release2, jOffset, z);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U, reason: not valid java name */
    public long mo1629localToRootMKHz9U(long j) {
        return getCoordinator().mo1629localToRootMKHz9U(kib.m2904plusMKHz9U(j, m1625getLookaheadOffsetF1C5BW0()));
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public long mo1630localToScreenMKHz9U(long j) {
        return getCoordinator().mo1630localToScreenMKHz9U(kib.m2904plusMKHz9U(j, m1625getLookaheadOffsetF1C5BW0()));
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U, reason: not valid java name */
    public long mo1631localToWindowMKHz9U(long j) {
        return getCoordinator().mo1631localToWindowMKHz9U(kib.m2904plusMKHz9U(j, m1625getLookaheadOffsetF1C5BW0()));
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public long mo1632screenToLocalMKHz9U(long j) {
        return kib.m2904plusMKHz9U(getCoordinator().mo1632screenToLocalMKHz9U(j), m1625getLookaheadOffsetF1C5BW0());
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: transformFrom-EL8BTi8, reason: not valid java name */
    public void mo1633transformFromEL8BTi8(@dza ri8 ri8Var, @dza float[] fArr) {
        getCoordinator().mo1633transformFromEL8BTi8(ri8Var, fArr);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: transformToScreen-58bKbWc, reason: not valid java name */
    public void mo1634transformToScreen58bKbWc(@dza float[] fArr) {
        getCoordinator().mo1634transformToScreen58bKbWc(fArr);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U, reason: not valid java name */
    public long mo1635windowToLocalMKHz9U(long j) {
        return kib.m2904plusMKHz9U(getCoordinator().mo1635windowToLocalMKHz9U(j), m1625getLookaheadOffsetF1C5BW0());
    }
}
