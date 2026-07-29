package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.ui.graphics.d;
import androidx.compose.ui.graphics.f;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n1#2:438\n*E\n"})
public final class jx6 implements ftb, dx6 {
    public static final int j1 = 8;

    @k1b
    public float[] F;
    public boolean H;
    public int Q;

    @k1b
    public vrb Y;

    @k1b
    public w1c Z;

    @dza
    public gx6 a;

    @k1b
    public final ex6 b;

    @dza
    public final AndroidComposeView c;

    @k1b
    public wm6<? super cp1, ? super gx6, u1h> d;

    @k1b
    public dm6<u1h> e;

    @k1b
    public pvb g1;
    public boolean h1;
    public boolean m;
    public long f = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);

    @dza
    public final float[] C = nq9.m3439constructorimpl$default(null, 1, null);

    @dza
    public cz3 L = ez3.Density$default(1.0f, 0.0f, 2, null);

    @dza
    public ti8 M = ti8.Ltr;

    @dza
    public final up1 N = new up1();
    public long X = f.b.m627getCenterSzJe1aQ();

    @dza
    public final gm6<wh4, u1h> i1 = new a();

    @p9f({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n256#2:438\n1#3:439\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n*L\n290#1:438\n*E\n"})
    public static final class a extends ah8 implements gm6<wh4, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(wh4 wh4Var) {
            invoke2(wh4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza wh4 wh4Var) {
            jx6 jx6Var = jx6.this;
            cp1 canvas = wh4Var.getDrawContext().getCanvas();
            wm6 wm6Var = jx6Var.d;
            if (wm6Var != null) {
                wm6Var.invoke(canvas, wh4Var.getDrawContext().getGraphicsLayer());
            }
        }
    }

    public jx6(@dza gx6 gx6Var, @k1b ex6 ex6Var, @dza AndroidComposeView androidComposeView, @dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        this.a = gx6Var;
        this.b = ex6Var;
        this.c = androidComposeView;
        this.d = wm6Var;
        this.e = dm6Var;
    }

    private final void clipManually(cp1 cp1Var) {
        if (this.a.getClip()) {
            vrb outline = this.a.getOutline();
            if (outline instanceof vrb.b) {
                cp1.m1066clipRectmtrdDE$default(cp1Var, ((vrb.b) outline).getRect(), 0, 2, null);
                return;
            }
            if (!(outline instanceof vrb.c)) {
                if (outline instanceof vrb.a) {
                    cp1.m1064clipPathmtrdDE$default(cp1Var, ((vrb.a) outline).getPath(), 0, 2, null);
                    return;
                }
                return;
            }
            w1c w1cVarPath = this.Z;
            if (w1cVarPath == null) {
                w1cVarPath = hu.Path();
                this.Z = w1cVarPath;
            }
            w1cVarPath.reset();
            w1c.addRoundRect$default(w1cVarPath, ((vrb.c) outline).getRoundRect(), null, 2, null);
            cp1.m1064clipPathmtrdDE$default(cp1Var, w1cVarPath, 0, 2, null);
        }
    }

    /* JADX INFO: renamed from: getInverseMatrix-3i98HWw, reason: not valid java name */
    private final float[] m2504getInverseMatrix3i98HWw() {
        float[] fArrM2505getMatrixsQKQjiQ = m2505getMatrixsQKQjiQ();
        float[] fArrM3439constructorimpl$default = this.F;
        if (fArrM3439constructorimpl$default == null) {
            fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
            this.F = fArrM3439constructorimpl$default;
        }
        if (z18.m5570invertToJiSxe2E(fArrM2505getMatrixsQKQjiQ, fArrM3439constructorimpl$default)) {
            return fArrM3439constructorimpl$default;
        }
        return null;
    }

    /* JADX INFO: renamed from: getMatrix-sQKQjiQ, reason: not valid java name */
    private final float[] m2505getMatrixsQKQjiQ() {
        updateMatrix();
        return this.C;
    }

    private final void setDirty(boolean z) {
        if (z != this.H) {
            this.H = z;
            this.c.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    private final void triggerRepaint() {
        lyh.a.onDescendantInvalidated(this.c);
    }

    private final void updateMatrix() {
        gx6 gx6Var = this.a;
        long jM983getCenteruvyYCjk = oib.m3588isUnspecifiedk4lQ0M(gx6Var.m2097getPivotOffsetF1C5BW0()) ? c4f.m983getCenteruvyYCjk(yu7.m5556toSizeozmzZPI(this.f)) : gx6Var.m2097getPivotOffsetF1C5BW0();
        nq9.m3448resetimpl(this.C);
        float[] fArr = this.C;
        float[] fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
        nq9.m3459translateimpl$default(fArrM3439constructorimpl$default, -kib.m2899getXimpl(jM983getCenteruvyYCjk), -kib.m2900getYimpl(jM983getCenteruvyYCjk), 0.0f, 4, null);
        nq9.m3456timesAssign58bKbWc(fArr, fArrM3439constructorimpl$default);
        float[] fArr2 = this.C;
        float[] fArrM3439constructorimpl$default2 = nq9.m3439constructorimpl$default(null, 1, null);
        nq9.m3459translateimpl$default(fArrM3439constructorimpl$default2, gx6Var.getTranslationX(), gx6Var.getTranslationY(), 0.0f, 4, null);
        nq9.m3449rotateXimpl(fArrM3439constructorimpl$default2, gx6Var.getRotationX());
        nq9.m3450rotateYimpl(fArrM3439constructorimpl$default2, gx6Var.getRotationY());
        nq9.m3451rotateZimpl(fArrM3439constructorimpl$default2, gx6Var.getRotationZ());
        nq9.m3453scaleimpl$default(fArrM3439constructorimpl$default2, gx6Var.getScaleX(), gx6Var.getScaleY(), 0.0f, 4, null);
        nq9.m3456timesAssign58bKbWc(fArr2, fArrM3439constructorimpl$default2);
        float[] fArr3 = this.C;
        float[] fArrM3439constructorimpl$default3 = nq9.m3439constructorimpl$default(null, 1, null);
        nq9.m3459translateimpl$default(fArrM3439constructorimpl$default3, kib.m2899getXimpl(jM983getCenteruvyYCjk), kib.m2900getYimpl(jM983getCenteruvyYCjk), 0.0f, 4, null);
        nq9.m3456timesAssign58bKbWc(fArr3, fArrM3439constructorimpl$default3);
    }

    private final void updateOutline() {
        dm6<u1h> dm6Var;
        vrb vrbVar = this.Y;
        if (vrbVar == null) {
            return;
        }
        ix6.setOutline(this.a, vrbVar);
        if (!(vrbVar instanceof vrb.a) || Build.VERSION.SDK_INT >= 33 || (dm6Var = this.e) == null) {
            return;
        }
        dm6Var.invoke();
    }

    @Override // defpackage.ftb
    public void destroy() {
        this.d = null;
        this.e = null;
        this.m = true;
        setDirty(false);
        ex6 ex6Var = this.b;
        if (ex6Var != null) {
            ex6Var.releaseGraphicsLayer(this.a);
            this.c.recycle$ui_release(this);
        }
    }

    @Override // defpackage.ftb
    public void drawLayer(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        Canvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        if (nativeCanvas.isHardwareAccelerated()) {
            updateDisplayList();
            this.h1 = this.a.getShadowElevation() > 0.0f;
            ph4 drawContext = this.N.getDrawContext();
            drawContext.setCanvas(cp1Var);
            drawContext.setGraphicsLayer(gx6Var);
            ix6.drawLayer(this.N, this.a);
            return;
        }
        float fM2079getXimpl = gu7.m2079getXimpl(this.a.m2100getTopLeftnOccac());
        float fM2080getYimpl = gu7.m2080getYimpl(this.a.m2100getTopLeftnOccac());
        float fM5248getWidthimpl = fM2079getXimpl + xu7.m5248getWidthimpl(this.f);
        float fM5247getHeightimpl = fM2080getYimpl + xu7.m5247getHeightimpl(this.f);
        if (this.a.getAlpha() < 1.0f) {
            pvb pvbVarPaint = this.g1;
            if (pvbVarPaint == null) {
                pvbVarPaint = tt.Paint();
                this.g1 = pvbVarPaint;
            }
            pvbVarPaint.setAlpha(this.a.getAlpha());
            nativeCanvas.saveLayer(fM2079getXimpl, fM2080getYimpl, fM5248getWidthimpl, fM5247getHeightimpl, pvbVarPaint.asFrameworkPaint());
        } else {
            cp1Var.save();
        }
        cp1Var.translate(fM2079getXimpl, fM2080getYimpl);
        cp1Var.mo753concat58bKbWc(m2505getMatrixsQKQjiQ());
        if (this.a.getClip()) {
            clipManually(cp1Var);
        }
        wm6<? super cp1, ? super gx6, u1h> wm6Var = this.d;
        if (wm6Var != null) {
            wm6Var.invoke(cp1Var, null);
        }
        cp1Var.restore();
    }

    @Override // defpackage.dx6
    public long getLayerId() {
        return this.a.getLayerId();
    }

    @Override // defpackage.dx6
    public long getOwnerViewId() {
        return this.a.getOwnerViewId();
    }

    @Override // defpackage.ftb
    public void invalidate() {
        if (this.H || this.m) {
            return;
        }
        this.c.invalidate();
        setDirty(true);
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: inverseTransform-58bKbWc */
    public void mo166inverseTransform58bKbWc(@dza float[] fArr) {
        float[] fArrM2504getInverseMatrix3i98HWw = m2504getInverseMatrix3i98HWw();
        if (fArrM2504getInverseMatrix3i98HWw != null) {
            nq9.m3456timesAssign58bKbWc(fArr, fArrM2504getInverseMatrix3i98HWw);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: isInLayer-k-4lQ0M */
    public boolean mo167isInLayerk4lQ0M(long j) {
        float fM2899getXimpl = kib.m2899getXimpl(j);
        float fM2900getYimpl = kib.m2900getYimpl(j);
        if (this.a.getClip()) {
            return ope.isInOutline$default(this.a.getOutline(), fM2899getXimpl, fM2900getYimpl, null, null, 24, null);
        }
        return true;
    }

    @Override // defpackage.ftb
    public void mapBounds(@dza aqa aqaVar, boolean z) {
        if (!z) {
            nq9.m3447mapimpl(m2505getMatrixsQKQjiQ(), aqaVar);
            return;
        }
        float[] fArrM2504getInverseMatrix3i98HWw = m2504getInverseMatrix3i98HWw();
        if (fArrM2504getInverseMatrix3i98HWw == null) {
            aqaVar.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            nq9.m3447mapimpl(fArrM2504getInverseMatrix3i98HWw, aqaVar);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: mapOffset-8S9VItk */
    public long mo168mapOffset8S9VItk(long j, boolean z) {
        if (!z) {
            return nq9.m3445mapMKHz9U(m2505getMatrixsQKQjiQ(), j);
        }
        float[] fArrM2504getInverseMatrix3i98HWw = m2504getInverseMatrix3i98HWw();
        return fArrM2504getInverseMatrix3i98HWw != null ? nq9.m3445mapMKHz9U(fArrM2504getInverseMatrix3i98HWw, j) : kib.b.m2913getInfiniteF1C5BW0();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: move--gyyYBs */
    public void mo169movegyyYBs(long j) {
        this.a.m2109setTopLeftgyyYBs(j);
        triggerRepaint();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: resize-ozmzZPI */
    public void mo170resizeozmzZPI(long j) {
        if (xu7.m5246equalsimpl0(j, this.f)) {
            return;
        }
        this.f = j;
        invalidate();
    }

    @Override // defpackage.ftb
    public void reuseLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        ex6 ex6Var = this.b;
        if (ex6Var == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.a.isReleased()) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.a = ex6Var.createGraphicsLayer();
        this.m = false;
        this.d = wm6Var;
        this.e = dm6Var;
        this.X = f.b.m627getCenterSzJe1aQ();
        this.h1 = false;
        this.f = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.Y = null;
        this.Q = 0;
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: transform-58bKbWc */
    public void mo171transform58bKbWc(@dza float[] fArr) {
        nq9.m3456timesAssign58bKbWc(fArr, m2505getMatrixsQKQjiQ());
    }

    @Override // defpackage.ftb
    public void updateDisplayList() {
        if (this.H) {
            if (!f.m621equalsimpl0(this.X, f.b.m627getCenterSzJe1aQ()) && !xu7.m5246equalsimpl0(this.a.m2098getSizeYbymL2g(), this.f)) {
                this.a.m2105setPivotOffsetk4lQ0M(oib.Offset(f.m622getPivotFractionXimpl(this.X) * xu7.m5248getWidthimpl(this.f), f.m623getPivotFractionYimpl(this.X) * xu7.m5247getHeightimpl(this.f)));
            }
            this.a.m2101recordmLhObY(this.L, this.M, this.f, this.i1);
            setDirty(false);
        }
    }

    @Override // defpackage.ftb
    public void updateLayerProperties(@dza d dVar) {
        boolean z;
        int iM2215getModulateAlphake2Ky5w;
        dm6<u1h> dm6Var;
        int mutatedFields$ui_release = dVar.getMutatedFields$ui_release() | this.Q;
        this.M = dVar.getLayoutDirection$ui_release();
        this.L = dVar.getGraphicsDensity$ui_release();
        int i = mutatedFields$ui_release & 4096;
        if (i != 0) {
            this.X = dVar.mo581getTransformOriginSzJe1aQ();
        }
        if ((mutatedFields$ui_release & 1) != 0) {
            this.a.setScaleX(dVar.getScaleX());
        }
        if ((mutatedFields$ui_release & 2) != 0) {
            this.a.setScaleY(dVar.getScaleY());
        }
        if ((mutatedFields$ui_release & 4) != 0) {
            this.a.setAlpha(dVar.getAlpha());
        }
        if ((mutatedFields$ui_release & 8) != 0) {
            this.a.setTranslationX(dVar.getTranslationX());
        }
        if ((mutatedFields$ui_release & 16) != 0) {
            this.a.setTranslationY(dVar.getTranslationY());
        }
        if ((mutatedFields$ui_release & 32) != 0) {
            this.a.setShadowElevation(dVar.getShadowElevation());
            if (dVar.getShadowElevation() > 0.0f && !this.h1 && (dm6Var = this.e) != null) {
                dm6Var.invoke();
            }
        }
        if ((mutatedFields$ui_release & 64) != 0) {
            this.a.m2102setAmbientShadowColor8_81llA(dVar.mo577getAmbientShadowColor0d7_KjU());
        }
        if ((mutatedFields$ui_release & 128) != 0) {
            this.a.m2108setSpotShadowColor8_81llA(dVar.mo580getSpotShadowColor0d7_KjU());
        }
        if ((mutatedFields$ui_release & 1024) != 0) {
            this.a.setRotationZ(dVar.getRotationZ());
        }
        if ((mutatedFields$ui_release & 256) != 0) {
            this.a.setRotationX(dVar.getRotationX());
        }
        if ((mutatedFields$ui_release & 512) != 0) {
            this.a.setRotationY(dVar.getRotationY());
        }
        if ((mutatedFields$ui_release & 2048) != 0) {
            this.a.setCameraDistance(dVar.getCameraDistance());
        }
        if (i != 0) {
            if (f.m621equalsimpl0(this.X, f.b.m627getCenterSzJe1aQ())) {
                this.a.m2105setPivotOffsetk4lQ0M(kib.b.m2914getUnspecifiedF1C5BW0());
            } else {
                this.a.m2105setPivotOffsetk4lQ0M(oib.Offset(f.m622getPivotFractionXimpl(this.X) * xu7.m5248getWidthimpl(this.f), f.m623getPivotFractionYimpl(this.X) * xu7.m5247getHeightimpl(this.f)));
            }
        }
        if ((mutatedFields$ui_release & 16384) != 0) {
            this.a.setClip(dVar.getClip());
        }
        if ((131072 & mutatedFields$ui_release) != 0) {
            this.a.setRenderEffect(dVar.getRenderEffect());
        }
        if ((32768 & mutatedFields$ui_release) != 0) {
            gx6 gx6Var = this.a;
            int iMo578getCompositingStrategyNrFUSI = dVar.mo578getCompositingStrategyNrFUSI();
            androidx.compose.ui.graphics.a.C0099a c0099a = androidx.compose.ui.graphics.a.b;
            if (androidx.compose.ui.graphics.a.m543equalsimpl0(iMo578getCompositingStrategyNrFUSI, c0099a.m547getAutoNrFUSI())) {
                iM2215getModulateAlphake2Ky5w = hn2.b.m2214getAutoke2Ky5w();
            } else if (androidx.compose.ui.graphics.a.m543equalsimpl0(iMo578getCompositingStrategyNrFUSI, c0099a.m549getOffscreenNrFUSI())) {
                iM2215getModulateAlphake2Ky5w = hn2.b.m2216getOffscreenke2Ky5w();
            } else {
                if (!androidx.compose.ui.graphics.a.m543equalsimpl0(iMo578getCompositingStrategyNrFUSI, c0099a.m548getModulateAlphaNrFUSI())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iM2215getModulateAlphake2Ky5w = hn2.b.m2215getModulateAlphake2Ky5w();
            }
            gx6Var.m2104setCompositingStrategyWpw9cng(iM2215getModulateAlphake2Ky5w);
        }
        if (t08.areEqual(this.Y, dVar.getOutline$ui_release())) {
            z = false;
        } else {
            this.Y = dVar.getOutline$ui_release();
            updateOutline();
            z = true;
        }
        this.Q = dVar.getMutatedFields$ui_release();
        if (mutatedFields$ui_release != 0 || z) {
            triggerRepaint();
        }
    }
}
