package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.layer.ViewLayer;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 4 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,562:1\n1#2:563\n47#3,3:564\n50#3,2:584\n47#3,5:586\n546#4,17:567\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n*L\n425#1:564,3\n425#1:584,2\n437#1:586,5\n426#1:567,17\n*E\n"})
public final class ly6 implements androidx.compose.ui.graphics.layer.a {

    @dza
    public static final b K = new b(null);
    public static final boolean L = !trf.a.isLockHardwareCanvasAvailable();

    @dza
    public static final Canvas M = new a();
    public float A;
    public float B;
    public float C;
    public float D;
    public long E;
    public long F;
    public float G;
    public float H;
    public float I;

    @k1b
    public mhd J;

    @dza
    public final DrawChildContainer b;
    public final long c;

    @dza
    public final wp1 d;

    @dza
    public final ViewLayer e;
    public final Resources f;

    @dza
    public final Rect g;

    @k1b
    public Paint h;

    @k1b
    public final Picture i;

    @k1b
    public final up1 j;

    @k1b
    public final wp1 k;
    public int l;
    public int m;
    public long n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final long s;
    public int t;

    @k1b
    public j92 u;
    public int v;
    public float w;
    public boolean x;
    public long y;
    public float z;

    public static final class a extends Canvas {
        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public final boolean getMayRenderInSoftware() {
            return ly6.L;
        }

        @dza
        public final Canvas getPlaceholderCanvas() {
            return ly6.M;
        }

        private b() {
        }
    }

    public ly6(@dza DrawChildContainer drawChildContainer, long j, @dza wp1 wp1Var, @dza up1 up1Var) {
        this.b = drawChildContainer;
        this.c = j;
        this.d = wp1Var;
        ViewLayer viewLayer = new ViewLayer(drawChildContainer, wp1Var, up1Var);
        this.e = viewLayer;
        this.f = drawChildContainer.getResources();
        this.g = new Rect();
        boolean z = L;
        this.i = z ? new Picture() : null;
        this.j = z ? new up1() : null;
        this.k = z ? new wp1() : null;
        drawChildContainer.addView(viewLayer);
        viewLayer.setClipBounds(null);
        this.n = xu7.b.m5253getZeroYbymL2g();
        this.p = true;
        this.s = View.generateViewId();
        this.t = u31.b.m4622getSrcOver0nO6VwU();
        this.v = hn2.b.m2214getAutoke2Ky5w();
        this.w = 1.0f;
        this.y = kib.b.m2915getZeroF1C5BW0();
        this.z = 1.0f;
        this.A = 1.0f;
        e92.a aVar = e92.b;
        this.E = aVar.m1610getBlack0d7_KjU();
        this.F = aVar.m1610getBlack0d7_KjU();
    }

    /* JADX INFO: renamed from: applyCompositingLayer-Wpw9cng, reason: not valid java name */
    private final void m3201applyCompositingLayerWpw9cng(int i) {
        ViewLayer viewLayer = this.e;
        hn2.a aVar = hn2.b;
        boolean z = true;
        if (hn2.m2210equalsimpl0(i, aVar.m2216getOffscreenke2Ky5w())) {
            this.e.setLayerType(2, this.h);
        } else if (hn2.m2210equalsimpl0(i, aVar.m2215getModulateAlphake2Ky5w())) {
            this.e.setLayerType(0, this.h);
            z = false;
        } else {
            this.e.setLayerType(0, this.h);
        }
        viewLayer.setCanUseCompositingLayer$ui_graphics_release(z);
    }

    private final Paint obtainLayerPaint() {
        Paint paint = this.h;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.h = paint2;
        return paint2;
    }

    private final void recordDrawingOperations() {
        try {
            wp1 wp1Var = this.d;
            Canvas canvas = M;
            Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
            wp1Var.getAndroidCanvas().setInternalCanvas(canvas);
            aq androidCanvas = wp1Var.getAndroidCanvas();
            DrawChildContainer drawChildContainer = this.b;
            ViewLayer viewLayer = this.e;
            drawChildContainer.drawChild$ui_graphics_release(androidCanvas, viewLayer, viewLayer.getDrawingTime());
            wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
        } catch (Throwable unused) {
        }
    }

    private final boolean requiresCompositingLayer() {
        return hn2.m2210equalsimpl0(mo630getCompositingStrategyke2Ky5w(), hn2.b.m2216getOffscreenke2Ky5w()) || requiresLayerPaint();
    }

