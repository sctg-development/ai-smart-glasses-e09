package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gtd {
    @dza
    public static final dtd RoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        long jCornerRadius = p03.CornerRadius(f5, f6);
        return new dtd(f, f2, f3, f4, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius, null);
    }

    @dza
    /* JADX INFO: renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final dtd m2065RoundRectZAM2FJo(@dza ocd ocdVar, long j, long j2, long j3, long j4) {
        return new dtd(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), j, j2, j3, j4, null);
    }

    @dza
    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final dtd m2067RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        return RoundRect(f, f2, f3, f4, o03.m3534getXimpl(j), o03.m3535getYimpl(j));
    }

    @dza
    /* JADX INFO: renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final dtd m2068RoundRectsniSvfs(@dza ocd ocdVar, long j) {
        return RoundRect(ocdVar, o03.m3534getXimpl(j), o03.m3535getYimpl(j));
    }

    @dza
    public static final ocd getBoundingRect(@dza dtd dtdVar) {
        return new ocd(dtdVar.getLeft(), dtdVar.getTop(), dtdVar.getRight(), dtdVar.getBottom());
    }

    public static final long getCenter(@dza dtd dtdVar) {
        return oib.Offset(dtdVar.getLeft() + (dtdVar.getWidth() / 2.0f), dtdVar.getTop() + (dtdVar.getHeight() / 2.0f));
    }

    public static final float getMaxDimension(@dza dtd dtdVar) {
        return Math.max(Math.abs(dtdVar.getWidth()), Math.abs(dtdVar.getHeight()));
    }

    public static final float getMinDimension(@dza dtd dtdVar) {
        return Math.min(Math.abs(dtdVar.getWidth()), Math.abs(dtdVar.getHeight()));
    }

    @dza
    public static final ocd getSafeInnerRect(@dza dtd dtdVar) {
        return new ocd(dtdVar.getLeft() + (Math.max(o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()), o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs())) * 0.29289323f), dtdVar.getTop() + (Math.max(o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()), o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs())) * 0.29289323f), dtdVar.getRight() - (Math.max(o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()), o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs())) * 0.29289323f), dtdVar.getBottom() - (Math.max(o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()), o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs())) * 0.29289323f));
    }

    public static final boolean isCircle(@dza dtd dtdVar) {
        return dtdVar.getWidth() == dtdVar.getHeight() && isEllipse(dtdVar);
    }

    public static final boolean isEllipse(@dza dtd dtdVar) {
        return o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) && o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) && o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) && o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) && ((double) dtdVar.getWidth()) <= ((double) o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs())) * 2.0d && ((double) dtdVar.getHeight()) <= ((double) o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs())) * 2.0d;
    }

    public static final boolean isEmpty(@dza dtd dtdVar) {
        return dtdVar.getLeft() >= dtdVar.getRight() || dtdVar.getTop() >= dtdVar.getBottom();
    }

    public static final boolean isFinite(@dza dtd dtdVar) {
        float left = dtdVar.getLeft();
        if (!Float.isInfinite(left) && !Float.isNaN(left)) {
            float top = dtdVar.getTop();
            if (!Float.isInfinite(top) && !Float.isNaN(top)) {
                float right = dtdVar.getRight();
                if (!Float.isInfinite(right) && !Float.isNaN(right)) {
                    float bottom = dtdVar.getBottom();
                    if (!Float.isInfinite(bottom) && !Float.isNaN(bottom)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isRect(@dza dtd dtdVar) {
        return (o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == 0.0f || o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == 0.0f) && (o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == 0.0f || o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == 0.0f) && ((o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) == 0.0f || o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) == 0.0f) && (o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == 0.0f || o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == 0.0f));
    }

    public static final boolean isSimple(@dza dtd dtdVar) {
        return o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs());
    }

    @dza
    public static final dtd lerp(@dza dtd dtdVar, @dza dtd dtdVar2, float f) {
        return new dtd(cq9.lerp(dtdVar.getLeft(), dtdVar2.getLeft(), f), cq9.lerp(dtdVar.getTop(), dtdVar2.getTop(), f), cq9.lerp(dtdVar.getRight(), dtdVar2.getRight(), f), cq9.lerp(dtdVar.getBottom(), dtdVar2.getBottom(), f), p03.m3824lerp3Ry4LBc(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs(), dtdVar2.m1496getTopLeftCornerRadiuskKHJgLs(), f), p03.m3824lerp3Ry4LBc(dtdVar.m1497getTopRightCornerRadiuskKHJgLs(), dtdVar2.m1497getTopRightCornerRadiuskKHJgLs(), f), p03.m3824lerp3Ry4LBc(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs(), dtdVar2.m1495getBottomRightCornerRadiuskKHJgLs(), f), p03.m3824lerp3Ry4LBc(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs(), dtdVar2.m1494getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }

    @dza
    /* JADX INFO: renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final dtd m2069translateUv8p0NA(@dza dtd dtdVar, long j) {
        return new dtd(kib.m2899getXimpl(j) + dtdVar.getLeft(), kib.m2900getYimpl(j) + dtdVar.getTop(), kib.m2899getXimpl(j) + dtdVar.getRight(), kib.m2900getYimpl(j) + dtdVar.getBottom(), dtdVar.m1496getTopLeftCornerRadiuskKHJgLs(), dtdVar.m1497getTopRightCornerRadiuskKHJgLs(), dtdVar.m1495getBottomRightCornerRadiuskKHJgLs(), dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    @dza
    public static final dtd RoundRect(@dza ocd ocdVar, float f, float f2) {
        return RoundRect(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom(), f, f2);
    }
}
