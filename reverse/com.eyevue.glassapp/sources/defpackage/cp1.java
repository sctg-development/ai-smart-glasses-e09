package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface cp1 {

    public static final class a {
        @Deprecated
        /* JADX INFO: renamed from: clipRect-mtrdD-E, reason: not valid java name */
        public static void m1071clipRectmtrdDE(@dza cp1 cp1Var, @dza ocd ocdVar, int i) {
            cp1.super.m1068clipRectmtrdDE(ocdVar, i);
        }

        @Deprecated
        public static void drawArc(@dza cp1 cp1Var, @dza ocd ocdVar, float f, float f2, boolean z, @dza pvb pvbVar) {
            cp1.super.drawArc(ocdVar, f, f2, z, pvbVar);
        }

        @Deprecated
        public static void drawArcRad(@dza cp1 cp1Var, @dza ocd ocdVar, float f, float f2, boolean z, @dza pvb pvbVar) {
            cp1.super.drawArcRad(ocdVar, f, f2, z, pvbVar);
        }

        @Deprecated
        public static void drawOval(@dza cp1 cp1Var, @dza ocd ocdVar, @dza pvb pvbVar) {
            cp1.super.drawOval(ocdVar, pvbVar);
        }

        @Deprecated
        public static void drawRect(@dza cp1 cp1Var, @dza ocd ocdVar, @dza pvb pvbVar) {
            cp1.super.drawRect(ocdVar, pvbVar);
        }

        @Deprecated
        public static void skewRad(@dza cp1 cp1Var, float f, float f2) {
            cp1.super.skewRad(f, f2);
        }
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m1064clipPathmtrdDE$default(cp1 cp1Var, w1c w1cVar, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i2 & 2) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        cp1Var.mo751clipPathmtrdDE(w1cVar, i);
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg$default, reason: not valid java name */
    static /* synthetic */ void m1065clipRectN_I0leg$default(cp1 cp1Var, float f, float f2, float f3, float f4, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i2 & 16) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        cp1Var.mo752clipRectN_I0leg(f, f2, f3, f4, i);
    }

    /* JADX INFO: renamed from: clipRect-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m1066clipRectmtrdDE$default(cp1 cp1Var, ocd ocdVar, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i2 & 2) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        cp1Var.m1068clipRectmtrdDE(ocdVar, i);
    }

    /* JADX INFO: renamed from: drawImageRect-HPBpro0$default, reason: not valid java name */
    static /* synthetic */ void m1067drawImageRectHPBpro0$default(cp1 cp1Var, uf7 uf7Var, long j, long j2, long j3, long j4, pvb pvbVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImageRect-HPBpro0");
        }
        long jM2089getZeronOccac = (i & 2) != 0 ? gu7.b.m2089getZeronOccac() : j;
        long jIntSize = (i & 4) != 0 ? yu7.IntSize(uf7Var.getWidth(), uf7Var.getHeight()) : j2;
        cp1Var.mo756drawImageRectHPBpro0(uf7Var, jM2089getZeronOccac, jIntSize, (i & 8) != 0 ? gu7.b.m2089getZeronOccac() : j3, (i & 16) != 0 ? jIntSize : j4, pvbVar);
    }

    static /* synthetic */ void scale$default(cp1 cp1Var, float f, float f2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale");
        }
        if ((i & 2) != 0) {
            f2 = f;
        }
        cp1Var.scale(f, f2);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo751clipPathmtrdDE(@dza w1c w1cVar, int i);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo752clipRectN_I0leg(float f, float f2, float f3, float f4, int i);

    /* JADX INFO: renamed from: clipRect-mtrdD-E, reason: not valid java name */
    default void m1068clipRectmtrdDE(@dza ocd ocdVar, int i) {
        mo752clipRectN_I0leg(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), i);
    }

    /* JADX INFO: renamed from: concat-58bKbWc */
    void mo753concat58bKbWc(@dza float[] fArr);

    void disableZ();

    void drawArc(float f, float f2, float f3, float f4, float f5, float f6, boolean z, @dza pvb pvbVar);

    default void drawArc(@dza ocd ocdVar, float f, float f2, boolean z, @dza pvb pvbVar) {
        drawArc(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), f, f2, z, pvbVar);
    }

    default void drawArcRad(@dza ocd ocdVar, float f, float f2, boolean z, @dza pvb pvbVar) {
        drawArc(ocdVar, ow3.degrees(f), ow3.degrees(f2), z, pvbVar);
    }

    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    void mo754drawCircle9KIMszo(long j, float f, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    void mo755drawImaged4ec7I(@dza uf7 uf7Var, long j, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    void mo756drawImageRectHPBpro0(@dza uf7 uf7Var, long j, long j2, long j3, long j4, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    void mo757drawLineWko1d7g(long j, long j2, @dza pvb pvbVar);

    void drawOval(float f, float f2, float f3, float f4, @dza pvb pvbVar);

    default void drawOval(@dza ocd ocdVar, @dza pvb pvbVar) {
        drawOval(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), pvbVar);
    }

    void drawPath(@dza w1c w1cVar, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawPoints-O7TthRY */
    void mo758drawPointsO7TthRY(int i, @dza List<kib> list, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawRawPoints-O7TthRY */
    void mo759drawRawPointsO7TthRY(int i, @dza float[] fArr, @dza pvb pvbVar);

    void drawRect(float f, float f2, float f3, float f4, @dza pvb pvbVar);

    default void drawRect(@dza ocd ocdVar, @dza pvb pvbVar) {
        drawRect(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), pvbVar);
    }

    void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, @dza pvb pvbVar);

    /* JADX INFO: renamed from: drawVertices-TPEHhCM */
    void mo760drawVerticesTPEHhCM(@dza ndh ndhVar, int i, @dza pvb pvbVar);

    void enableZ();

    void restore();

    void rotate(float f);

    void save();

    void saveLayer(@dza ocd ocdVar, @dza pvb pvbVar);

    void scale(float f, float f2);

    void skew(float f, float f2);

    default void skewRad(float f, float f2) {
        skew(ow3.degrees(f), ow3.degrees(f2));
    }

    void translate(float f, float f2);
}