    private final boolean requiresLayerPaint() {
        return (u31.m4591equalsimpl0(mo629getBlendMode0nO6VwU(), u31.b.m4622getSrcOver0nO6VwU()) && getColorFilter() == null) ? false : true;
    }

    private final void updateClipBounds() {
        Rect rect;
        if (this.o) {
            ViewLayer viewLayer = this.e;
            if (!getClip() || this.q) {
                rect = null;
            } else {
                rect = this.g;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.e.getWidth();
                rect.bottom = this.e.getHeight();
            }
            viewLayer.setClipBounds(rect);
        }
    }

    private final void updateLayerProperties() {
        if (requiresCompositingLayer()) {
            m3201applyCompositingLayerWpw9cng(hn2.b.m2216getOffscreenke2Ky5w());
        } else {
            m3201applyCompositingLayerWpw9cng(mo630getCompositingStrategyke2Ky5w());
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @dza
    public Matrix calculateMatrix() {
        return this.e.getMatrix();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void discardDisplayList() {
        this.b.removeViewInLayout(this.e);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void draw(@dza cp1 cp1Var) {
        updateClipBounds();
        Canvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        if (nativeCanvas.isHardwareAccelerated()) {
            DrawChildContainer drawChildContainer = this.b;
            ViewLayer viewLayer = this.e;
            drawChildContainer.drawChild$ui_graphics_release(cp1Var, viewLayer, viewLayer.getDrawingTime());
        } else {
            Picture picture = this.i;
            if (picture != null) {
                nativeCanvas.drawPicture(picture);
            }
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getAlpha() {
        return this.w;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo628getAmbientShadowColor0d7_KjU() {
        return this.E;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU */
    public int mo629getBlendMode0nO6VwU() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getCameraDistance() {
        return this.e.getCameraDistance() / this.f.getDisplayMetrics().densityDpi;
    }

    @dza
    public final wp1 getCanvasHolder() {
        return this.d;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean getClip() {
        return this.r || this.e.getClipToOutline();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public j92 getColorFilter() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getCompositingStrategy-ke2Ky5w */
    public int mo630getCompositingStrategyke2Ky5w() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getLayerId() {
        return this.s;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getOwnerId() {
        return this.c;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getPivotOffset-F1C5BW0 */
    public long mo631getPivotOffsetF1C5BW0() {
        return this.y;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public mhd getRenderEffect() {
        return this.J;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationX() {
        return this.G;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationY() {
        return this.H;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationZ() {
        return this.I;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleX() {
        return this.z;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleY() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getShadowElevation() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU */
    public long mo632getSpotShadowColor0d7_KjU() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationX() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationY() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean isInvalidated() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void record(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var) {
        if (this.e.getParent() == null) {
            this.b.addView(this.e);
        }
        this.e.setDrawParams(cz3Var, ti8Var, gx6Var, gm6Var);
        if (this.e.isAttachedToWindow()) {
            this.e.setVisibility(4);
            this.e.setVisibility(0);
            recordDrawingOperations();
            Picture picture = this.i;
            if (picture != null) {
                Canvas canvasBeginRecording = picture.beginRecording(xu7.m5248getWidthimpl(this.n), xu7.m5247getHeightimpl(this.n));
                try {
                    wp1 wp1Var = this.k;
                    if (wp1Var != null) {
                        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
                        wp1Var.getAndroidCanvas().setInternalCanvas(canvasBeginRecording);
                        aq androidCanvas = wp1Var.getAndroidCanvas();
                        up1 up1Var = this.j;
                        if (up1Var != null) {
                            long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.n);
                            up1.a drawParams = up1Var.getDrawParams();
                            cz3 cz3VarComponent1 = drawParams.component1();
                            ti8 ti8VarComponent2 = drawParams.component2();
                            cp1 cp1VarComponent3 = drawParams.component3();
                            long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
                            up1.a drawParams2 = up1Var.getDrawParams();
                            drawParams2.setDensity(cz3Var);
                            drawParams2.setLayoutDirection(ti8Var);
                            drawParams2.setCanvas(androidCanvas);
                            drawParams2.m4691setSizeuvyYCjk(jM5556toSizeozmzZPI);
                            androidCanvas.save();
                            gm6Var.invoke(up1Var);
                            androidCanvas.restore();
                            up1.a drawParams3 = up1Var.getDrawParams();
                            drawParams3.setDensity(cz3VarComponent1);
                            drawParams3.setLayoutDirection(ti8VarComponent2);
                            drawParams3.setCanvas(cp1VarComponent3);
                            drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
                        }
                        wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
                        u1h u1hVar = u1h.a;
                    }
                } finally {
                    picture.endRecording();
                }
            }
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setAlpha(float f) {
        this.w = f;
        this.e.setAlpha(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA */
    public void mo633setAmbientShadowColor8_81llA(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.E = j;
            fhh.a.setOutlineAmbientShadowColor(this.e, p92.m3839toArgb8_81llA(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setBlendMode-s9anfk8 */
    public void mo634setBlendModes9anfk8(int i) {
        this.t = i;
        obtainLayerPaint().setXfermode(new PorterDuffXfermode(xp.m5232toPorterDuffModes9anfk8(i)));
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setCameraDistance(float f) {
        this.e.setCameraDistance(f * this.f.getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setClip(boolean z) {
        boolean z2 = false;
        this.r = z && !this.q;
        this.o = true;
        ViewLayer viewLayer = this.e;
        if (z && this.q) {
            z2 = true;
        }
        viewLayer.setClipToOutline(z2);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setColorFilter(@k1b j92 j92Var) {
        this.u = j92Var;
        obtainLayerPaint().setColorFilter(j92Var != null ? iq.asAndroidColorFilter(j92Var) : null);
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setCompositingStrategy-Wpw9cng */
    public void mo635setCompositingStrategyWpw9cng(int i) {
        this.v = i;
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setInvalidated(boolean z) {
        this.p = z;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setOutline(@k1b Outline outline) {
        boolean layerOutline = this.e.setLayerOutline(outline);
        if (getClip() && outline != null) {
            this.e.setClipToOutline(true);
            if (this.r) {
                this.r = false;
                this.o = true;
            }
        }
        this.q = outline != null;
        if (layerOutline) {
            return;
        }
        this.e.invalidate();
        recordDrawingOperations();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setPivotOffset-k-4lQ0M */
    public void mo636setPivotOffsetk4lQ0M(long j) {
        this.y = j;
        if (!oib.m3588isUnspecifiedk4lQ0M(j)) {
            this.x = false;
            this.e.setPivotX(kib.m2899getXimpl(j));
            this.e.setPivotY(kib.m2900getYimpl(j));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                fhh.a.resetPivot(this.e);
                return;
            }
            this.x = true;
            this.e.setPivotX(xu7.m5248getWidthimpl(this.n) / 2.0f);
            this.e.setPivotY(xu7.m5247getHeightimpl(this.n) / 2.0f);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setPosition-H0pRuoY */
    public void mo637setPositionH0pRuoY(int i, int i2, long j) {
        if (xu7.m5246equalsimpl0(this.n, j)) {
            int i3 = this.l;
            if (i3 != i) {
                this.e.offsetLeftAndRight(i - i3);
            }
            int i4 = this.m;
            if (i4 != i2) {
                this.e.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (getClip()) {
                this.o = true;
            }
            this.e.layout(i, i2, xu7.m5248getWidthimpl(j) + i, xu7.m5247getHeightimpl(j) + i2);
            this.n = j;
            if (this.x) {
                this.e.setPivotX(xu7.m5248getWidthimpl(j) / 2.0f);
                this.e.setPivotY(xu7.m5247getHeightimpl(j) / 2.0f);
            }
        }
        this.l = i;
        this.m = i2;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRenderEffect(@k1b mhd mhdVar) {
        this.J = mhdVar;
        if (Build.VERSION.SDK_INT >= 31) {
            ihh.a.setRenderEffect(this.e, mhdVar);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationX(float f) {
        this.G = f;
        this.e.setRotationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationY(float f) {
        this.H = f;
        this.e.setRotationY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationZ(float f) {
        this.I = f;
        this.e.setRotation(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleX(float f) {
        this.z = f;
        this.e.setScaleX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleY(float f) {
        this.A = f;
        this.e.setScaleY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setShadowElevation(float f) {
        this.D = f;
        this.e.setElevation(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA */
    public void mo638setSpotShadowColor8_81llA(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.F = j;
            fhh.a.setOutlineSpotShadowColor(this.e, p92.m3839toArgb8_81llA(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationX(float f) {
        this.B = f;
        this.e.setTranslationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationY(float f) {
        this.C = f;
        this.e.setTranslationY(f);
    }

    public /* synthetic */ ly6(DrawChildContainer drawChildContainer, long j, wp1 wp1Var, up1 up1Var, int i, oo3 oo3Var) {
        this(drawChildContainer, j, (i & 4) != 0 ? new wp1() : wp1Var, (i & 8) != 0 ? new up1() : up1Var);
    }
}
