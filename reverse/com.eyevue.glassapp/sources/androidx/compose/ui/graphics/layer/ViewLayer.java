package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import defpackage.aq;
import defpackage.c4f;
import defpackage.cp1;
import defpackage.cz3;
import defpackage.dza;
import defpackage.gm6;
import defpackage.gx6;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.ph4;
import defpackage.qh4;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.up1;
import defpackage.wh4;
import defpackage.wp1;
import defpackage.yrb;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/ViewLayer\n+ 2 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,562:1\n47#2,3:563\n50#2,2:592\n329#3,26:566\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/ViewLayer\n*L\n122#1:563,3\n122#1:592,2\n123#1:566,26\n*E\n"})
public final class ViewLayer extends View {

    @dza
    public static final b L = new b(null);

    @dza
    public static final ViewOutlineProvider M = new a();

    @dza
    public ti8 C;

    @dza
    public gm6<? super wh4, u1h> F;

    @k1b
    public gx6 H;

    @dza
    public final View a;

    @dza
    public final wp1 b;

    @dza
    public final up1 c;
    public boolean d;

    @k1b
    public Outline e;
    public boolean f;

    @dza
    public cz3 m;

    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@k1b View view, @dza Outline outline) {
            Outline outline2;
            if (!(view instanceof ViewLayer) || (outline2 = ((ViewLayer) view).e) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final ViewOutlineProvider getLayerOutlineProvider$ui_graphics_release() {
            return ViewLayer.M;
        }

        private b() {
        }
    }

    public /* synthetic */ ViewLayer(View view, wp1 wp1Var, up1 up1Var, int i, oo3 oo3Var) {
        this(view, (i & 2) != 0 ? new wp1() : wp1Var, (i & 4) != 0 ? new up1() : up1Var);
    }

    @Override // android.view.View
    public void dispatchDraw(@dza Canvas canvas) {
        wp1 wp1Var = this.b;
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas(canvas);
        aq androidCanvas = wp1Var.getAndroidCanvas();
        up1 up1Var = this.c;
        cz3 cz3Var = this.m;
        ti8 ti8Var = this.C;
        long jSize = c4f.Size(getWidth(), getHeight());
        gx6 gx6Var = this.H;
        gm6<? super wh4, u1h> gm6Var = this.F;
        cz3 density = up1Var.getDrawContext().getDensity();
        ti8 layoutDirection = up1Var.getDrawContext().getLayoutDirection();
        cp1 canvas2 = up1Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = up1Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = up1Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = up1Var.getDrawContext();
        drawContext.setDensity(cz3Var);
        drawContext.setLayoutDirection(ti8Var);
        drawContext.setCanvas(androidCanvas);
        drawContext.mo3855setSizeuvyYCjk(jSize);
        drawContext.setGraphicsLayer(gx6Var);
        androidCanvas.save();
        try {
            gm6Var.invoke(up1Var);
            androidCanvas.restore();
            ph4 drawContext2 = up1Var.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection);
            drawContext2.setCanvas(canvas2);
            drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
            wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
            this.d = false;
        } catch (Throwable th) {
            androidCanvas.restore();
            ph4 drawContext3 = up1Var.getDrawContext();
            drawContext3.setDensity(density);
            drawContext3.setLayoutDirection(layoutDirection);
            drawContext3.setCanvas(canvas2);
            drawContext3.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext3.setGraphicsLayer(graphicsLayer);
            throw th;
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f;
    }

    @dza
    public final wp1 getCanvasHolder() {
        return this.b;
    }

    @dza
    public final View getOwnerView() {
        return this.a;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.d) {
            return;
        }
        this.d = true;
        super.invalidate();
    }

    public final boolean isInvalidated() {
        return this.d;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z) {
        if (this.f != z) {
            this.f = z;
            invalidate();
        }
    }

    public final void setDrawParams(@dza cz3 cz3Var, @dza ti8 ti8Var, @k1b gx6 gx6Var, @dza gm6<? super wh4, u1h> gm6Var) {
        this.m = cz3Var;
        this.C = ti8Var;
        this.F = gm6Var;
        this.H = gx6Var;
    }

    public final void setInvalidated(boolean z) {
        this.d = z;
    }

    public final boolean setLayerOutline(@k1b Outline outline) {
        this.e = outline;
        return yrb.a.rebuildOutline(this);
    }

    public ViewLayer(@dza View view, @dza wp1 wp1Var, @dza up1 up1Var) {
        super(view.getContext());
        this.a = view;
        this.b = wp1Var;
        this.c = up1Var;
        setOutlineProvider(M);
        this.f = true;
        this.m = qh4.getDefaultDensity();
        this.C = ti8.Ltr;
        this.F = androidx.compose.ui.graphics.layer.a.a.getDefaultDrawBlock();
        setWillNotDraw(false);
        setClipBounds(null);
    }
}
