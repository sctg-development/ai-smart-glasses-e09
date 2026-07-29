package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bkc {
    public static /* synthetic */ long a(okc okcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return positionChangeInternal(okcVar, z);
    }

    @qz3(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @bkd(expression = "isConsumed", imports = {}))
    public static final boolean anyChangeConsumed(@dza okc okcVar) {
        return okcVar.isConsumed();
    }

    public static final boolean changedToDown(@dza okc okcVar) {
        return (okcVar.isConsumed() || okcVar.getPreviousPressed() || !okcVar.getPressed()) ? false : true;
    }

    public static final boolean changedToDownIgnoreConsumed(@dza okc okcVar) {
        return !okcVar.getPreviousPressed() && okcVar.getPressed();
    }

    public static final boolean changedToUp(@dza okc okcVar) {
        return (okcVar.isConsumed() || !okcVar.getPreviousPressed() || okcVar.getPressed()) ? false : true;
    }

    public static final boolean changedToUpIgnoreConsumed(@dza okc okcVar) {
        return okcVar.getPreviousPressed() && !okcVar.getPressed();
    }

    @qz3(message = "Use consume() instead", replaceWith = @bkd(expression = "consume()", imports = {}))
    public static final void consumeAllChanges(@dza okc okcVar) {
        okcVar.consume();
    }

    @qz3(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @bkd(expression = "if (pressed != previousPressed) consume()", imports = {}))
    public static final void consumeDownChange(@dza okc okcVar) {
        if (okcVar.getPressed() != okcVar.getPreviousPressed()) {
            okcVar.consume();
        }
    }

    @qz3(message = "Partial consumption has been deprecated. Use consume() instead.", replaceWith = @bkd(expression = "if (positionChange() != Offset.Zero) consume()", imports = {}))
    public static final void consumePositionChange(@dza okc okcVar) {
        if (kib.m2896equalsimpl0(positionChange(okcVar), kib.b.m2915getZeroF1C5BW0())) {
            return;
        }
        okcVar.consume();
    }

    @qz3(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @bkd(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    /* JADX INFO: renamed from: isOutOfBounds-O0kMr_c, reason: not valid java name */
    public static final boolean m906isOutOfBoundsO0kMr_c(@dza okc okcVar, long j) {
        long jM3606getPositionF1C5BW0 = okcVar.m3606getPositionF1C5BW0();
        float fM2899getXimpl = kib.m2899getXimpl(jM3606getPositionF1C5BW0);
        float fM2900getYimpl = kib.m2900getYimpl(jM3606getPositionF1C5BW0);
        return fM2899getXimpl < 0.0f || fM2899getXimpl > ((float) xu7.m5248getWidthimpl(j)) || fM2900getYimpl < 0.0f || fM2900getYimpl > ((float) xu7.m5247getHeightimpl(j));
    }

    /* JADX INFO: renamed from: isOutOfBounds-jwHxaWs, reason: not valid java name */
    public static final boolean m907isOutOfBoundsjwHxaWs(@dza okc okcVar, long j, long j2) {
        if (!glc.m1969equalsimpl0(okcVar.m3609getTypeT8wyACA(), glc.b.m1976getTouchT8wyACA())) {
            return m906isOutOfBoundsO0kMr_c(okcVar, j);
        }
        long jM3606getPositionF1C5BW0 = okcVar.m3606getPositionF1C5BW0();
        float fM2899getXimpl = kib.m2899getXimpl(jM3606getPositionF1C5BW0);
        float fM2900getYimpl = kib.m2900getYimpl(jM3606getPositionF1C5BW0);
        return fM2899getXimpl < (-v3f.m4818getWidthimpl(j2)) || fM2899getXimpl > ((float) xu7.m5248getWidthimpl(j)) + v3f.m4818getWidthimpl(j2) || fM2900getYimpl < (-v3f.m4815getHeightimpl(j2)) || fM2900getYimpl > ((float) xu7.m5247getHeightimpl(j)) + v3f.m4815getHeightimpl(j2);
    }

    public static final long positionChange(@dza okc okcVar) {
        return positionChangeInternal(okcVar, false);
    }

    @qz3(message = "Partial consumption has been deprecated. Use isConsumed instead", replaceWith = @bkd(expression = "isConsumed", imports = {}))
    public static final boolean positionChangeConsumed(@dza okc okcVar) {
        return okcVar.isConsumed();
    }

    public static final long positionChangeIgnoreConsumed(@dza okc okcVar) {
        return positionChangeInternal(okcVar, true);
    }

    private static final long positionChangeInternal(okc okcVar, boolean z) {
        long jM2903minusMKHz9U = kib.m2903minusMKHz9U(okcVar.m3606getPositionF1C5BW0(), okcVar.m3607getPreviousPositionF1C5BW0());
        return (z || !okcVar.isConsumed()) ? jM2903minusMKHz9U : kib.b.m2915getZeroF1C5BW0();
    }

    public static final boolean positionChanged(@dza okc okcVar) {
        return !kib.m2896equalsimpl0(positionChangeInternal(okcVar, false), kib.b.m2915getZeroF1C5BW0());
    }

    public static final boolean positionChangedIgnoreConsumed(@dza okc okcVar) {
        return !kib.m2896equalsimpl0(positionChangeInternal(okcVar, true), kib.b.m2915getZeroF1C5BW0());
    }
}
