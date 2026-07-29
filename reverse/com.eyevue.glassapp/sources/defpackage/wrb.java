package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOutline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n*L\n1#1,297:1\n235#1,16:298\n235#1,16:314\n*S KotlinDebug\n*F\n+ 1 Outline.kt\nandroidx/compose/ui/graphics/OutlineKt\n*L\n146#1:298,16\n185#1:314,16\n*E\n"})
public final class wrb {
    public static final void addOutline(@dza w1c w1cVar, @dza vrb vrbVar) {
        if (vrbVar instanceof vrb.b) {
            w1c.addRect$default(w1cVar, ((vrb.b) vrbVar).getRect(), null, 2, null);
        } else if (vrbVar instanceof vrb.c) {
            w1c.addRoundRect$default(w1cVar, ((vrb.c) vrbVar).getRoundRect(), null, 2, null);
        } else {
            if (!(vrbVar instanceof vrb.a)) {
                throw new ixa();
            }
            w1c.m4994addPathUv8p0NA$default(w1cVar, ((vrb.a) vrbVar).getPath(), 0L, 2, null);
        }
    }

    public static final void drawOutline(@dza cp1 cp1Var, @dza vrb vrbVar, @dza pvb pvbVar) {
        if (vrbVar instanceof vrb.b) {
            cp1Var.drawRect(((vrb.b) vrbVar).getRect(), pvbVar);
            return;
        }
        if (!(vrbVar instanceof vrb.c)) {
            if (!(vrbVar instanceof vrb.a)) {
                throw new ixa();
            }
            cp1Var.drawPath(((vrb.a) vrbVar).getPath(), pvbVar);
        } else {
            vrb.c cVar = (vrb.c) vrbVar;
            w1c roundRectPath$ui_graphics_release = cVar.getRoundRectPath$ui_graphics_release();
            if (roundRectPath$ui_graphics_release != null) {
                cp1Var.drawPath(roundRectPath$ui_graphics_release, pvbVar);
            } else {
                cp1Var.drawRoundRect(cVar.getRoundRect().getLeft(), cVar.getRoundRect().getTop(), cVar.getRoundRect().getRight(), cVar.getRoundRect().getBottom(), o03.m3534getXimpl(cVar.getRoundRect().m1494getBottomLeftCornerRadiuskKHJgLs()), o03.m3535getYimpl(cVar.getRoundRect().m1494getBottomLeftCornerRadiuskKHJgLs()), pvbVar);
            }
        }
    }

    /* JADX INFO: renamed from: drawOutline-hn5TExg, reason: not valid java name */
    public static final void m5129drawOutlinehn5TExg(@dza wh4 wh4Var, @dza vrb vrbVar, @dza qc1 qc1Var, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        w1c path;
        if (vrbVar instanceof vrb.b) {
            ocd rect = ((vrb.b) vrbVar).getRect();
            wh4Var.mo4384drawRectAsUm42w(qc1Var, topLeft(rect), size(rect), f, fi4Var, j92Var, i);
            return;
        }
        if (vrbVar instanceof vrb.c) {
            vrb.c cVar = (vrb.c) vrbVar;
            path = cVar.getRoundRectPath$ui_graphics_release();
            if (path == null) {
                dtd roundRect = cVar.getRoundRect();
                wh4Var.mo4386drawRoundRectZuiqVtQ(qc1Var, topLeft(roundRect), size(roundRect), p03.CornerRadius$default(o03.m3534getXimpl(roundRect.m1494getBottomLeftCornerRadiuskKHJgLs()), 0.0f, 2, null), f, fi4Var, j92Var, i);
                return;
            }
        } else {
            if (!(vrbVar instanceof vrb.a)) {
                throw new ixa();
            }
            path = ((vrb.a) vrbVar).getPath();
        }
        wh4Var.mo4380drawPathGBMwjPU(path, qc1Var, f, fi4Var, j92Var, i);
    }

