package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsLayerV23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,418:1\n1#2:419\n47#3,3:420\n50#3,2:449\n329#4,26:423\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n*L\n315#1:420,3\n315#1:449,2\n316#1:423,26\n*E\n"})
@smd(23)
public final class lx6 implements androidx.compose.ui.graphics.layer.a {
    public static boolean H;
    public boolean A;
    public boolean B;
    public boolean C;

    @k1b
    public mhd D;
    public boolean E;
    public final long F;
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
    public int j;
    public int k;

    @k1b
    public j92 l;
    public float m;
    public boolean n;
    public long o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public long u;
    public long v;
    public float w;
    public float x;
    public float y;
    public float z;

    @dza
    public static final a G = new a(null);

    @dza
    public static final AtomicBoolean I = new AtomicBoolean(true);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean getTestFailCreateRenderNode$ui_graphics_release() {
            return lx6.H;
        }

        public final void setTestFailCreateRenderNode$ui_graphics_release(boolean z) {
            lx6.H = z;
        }

        private a() {
        }
    }

    public lx6(@dza View view, long j, @dza wp1 wp1Var, @dza up1 up1Var) {
        this.b = j;
        this.c = wp1Var;
        this.d = up1Var;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.e = renderNodeCreate;
        this.f = xu7.b.m5253getZeroYbymL2g();
        if (I.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            verifyShadowColorProperties(renderNodeCreate);
            discardDisplayListInternal$ui_graphics_release();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (H) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        hn2.a aVar = hn2.b;
        m3188applyCompositingStrategyWpw9cng(aVar.m2214getAutoke2Ky5w());
        this.j = aVar.m2214getAutoke2Ky5w();
        this.k = u31.b.m4622getSrcOver0nO6VwU();
        this.m = 1.0f;
        this.o = kib.b.m2914getUnspecifiedF1C5BW0();
        this.p = 1.0f;
        this.q = 1.0f;
        e92.a aVar2 = e92.b;
        this.u = aVar2.m1610getBlack0d7_KjU();
        this.v = aVar2.m1610getBlack0d7_KjU();
        this.z = 8.0f;
        this.E = true;
    }

    private final void applyClip() {
        boolean z = false;
        boolean z2 = getClip() && !this.i;
        if (getClip() && this.i) {
            z = true;
        }
        if (z2 != this.B) {
            this.B = z2;
            this.e.setClipToBounds(z2);
        }
        if (z != this.C) {
            this.C = z;
            this.e.setClipToOutline(z);
        }
    }

    /* JADX INFO: renamed from: applyCompositingStrategy-Wpw9cng, reason: not valid java name */
    private final void m3188applyCompositingStrategyWpw9cng(int i) {
        RenderNode renderNode = this.e;
        hn2.a aVar = hn2.b;
        if (hn2.m2210equalsimpl0(i, aVar.m2216getOffscreenke2Ky5w())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.g);
            renderNode.setHasOverlappingRendering(true);
        } else if (hn2.m2210equalsimpl0(i, aVar.m2215getModulateAlphake2Ky5w())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.g);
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
        return (!hn2.m2210equalsimpl0(mo630getCompositingStrategyke2Ky5w(), hn2.b.m2216getOffscreenke2Ky5w()) && u31.m4591equalsimpl0(mo629getBlendMode0nO6VwU(), u31.b.m4622getSrcOver0nO6VwU()) && getColorFilter() == null) ? false : true;
    }

    private final void updateLayerProperties() {
        if (requiresCompositingLayer()) {
            m3188applyCompositingStrategyWpw9cng(hn2.b.m2216getOffscreenke2Ky5w());
        } else {
            m3188applyCompositingStrategyWpw9cng(mo630getCompositingStrategyke2Ky5w());
        }
    }

    private final void verifyShadowColorProperties(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            hjd hjdVar = hjd.a;
            hjdVar.setAmbientShadowColor(renderNode, hjdVar.getAmbientShadowColor(renderNode));
            hjdVar.setSpotShadowColor(renderNode, hjdVar.getSpotShadowColor(renderNode));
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
        discardDisplayListInternal$ui_graphics_release();
    }

    public final void discardDisplayListInternal$ui_graphics_release() {
        fjd.a.discardDisplayList(this.e);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void draw(@dza cp1 cp1Var) {
        DisplayListCanvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        t08.checkNotNull(nativeCanvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        nativeCanvas.drawRenderNode(this.e);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getAlpha() {
        return this.m;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo628getAmbientShadowColor0d7_KjU() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU */
    public int mo629getBlendMode0nO6VwU() {
        return this.k;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getCameraDistance() {
        return this.z;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean getClip() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public j92 getColorFilter() {
        return this.l;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getCompositingStrategy-ke2Ky5w */
    public int mo630getCompositingStrategyke2Ky5w() {
        return this.j;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean getHasDisplayList() {
        return this.e.isValid();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getLayerId() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public long getOwnerId() {
        return this.b;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getPivotOffset-F1C5BW0 */
    public long mo631getPivotOffsetF1C5BW0() {
        return this.o;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    @k1b
    public mhd getRenderEffect() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationX() {
        return this.w;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationY() {
        return this.x;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getRotationZ() {
        return this.y;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleX() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getScaleY() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getShadowElevation() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU */
    public long mo632getSpotShadowColor0d7_KjU() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationX() {
        return this.r;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public float getTranslationY() {
        return this.s;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public boolean isInvalidated() {
        return this.E;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void record(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var) {
        Canvas canvasStart = this.e.start(xu7.m5248getWidthimpl(this.f), xu7.m5247getHeightimpl(this.f));
        try {
            wp1 wp1Var = this.c;
            Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
            wp1Var.getAndroidCanvas().setInternalCanvas(canvasStart);
            aq androidCanvas = wp1Var.getAndroidCanvas();
            up1 up1Var = this.d;
            long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(this.f);
            cz3 density = up1Var.getDrawContext().getDensity();
            ti8 layoutDirection = up1Var.getDrawContext().getLayoutDirection();
            cp1 canvas = up1Var.getDrawContext().getCanvas();
            long jMo3854getSizeNHjbRc = up1Var.getDrawContext().mo3854getSizeNHjbRc();
            gx6 graphicsLayer = up1Var.getDrawContext().getGraphicsLayer();
            ph4 drawContext = up1Var.getDrawContext();
            drawContext.setDensity(cz3Var);
            drawContext.setLayoutDirection(ti8Var);
            drawContext.setCanvas(androidCanvas);
            drawContext.mo3855setSizeuvyYCjk(jM5556toSizeozmzZPI);
            drawContext.setGraphicsLayer(gx6Var);
            androidCanvas.save();
            try {
                gm6Var.invoke(up1Var);
                androidCanvas.restore();
                ph4 drawContext2 = up1Var.getDrawContext();
                drawContext2.setDensity(density);
                drawContext2.setLayoutDirection(layoutDirection);
                drawContext2.setCanvas(canvas);
                drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext2.setGraphicsLayer(graphicsLayer);
                wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
                this.e.end(canvasStart);
                setInvalidated(false);
            } catch (Throwable th) {
                androidCanvas.restore();
                ph4 drawContext3 = up1Var.getDrawContext();
                drawContext3.setDensity(density);
                drawContext3.setLayoutDirection(layoutDirection);
                drawContext3.setCanvas(canvas);
                drawContext3.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext3.setGraphicsLayer(graphicsLayer);
                throw th;
            }
        } catch (Throwable th2) {
            this.e.end(canvasStart);
            throw th2;
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setAlpha(float f) {
        this.m = f;
        this.e.setAlpha(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA */
    public void mo633setAmbientShadowColor8_81llA(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.u = j;
            hjd.a.setAmbientShadowColor(this.e, p92.m3839toArgb8_81llA(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setBlendMode-s9anfk8 */
    public void mo634setBlendModes9anfk8(int i) {
        if (u31.m4591equalsimpl0(this.k, i)) {
            return;
        }
        this.k = i;
        obtainLayerPaint().setXfermode(new PorterDuffXfermode(xp.m5232toPorterDuffModes9anfk8(i)));
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setCameraDistance(float f) {
        this.z = f;
        this.e.setCameraDistance(-f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setClip(boolean z) {
        this.A = z;
        applyClip();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setColorFilter(@k1b j92 j92Var) {
        this.l = j92Var;
        if (j92Var == null) {
            updateLayerProperties();
            return;
        }
        m3188applyCompositingStrategyWpw9cng(hn2.b.m2216getOffscreenke2Ky5w());
        RenderNode renderNode = this.e;
        Paint paintObtainLayerPaint = obtainLayerPaint();
        paintObtainLayerPaint.setColorFilter(iq.asAndroidColorFilter(j92Var));
        renderNode.setLayerPaint(paintObtainLayerPaint);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setCompositingStrategy-Wpw9cng */
    public void mo635setCompositingStrategyWpw9cng(int i) {
        this.j = i;
        updateLayerProperties();
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setInvalidated(boolean z) {
        this.E = z;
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
        this.o = j;
        if (oib.m3588isUnspecifiedk4lQ0M(j)) {
            this.n = true;
            this.e.setPivotX(xu7.m5248getWidthimpl(this.f) / 2.0f);
            this.e.setPivotY(xu7.m5247getHeightimpl(this.f) / 2.0f);
        } else {
            this.n = false;
            this.e.setPivotX(kib.m2899getXimpl(j));
            this.e.setPivotY(kib.m2900getYimpl(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setPosition-H0pRuoY */
    public void mo637setPositionH0pRuoY(int i, int i2, long j) {
        this.e.setLeftTopRightBottom(i, i2, xu7.m5248getWidthimpl(j) + i, xu7.m5247getHeightimpl(j) + i2);
        if (xu7.m5246equalsimpl0(this.f, j)) {
            return;
        }
        if (this.n) {
            this.e.setPivotX(xu7.m5248getWidthimpl(j) / 2.0f);
            this.e.setPivotY(xu7.m5247getHeightimpl(j) / 2.0f);
        }
        this.f = j;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRenderEffect(@k1b mhd mhdVar) {
        this.D = mhdVar;
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationX(float f) {
        this.w = f;
        this.e.setRotationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationY(float f) {
        this.x = f;
        this.e.setRotationY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setRotationZ(float f) {
        this.y = f;
        this.e.setRotation(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleX(float f) {
        this.p = f;
        this.e.setScaleX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setScaleY(float f) {
        this.q = f;
        this.e.setScaleY(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setShadowElevation(float f) {
        this.t = f;
        this.e.setElevation(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA */
    public void mo638setSpotShadowColor8_81llA(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            hjd.a.setSpotShadowColor(this.e, p92.m3839toArgb8_81llA(j));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationX(float f) {
        this.r = f;
        this.e.setTranslationX(f);
    }

    @Override // androidx.compose.ui.graphics.layer.a
    public void setTranslationY(float f) {
        this.s = f;
        this.e.setTranslationY(f);
    }

    public /* synthetic */ lx6(View view, long j, wp1 wp1Var, up1 up1Var, int i, oo3 oo3Var) {
        this(view, j, (i & 4) != 0 ? new wp1() : wp1Var, (i & 8) != 0 ? new up1() : up1Var);
    }
}
