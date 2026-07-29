package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface ri8 {

    public static final class a {
        @Deprecated
        public static boolean getIntroducesMotionFrameOfReference(@dza ri8 ri8Var) {
            return ri8.super.getIntroducesMotionFrameOfReference();
        }

        public static /* synthetic */ void getIntroducesMotionFrameOfReference$annotations() {
        }

        @Deprecated
        /* JADX INFO: renamed from: localPositionOf-S_NoaFU, reason: not valid java name */
        public static long m4148localPositionOfS_NoaFU(@dza ri8 ri8Var, @dza ri8 ri8Var2, long j, boolean z) {
            return ri8.super.mo1628localPositionOfS_NoaFU(ri8Var2, j, z);
        }

        @Deprecated
        /* JADX INFO: renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
        public static long m4150localToScreenMKHz9U(@dza ri8 ri8Var, long j) {
            return ri8.super.mo1630localToScreenMKHz9U(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
        public static long m4151screenToLocalMKHz9U(@dza ri8 ri8Var, long j) {
            return ri8.super.mo1632screenToLocalMKHz9U(j);
        }

        @Deprecated
        /* JADX INFO: renamed from: transformFrom-EL8BTi8, reason: not valid java name */
        public static void m4152transformFromEL8BTi8(@dza ri8 ri8Var, @dza ri8 ri8Var2, @dza float[] fArr) {
            ri8.super.mo1633transformFromEL8BTi8(ri8Var2, fArr);
        }

        @Deprecated
        /* JADX INFO: renamed from: transformToScreen-58bKbWc, reason: not valid java name */
        public static void m4153transformToScreen58bKbWc(@dza ri8 ri8Var, @dza float[] fArr) {
            ri8.super.mo1634transformToScreen58bKbWc(fArr);
        }
    }

    static /* synthetic */ ocd localBoundingBoxOf$default(ri8 ri8Var, ri8 ri8Var2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return ri8Var.localBoundingBoxOf(ri8Var2, z);
    }

    /* JADX INFO: renamed from: localPositionOf-S_NoaFU$default, reason: not valid java name */
    static /* synthetic */ long m4147localPositionOfS_NoaFU$default(ri8 ri8Var, ri8 ri8Var2, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localPositionOf-S_NoaFU");
        }
        if ((i & 2) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return ri8Var.mo1628localPositionOfS_NoaFU(ri8Var2, j, z);
    }

    int get(@dza pm pmVar);

    default boolean getIntroducesMotionFrameOfReference() {
        return false;
    }

    @k1b
    ri8 getParentCoordinates();

    @k1b
    ri8 getParentLayoutCoordinates();

    @dza
    Set<pm> getProvidedAlignmentLines();

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo1626getSizeYbymL2g();

    boolean isAttached();

    @dza
    ocd localBoundingBoxOf(@dza ri8 ri8Var, boolean z);

    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    long mo1627localPositionOfR5De75A(@dza ri8 ri8Var, long j);

    /* JADX INFO: renamed from: localPositionOf-S_NoaFU */
    default long mo1628localPositionOfS_NoaFU(@dza ri8 ri8Var, long j, boolean z) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    long mo1629localToRootMKHz9U(long j);

    /* JADX INFO: renamed from: localToScreen-MK-Hz9U */
    default long mo1630localToScreenMKHz9U(long j) {
        return kib.b.m2914getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    long mo1631localToWindowMKHz9U(long j);

    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U */
    default long mo1632screenToLocalMKHz9U(long j) {
        return kib.b.m2914getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    default void mo1633transformFromEL8BTi8(@dza ri8 ri8Var, @dza float[] fArr) {
        throw new UnsupportedOperationException("transformFrom is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: transformToScreen-58bKbWc */
    default void mo1634transformToScreen58bKbWc(@dza float[] fArr) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    long mo1635windowToLocalMKHz9U(long j);
}