    /* JADX INFO: renamed from: drawOutline-hn5TExg$default, reason: not valid java name */
    public static /* synthetic */ void m5130drawOutlinehn5TExg$default(wh4 wh4Var, vrb vrbVar, qc1 qc1Var, float f, fi4 fi4Var, j92 j92Var, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            fi4Var = oj5.a;
        }
        fi4 fi4Var2 = fi4Var;
        if ((i2 & 16) != 0) {
            j92Var = null;
        }
        j92 j92Var2 = j92Var;
        if ((i2 & 32) != 0) {
            i = wh4.v.m5075getDefaultBlendMode0nO6VwU();
        }
        m5129drawOutlinehn5TExg(wh4Var, vrbVar, qc1Var, f2, fi4Var2, j92Var2, i);
    }

    /* JADX INFO: renamed from: drawOutline-wDX37Ww, reason: not valid java name */
    public static final void m5131drawOutlinewDX37Ww(@dza wh4 wh4Var, @dza vrb vrbVar, long j, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        w1c path;
        if (vrbVar instanceof vrb.b) {
            ocd rect = ((vrb.b) vrbVar).getRect();
            wh4Var.mo4385drawRectnJ9OG0(j, topLeft(rect), size(rect), f, fi4Var, j92Var, i);
            return;
        }
        if (vrbVar instanceof vrb.c) {
            vrb.c cVar = (vrb.c) vrbVar;
            path = cVar.getRoundRectPath$ui_graphics_release();
            if (path == null) {
                dtd roundRect = cVar.getRoundRect();
                wh4Var.mo4387drawRoundRectuAw5IA(j, topLeft(roundRect), size(roundRect), p03.CornerRadius$default(o03.m3534getXimpl(roundRect.m1494getBottomLeftCornerRadiuskKHJgLs()), 0.0f, 2, null), fi4Var, f, j92Var, i);
                return;
            }
        } else {
            if (!(vrbVar instanceof vrb.a)) {
                throw new ixa();
            }
            path = ((vrb.a) vrbVar).getPath();
        }
        wh4Var.mo4381drawPathLG529CI(path, j, f, fi4Var, j92Var, i);
    }

    private static final void drawOutlineHelper(wh4 wh4Var, vrb vrbVar, wm6<? super wh4, ? super ocd, u1h> wm6Var, wm6<? super wh4, ? super dtd, u1h> wm6Var2, wm6<? super wh4, ? super w1c, u1h> wm6Var3) {
        if (vrbVar instanceof vrb.b) {
            wm6Var.invoke(wh4Var, ((vrb.b) vrbVar).getRect());
            return;
        }
        if (!(vrbVar instanceof vrb.c)) {
            if (!(vrbVar instanceof vrb.a)) {
                throw new ixa();
            }
            wm6Var3.invoke(wh4Var, ((vrb.a) vrbVar).getPath());
        } else {
            vrb.c cVar = (vrb.c) vrbVar;
            w1c roundRectPath$ui_graphics_release = cVar.getRoundRectPath$ui_graphics_release();
            if (roundRectPath$ui_graphics_release != null) {
                wm6Var3.invoke(wh4Var, roundRectPath$ui_graphics_release);
            } else {
                wm6Var2.invoke(wh4Var, cVar.getRoundRect());
            }
        }
    }

    private static final boolean hasSameCornerRadius(dtd dtdVar) {
        return ((o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) > o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) ? 1 : (o03.m3534getXimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) ? 0 : -1)) == 0 && (o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) > o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) ? 1 : (o03.m3534getXimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) ? 0 : -1)) == 0 && (o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) > o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) ? 1 : (o03.m3534getXimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) ? 0 : -1)) == 0) && ((o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) > o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) ? 1 : (o03.m3535getYimpl(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) ? 0 : -1)) == 0 && (o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) > o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) ? 1 : (o03.m3535getYimpl(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) ? 0 : -1)) == 0 && (o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) > o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) ? 1 : (o03.m3535getYimpl(dtdVar.m1497getTopRightCornerRadiuskKHJgLs()) == o03.m3535getYimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) ? 0 : -1)) == 0);
    }

    private static final long size(ocd ocdVar) {
        return c4f.Size(ocdVar.getWidth(), ocdVar.getHeight());
    }

    private static final long topLeft(ocd ocdVar) {
        return oib.Offset(ocdVar.getLeft(), ocdVar.getTop());
    }

    private static final long size(dtd dtdVar) {
        return c4f.Size(dtdVar.getWidth(), dtdVar.getHeight());
    }

    private static final long topLeft(dtd dtdVar) {
        return oib.Offset(dtdVar.getLeft(), dtdVar.getTop());
    }
}
