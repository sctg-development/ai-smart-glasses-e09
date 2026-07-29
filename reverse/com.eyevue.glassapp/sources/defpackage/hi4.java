package defpackage;

/* JADX INFO: loaded from: classes.dex */
@yh4
public interface hi4 {

    public static final class a {
        @Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m2197getCenterF1C5BW0(@dza hi4 hi4Var) {
            return hi4.super.mo2190getCenterF1C5BW0();
        }
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m2184clipPathmtrdDE$default(hi4 hi4Var, w1c w1cVar, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i2 & 2) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        hi4Var.mo2188clipPathmtrdDE(w1cVar, i);
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg$default, reason: not valid java name */
    static /* synthetic */ void m2185clipRectN_I0leg$default(hi4 hi4Var, float f, float f2, float f3, float f4, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i2 & 1) != 0) {
            f = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f3 = v3f.m4818getWidthimpl(hi4Var.mo2191getSizeNHjbRc());
        }
        if ((i2 & 8) != 0) {
            f4 = v3f.m4815getHeightimpl(hi4Var.mo2191getSizeNHjbRc());
        }
        if ((i2 & 16) != 0) {
            i = m22.b.m3211getIntersectrtfAjoo();
        }
        hi4Var.mo2189clipRectN_I0leg(f, f2, f3, f4, i);
    }

    /* JADX INFO: renamed from: rotate-Uv8p0NA$default, reason: not valid java name */
    static /* synthetic */ void m2186rotateUv8p0NA$default(hi4 hi4Var, float f, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotate-Uv8p0NA");
        }
        if ((i & 2) != 0) {
            j = hi4Var.mo2190getCenterF1C5BW0();
        }
        hi4Var.mo2192rotateUv8p0NA(f, j);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0$default, reason: not valid java name */
    static /* synthetic */ void m2187scale0AR0LA0$default(hi4 hi4Var, float f, float f2, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale-0AR0LA0");
        }
        if ((i & 4) != 0) {
            j = hi4Var.mo2190getCenterF1C5BW0();
        }
        hi4Var.mo2193scale0AR0LA0(f, f2, j);
    }

    static /* synthetic */ void translate$default(hi4 hi4Var, float f, float f2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        hi4Var.translate(f, f2);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
    void mo2188clipPathmtrdDE(@dza w1c w1cVar, int i);

    /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
    void mo2189clipRectN_I0leg(float f, float f2, float f3, float f4, int i);

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    default long mo2190getCenterF1C5BW0() {
        float f = 2;
        return oib.Offset(v3f.m4818getWidthimpl(mo2191getSizeNHjbRc()) / f, v3f.m4815getHeightimpl(mo2191getSizeNHjbRc()) / f);
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    long mo2191getSizeNHjbRc();

    void inset(float f, float f2, float f3, float f4);

    /* JADX INFO: renamed from: rotate-Uv8p0NA, reason: not valid java name */
    void mo2192rotateUv8p0NA(float f, long j);

    /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
    void mo2193scale0AR0LA0(float f, float f2, long j);

    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    void mo2194transform58bKbWc(@dza float[] fArr);

    void translate(float f, float f2);
}
