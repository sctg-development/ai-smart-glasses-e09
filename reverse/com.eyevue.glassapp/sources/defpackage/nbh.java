package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nbh {

    @dza
    public static final String a = "";
    public static final float b = 0.0f;
    public static final float c = 0.0f;
    public static final float d = 0.0f;
    public static final float e = 1.0f;
    public static final float f = 1.0f;
    public static final float g = 0.0f;
    public static final float h = 0.0f;

    @dza
    public static final String j = "";
    public static final float k = 0.0f;
    public static final float l = 4.0f;
    public static final float m = 0.0f;
    public static final float n = 1.0f;
    public static final float o = 0.0f;

    @dza
    public static final List<r2c> i = t82.emptyList();
    public static final int p = smf.b.m4405getButtKaPHkGw();
    public static final int q = umf.b.m4679getMiterLxFBmk8();
    public static final int r = u31.b.m4620getSrcIn0nO6VwU();
    public static final long s = e92.b.m1619getTransparent0d7_KjU();
    public static final int t = c2c.b.m981getNonZeroRgk1Os();

    @dza
    public static final List<r2c> PathData(@dza gm6<? super x1c, u1h> gm6Var) {
        x1c x1cVar = new x1c();
        gm6Var.invoke(x1cVar);
        return x1cVar.getNodes();
    }

    @dza
    public static final List<r2c> addPathNodes(@k1b String str) {
        return str == null ? i : new y2c().parsePathString(str).toNodes();
    }

    public static final int getDefaultFillType() {
        return t;
    }

    public static final int getDefaultStrokeLineCap() {
        return p;
    }

    public static final int getDefaultStrokeLineJoin() {
        return q;
    }

    public static final int getDefaultTintBlendMode() {
        return r;
    }

    public static final long getDefaultTintColor() {
        return s;
    }

    @dza
    public static final List<r2c> getEmptyPath() {
        return i;
    }

    /* JADX INFO: renamed from: rgbEqual--OWjLjI, reason: not valid java name */
    public static final boolean m3385rgbEqualOWjLjI(long j2, long j3) {
        return e92.m1590getRedimpl(j2) == e92.m1590getRedimpl(j3) && e92.m1589getGreenimpl(j2) == e92.m1589getGreenimpl(j3) && e92.m1587getBlueimpl(j2) == e92.m1587getBlueimpl(j3);
    }

    public static final boolean tintableWithAlphaMask(@k1b j92 j92Var) {
        if (j92Var instanceof v31) {
            v31 v31Var = (v31) j92Var;
            int iM4804getBlendMode0nO6VwU = v31Var.m4804getBlendMode0nO6VwU();
            u31.a aVar = u31.b;
            if (u31.m4591equalsimpl0(iM4804getBlendMode0nO6VwU, aVar.m4620getSrcIn0nO6VwU()) || u31.m4591equalsimpl0(v31Var.m4804getBlendMode0nO6VwU(), aVar.m4622getSrcOver0nO6VwU())) {
                return true;
            }
        } else if (j92Var == null) {
            return true;
        }
        return false;
    }
}
