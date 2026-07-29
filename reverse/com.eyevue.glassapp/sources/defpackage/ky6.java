package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.layer.a;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsLayerV29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,293:1\n1#2:294\n47#3,5:295\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n*L\n237#1:295,5\n*E\n"})
@smd(29)
public final class ky6 implements a {
    public boolean A;

    @k1b
    public mhd B;
    public int C;
    public boolean D;
    public final long b;

    @dza
    public final wp1 c;

    @dza
    public final up1 d;

    @dza
    public final RenderNode e;
    public long f;

    @k1b
    public Paint g;

    @k1b
    public Matrix h;
    public boolean i;
    public float j;
    public int k;

    @k1b
    public j92 l;
    public long m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public long s;
    public long t;
    public float u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public boolean z;

    public ky6(long j, @dza wp1 wp1Var, @dza up1 up1Var) {
        this.b = j;
        this.c = wp1Var;
        this.d = up1Var;
        RenderNode renderNodeA = di4.a("graphicsLayer");
        this.e = renderNodeA;
        this.f = v3f.b.m4827getZeroNHjbRc();
        renderNodeA.setClipToBounds(false);
        hn2.a aVar = hn2.b;
        m3038applyCompositingStrategyZ1X6vPc(renderNodeA, aVar.m2214getAutoke2Ky5w());
        this.j = 1.0f;
        this.k = u31.b.m4622getSrcOver0nO6VwU();
        this.m = kib.b.m2914getUnspecifiedF1C5BW0();
        this.n = 1.0f;
        this.o = 1.0f;
        e92.a aVar2 = e92.b;
        this.s = aVar2.m1610getBlack0d7_KjU();
        this.t = aVar2.m1610getBlack0d7_KjU();
        this.x = 8.0f;
        this.C = aVar.m2214getAutoke2Ky5w();
        this.D = true;
    }

    private final void applyClip() {
        boolean z = false;
        boolean z2 = getClip() && !this.i;
        if (getClip() && this.i) {
            z = true;
        }
        if (z2 != this.z) {
            this.z = z2;
            this.e.setClipToBounds(z2);
        }
        if (z != this.A) {
            this.A = z;
            this.e.setClipToOutline(z);
        }
    }

