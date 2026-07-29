package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ope {
    private static final boolean cornersFit(dtd dtdVar) {
        return o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) + o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) <= dtdVar.getWidth() && o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) + o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) <= dtdVar.getWidth() && o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) + o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) <= dtdVar.getHeight() && o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) + o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) <= dtdVar.getHeight();
    }

    public static final boolean isInOutline(@dza vrb vrbVar, float f, float f2, @k1b w1c w1cVar, @k1b w1c w1cVar2) {
        if (vrbVar instanceof vrb.b) {
            return isInRectangle(((vrb.b) vrbVar).getRect(), f, f2);
        }
        if (vrbVar instanceof vrb.c) {
            return isInRoundedRect((vrb.c) vrbVar, f, f2, w1cVar, w1cVar2);
        }
        if (vrbVar instanceof vrb.a) {
            return isInPath(((vrb.a) vrbVar).getPath(), f, f2, w1cVar, w1cVar2);
        }
        throw new ixa();
    }

    public static /* synthetic */ boolean isInOutline$default(vrb vrbVar, float f, float f2, w1c w1cVar, w1c w1cVar2, int i, Object obj) {
        if ((i & 8) != 0) {
            w1cVar = null;
        }
        if ((i & 16) != 0) {
            w1cVar2 = null;
        }
        return isInOutline(vrbVar, f, f2, w1cVar, w1cVar2);
    }

    private static final boolean isInPath(w1c w1cVar, float f, float f2, w1c w1cVar2, w1c w1cVar3) {
        ocd ocdVar = new ocd(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (w1cVar2 == null) {
            w1cVar2 = hu.Path();
        }
        w1c.addRect$default(w1cVar2, ocdVar, null, 2, null);
        if (w1cVar3 == null) {
            w1cVar3 = hu.Path();
        }
        w1cVar3.mo782opN5in7k0(w1cVar, w1cVar2, u2c.b.m4584getIntersectb3I0S0c());
        boolean zIsEmpty = w1cVar3.isEmpty();
        w1cVar3.reset();
        w1cVar2.reset();
        return !zIsEmpty;
    }

    private static final boolean isInRectangle(ocd ocdVar, float f, float f2) {
        return ocdVar.getLeft() <= f && f < ocdVar.getRight() && ocdVar.getTop() <= f2 && f2 < ocdVar.getBottom();
    }

    private static final boolean isInRoundedRect(vrb.c cVar, float f, float f2, w1c w1cVar, w1c w1cVar2) {
        dtd roundRect = cVar.getRoundRect();
        if (f < roundRect.getLeft() || f >= roundRect.getRight() || f2 < roundRect.getTop() || f2 >= roundRect.getBottom()) {
            return false;
        }
        if (!cornersFit(roundRect)) {
            w1c w1cVarPath = w1cVar2 == null ? hu.Path() : w1cVar2;
            w1c.addRoundRect$default(w1cVarPath, roundRect, null, 2, null);
            return isInPath(w1cVarPath, f, f2, w1cVar, w1cVar2);
        }
        float fM3534getXimpl = o03.m3534getXimpl(roundRect.m1496getTopLeftCornerRadiuskKHJgLs()) + roundRect.getLeft();
        float fM3535getYimpl = o03.m3535getYimpl(roundRect.m1496getTopLeftCornerRadiuskKHJgLs()) + roundRect.getTop();
        float right = roundRect.getRight() - o03.m3534getXimpl(roundRect.m1497getTopRightCornerRadiuskKHJgLs());
        float fM3535getYimpl2 = o03.m3535getYimpl(roundRect.m1497getTopRightCornerRadiuskKHJgLs()) + roundRect.getTop();
        float right2 = roundRect.getRight() - o03.m3534getXimpl(roundRect.m1495getBottomRightCornerRadiuskKHJgLs());
        float bottom = roundRect.getBottom() - o03.m3535getYimpl(roundRect.m1495getBottomRightCornerRadiuskKHJgLs());
        float bottom2 = roundRect.getBottom() - o03.m3535getYimpl(roundRect.m1494getBottomLeftCornerRadiuskKHJgLs());
        float fM3534getXimpl2 = o03.m3534getXimpl(roundRect.m1494getBottomLeftCornerRadiuskKHJgLs()) + roundRect.getLeft();
        if (f < fM3534getXimpl && f2 < fM3535getYimpl) {
            return m3799isWithinEllipseVE1yxkc(f, f2, roundRect.m1496getTopLeftCornerRadiuskKHJgLs(), fM3534getXimpl, fM3535getYimpl);
        }
        if (f < fM3534getXimpl2 && f2 > bottom2) {
            return m3799isWithinEllipseVE1yxkc(f, f2, roundRect.m1494getBottomLeftCornerRadiuskKHJgLs(), fM3534getXimpl2, bottom2);
        }
        if (f > right && f2 < fM3535getYimpl2) {
            return m3799isWithinEllipseVE1yxkc(f, f2, roundRect.m1497getTopRightCornerRadiuskKHJgLs(), right, fM3535getYimpl2);
        }
        if (f <= right2 || f2 <= bottom) {
            return true;
        }
        return m3799isWithinEllipseVE1yxkc(f, f2, roundRect.m1495getBottomRightCornerRadiuskKHJgLs(), right2, bottom);
    }

    /* JADX INFO: renamed from: isWithinEllipse-VE1yxkc, reason: not valid java name */
    private static final boolean m3799isWithinEllipseVE1yxkc(float f, float f2, long j, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fM3534getXimpl = o03.m3534getXimpl(j);
        float fM3535getYimpl = o03.m3535getYimpl(j);
        return ((f5 * f5) / (fM3534getXimpl * fM3534getXimpl)) + ((f6 * f6) / (fM3535getYimpl * fM3535getYimpl)) <= 1.0f;
    }
}
