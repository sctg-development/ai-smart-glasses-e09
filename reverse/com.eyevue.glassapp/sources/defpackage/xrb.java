package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nOutlineResolver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlineResolver.android.kt\nandroidx/compose/ui/platform/OutlineResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,325:1\n1#2:326\n26#3:327\n26#3:328\n26#3:329\n26#3:330\n26#3:331\n26#3:332\n26#3:333\n26#3:334\n38#4,5:335\n*S KotlinDebug\n*F\n+ 1 OutlineResolver.android.kt\nandroidx/compose/ui/platform/OutlineResolver\n*L\n267#1:327\n268#1:328\n269#1:329\n270#1:330\n280#1:331\n281#1:332\n282#1:333\n283#1:334\n299#1:335,5\n*E\n"})
public final class xrb {
    public static final int p = 8;
    public boolean a = true;

    @dza
    public final Outline b;

    @k1b
    public vrb c;

    @k1b
    public w1c d;

    @k1b
    public w1c e;
    public boolean f;
    public boolean g;

    @k1b
    public w1c h;

    @k1b
    public dtd i;
    public float j;
    public long k;
    public long l;
    public boolean m;

    @k1b
    public w1c n;

    @k1b
    public w1c o;

    public xrb() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.b = outline;
        this.k = kib.b.m2915getZeroF1C5BW0();
        this.l = v3f.b.m4827getZeroNHjbRc();
    }

    /* JADX INFO: renamed from: isSameBounds-4L21HEs, reason: not valid java name */
    private final boolean m5233isSameBounds4L21HEs(dtd dtdVar, long j, long j2, float f) {
        return dtdVar != null && gtd.isSimple(dtdVar) && dtdVar.getLeft() == kib.m2899getXimpl(j) && dtdVar.getTop() == kib.m2900getYimpl(j) && dtdVar.getRight() == kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2) && dtdVar.getBottom() == kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2) && o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs()) == f;
    }

    private final void updateCache() {
        if (this.f) {
            this.k = kib.b.m2915getZeroF1C5BW0();
            this.j = 0.0f;
            this.e = null;
            this.f = false;
            this.g = false;
            vrb vrbVar = this.c;
            if (vrbVar == null || !this.m || v3f.m4818getWidthimpl(this.l) <= 0.0f || v3f.m4815getHeightimpl(this.l) <= 0.0f) {
                this.b.setEmpty();
                return;
            }
            this.a = true;
            if (vrbVar instanceof vrb.b) {
                updateCacheWithRect(((vrb.b) vrbVar).getRect());
            } else if (vrbVar instanceof vrb.c) {
                updateCacheWithRoundRect(((vrb.c) vrbVar).getRoundRect());
            } else if (vrbVar instanceof vrb.a) {
                updateCacheWithPath(((vrb.a) vrbVar).getPath());
            }
        }
    }

    private final void updateCacheWithPath(w1c w1cVar) {
        if (Build.VERSION.SDK_INT > 28 || w1cVar.isConvex()) {
            Outline outline = this.b;
            if (!(w1cVar instanceof au)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((au) w1cVar).getInternalPath());
            this.g = !this.b.canClip();
        } else {
            this.a = false;
            this.b.setEmpty();
            this.g = true;
        }
        this.e = w1cVar;
    }

    private final void updateCacheWithRect(ocd ocdVar) {
        this.k = oib.Offset(ocdVar.getLeft(), ocdVar.getTop());
        this.l = c4f.Size(ocdVar.getWidth(), ocdVar.getHeight());
        this.b.setRect(Math.round(ocdVar.getLeft()), Math.round(ocdVar.getTop()), Math.round(ocdVar.getRight()), Math.round(ocdVar.getBottom()));
    }

    private final void updateCacheWithRoundRect(dtd dtdVar) {
        float fM3534getXimpl = o03.m3534getXimpl(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs());
        this.k = oib.Offset(dtdVar.getLeft(), dtdVar.getTop());
        this.l = c4f.Size(dtdVar.getWidth(), dtdVar.getHeight());
        if (gtd.isSimple(dtdVar)) {
            this.b.setRoundRect(Math.round(dtdVar.getLeft()), Math.round(dtdVar.getTop()), Math.round(dtdVar.getRight()), Math.round(dtdVar.getBottom()), fM3534getXimpl);
            this.j = fM3534getXimpl;
            return;
        }
        w1c w1cVarPath = this.d;
        if (w1cVarPath == null) {
            w1cVarPath = hu.Path();
            this.d = w1cVarPath;
        }
        w1cVarPath.reset();
        w1c.addRoundRect$default(w1cVarPath, dtdVar, null, 2, null);
        updateCacheWithPath(w1cVarPath);
    }

    public final void clipToOutline(@dza cp1 cp1Var) {
        w1c clipPath = getClipPath();
        if (clipPath != null) {
            cp1.m1064clipPathmtrdDE$default(cp1Var, clipPath, 0, 2, null);
            return;
        }
        float f = this.j;
        if (f <= 0.0f) {
            cp1.m1065clipRectN_I0leg$default(cp1Var, kib.m2899getXimpl(this.k), kib.m2900getYimpl(this.k), kib.m2899getXimpl(this.k) + v3f.m4818getWidthimpl(this.l), kib.m2900getYimpl(this.k) + v3f.m4815getHeightimpl(this.l), 0, 16, null);
            return;
        }
        w1c w1cVarPath = this.h;
        dtd dtdVar = this.i;
        if (w1cVarPath == null || !m5233isSameBounds4L21HEs(dtdVar, this.k, this.l, f)) {
            dtd dtdVarM2067RoundRectgG7oq9Y = gtd.m2067RoundRectgG7oq9Y(kib.m2899getXimpl(this.k), kib.m2900getYimpl(this.k), kib.m2899getXimpl(this.k) + v3f.m4818getWidthimpl(this.l), kib.m2900getYimpl(this.k) + v3f.m4815getHeightimpl(this.l), p03.CornerRadius$default(this.j, 0.0f, 2, null));
            if (w1cVarPath == null) {
                w1cVarPath = hu.Path();
            } else {
                w1cVarPath.reset();
            }
            w1c.addRoundRect$default(w1cVarPath, dtdVarM2067RoundRectgG7oq9Y, null, 2, null);
            this.i = dtdVarM2067RoundRectgG7oq9Y;
            this.h = w1cVarPath;
        }
        cp1.m1064clipPathmtrdDE$default(cp1Var, w1cVarPath, 0, 2, null);
    }

    @k1b
    public final Outline getAndroidOutline() {
        updateCache();
        if (this.m && this.a) {
            return this.b;
        }
        return null;
    }

    public final boolean getCacheIsDirty$ui_release() {
        return this.f;
    }

    @k1b
    public final w1c getClipPath() {
        updateCache();
        return this.e;
    }

    public final boolean getOutlineClipSupported() {
        return !this.g;
    }

    /* JADX INFO: renamed from: isInOutline-k-4lQ0M, reason: not valid java name */
    public final boolean m5234isInOutlinek4lQ0M(long j) {
        vrb vrbVar;
        if (this.m && (vrbVar = this.c) != null) {
            return ope.isInOutline(vrbVar, kib.m2899getXimpl(j), kib.m2900getYimpl(j), this.n, this.o);
        }
        return true;
    }

    /* JADX INFO: renamed from: update-S_szKao, reason: not valid java name */
    public final boolean m5235updateS_szKao(@k1b vrb vrbVar, float f, boolean z, float f2, long j) {
        this.b.setAlpha(f);
        boolean zAreEqual = t08.areEqual(this.c, vrbVar);
        boolean z2 = !zAreEqual;
        if (!zAreEqual) {
            this.c = vrbVar;
            this.f = true;
        }
        this.l = j;
        boolean z3 = vrbVar != null && (z || f2 > 0.0f);
        if (this.m != z3) {
            this.m = z3;
            this.f = true;
        }
        return z2;
    }
}