    /* JADX INFO: renamed from: applyCompositingStrategy-Z1X6vPc, reason: not valid java name */
    private final void m3038applyCompositingStrategyZ1X6vPc(RenderNode renderNode, int i) {
        hn2.a aVar = hn2.b;
        if (hn2.m2210equalsimpl0(i, aVar.m2216getOffscreenke2Ky5w())) {
            renderNode.setUseCompositingLayer(true, this.g);
            renderNode.setHasOverlappingRendering(true);
        } else if (hn2.m2210equalsimpl0(i, aVar.m2215getModulateAlphake2Ky5w())) {
            renderNode.setUseCompositingLayer(false, this.g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint obtainLayerPaint() {
        Paint paint = this.g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.g = paint2;
        return paint2;
    }

    private final boolean requiresCompositingLayer() {
        return hn2.m2210equalsimpl0(mo630getCompositingStrategyke2Ky5w(), hn2.b.m2216getOffscreenke2Ky5w()) || requiresLayerPaint() || getRenderEffect() != null;
    }

    private final boolean requiresLayerPaint() {
        return (u31.m4591equalsimpl0(mo629getBlendMode0nO6VwU(), u31.b.m4622getSrcOver0nO6VwU()) && getColorFilter() == null) ? false : true;
    }

    private final void updateLayerProperties() {
        if (requiresCompositingLayer()) {
            m3038applyCompositingStrategyZ1X6vPc(this.e, hn2.b.m2216getOffscreenke2Ky5w());
        } else {
            m3038applyCompositingStrategyZ1X6vPc(this.e, mo630getCompositingStrategyke2Ky5w());
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @dza
    public Matrix calculateMatrix() {
        Matrix matrix = this.h;
        if (matrix == null) {
            matrix = new Matrix();
            this.h = matrix;
        }
        this.e.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void discardDisplayList() {
        this.e.discardDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void draw(@dza cp1 cp1Var) {
        bq.getNativeCanvas(cp1Var).drawRenderNode(this.e);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getAlpha() {
        return this.j;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo628getAmbientShadowColor0d7_KjU() {
        return this.s;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU */
    public int mo629getBlendMode0nO6VwU() {
        return this.k;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getCameraDistance() {
        return this.x;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean getClip() {
        return this.y;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public j92 getColorFilter() {
        return this.l;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getCompositingStrategy-ke2Ky5w */
    public int mo630getCompositingStrategyke2Ky5w() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean getHasDisplayList() {
        return this.e.hasDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getLayerId() {
        return this.e.getUniqueId();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getOwnerId() {
        return this.b;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getPivotOffset-F1C5BW0 */
    public long mo631getPivotOffsetF1C5BW0() {
        return this.m;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public mhd getRenderEffect() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationX() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationY() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationZ() {
        return this.w;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleX() {
        return this.n;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleY() {
        return this.o;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getShadowElevation() {
        return this.r;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU */
    public long mo632getSpotShadowColor0d7_KjU() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationX() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationY() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean isInvalidated() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void record(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var) {
        RecordingCanvas recordingCanvasBeginRecording = this.e.beginRecording();
        try {
            wp1 wp1Var = this.c;
            Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
            wp1Var.getAndroidCanvas().setInternalCanvas(recordingCanvasBeginRecording);
            aq androidCanvas = wp1Var.getAndroidCanvas();
            ph4 drawContext = this.d.getDrawContext();
            drawContext.setDensity(cz3Var);
            drawContext.setLayoutDirection(ti8Var);
            drawContext.setGraphicsLayer(gx6Var);
            drawContext.mo3855setSizeuvyYCjk(this.f);
            drawContext.setCanvas(androidCanvas);
            gm6Var.invoke(this.d);
            wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
            this.e.endRecording();
            setInvalidated(false);
        } catch (Throwable th) {
            this.e.endRecording();
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setAlpha(float f) {
        this.j = f;
        this.e.setAlpha(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA */
    public void mo633setAmbientShadowColor8_81llA(long j) {
        this.s = j;
        this.e.setAmbientShadowColor(p92.m3839toArgb8_81llA(j));
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setBlendMode-s9anfk8 */
    public void mo634setBlendModes9anfk8(int i) {
        this.k = i;
        obtainLayerPaint().setBlendMode(xp.m5231toAndroidBlendModes9anfk8(i));
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setCameraDistance(float f) {
        this.x = f;
        this.e.setCameraDistance(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setClip(boolean z) {
        this.y = z;
        applyClip();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setColorFilter(@k1b j92 j92Var) {
        this.l = j92Var;
        obtainLayerPaint().setColorFilter(j92Var != null ? iq.asAndroidColorFilter(j92Var) : null);
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setCompositingStrategy-Wpw9cng */
    public void mo635setCompositingStrategyWpw9cng(int i) {
        this.C = i;
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setInvalidated(boolean z) {
        this.D = z;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setOutline(@k1b Outline outline) {
        this.e.setOutline(outline);
        this.i = outline != null;
        applyClip();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setPivotOffset-k-4lQ0M */
    public void mo636setPivotOffsetk4lQ0M(long j) {
        this.m = j;
        if (oib.m3588isUnspecifiedk4lQ0M(j)) {
            this.e.resetPivot();
        } else {
            this.e.setPivotX(kib.m2899getXimpl(j));
            this.e.setPivotY(kib.m2900getYimpl(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setPosition-H0pRuoY */
    public void mo637setPositionH0pRuoY(int i, int i2, long j) {
        this.e.setPosition(i, i2, xu7.m5248getWidthimpl(j) + i, xu7.m5247getHeightimpl(j) + i2);
        this.f = yu7.m5556toSizeozmzZPI(j);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRenderEffect(@k1b mhd mhdVar) {
        this.B = mhdVar;
        if (Build.VERSION.SDK_INT >= 31) {
            ijd.a.setRenderEffect(this.e, mhdVar);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationX(float f) {
        this.u = f;
        this.e.setRotationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationY(float f) {
        this.v = f;
        this.e.setRotationY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationZ(float f) {
        this.w = f;
        this.e.setRotationZ(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleX(float f) {
        this.n = f;
        this.e.setScaleX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleY(float f) {
        this.o = f;
        this.e.setScaleY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setShadowElevation(float f) {
        this.r = f;
        this.e.setElevation(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA */
    public void mo638setSpotShadowColor8_81llA(long j) {
        this.t = j;
        this.e.setSpotShadowColor(p92.m3839toArgb8_81llA(j));
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationX(float f) {
        this.p = f;
        this.e.setTranslationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationY(float f) {
        this.q = f;
        this.e.setTranslationY(f);
    }

    public /* synthetic */ ky6(long j, wp1 wp1Var, up1 up1Var, int i, oo3 oo3Var) {
        this(j, (i & 2) != 0 ? new wp1() : wp1Var, (i & 4) != 0 ? new up1() : up1Var);
    }
}
