package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRenderNodeApi23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n+ 2 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,417:1\n47#2,5:418\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n*L\n275#1:418,5\n*E\n"})
@smd(23)
@ddf(parameters = 0)
public final class whd implements j24 {
    public static boolean l;

    @dza
    public final AndroidComposeView a;

    @dza
    public final RenderNode b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    @k1b
    public mhd h;
    public boolean i;

    @dza
    public static final a j = new a(null);
    public static final int k = 8;
    public static boolean m = true;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean getTestFailCreateRenderNode$ui_release() {
            return whd.l;
        }

        public final void setTestFailCreateRenderNode$ui_release(boolean z) {
            whd.l = z;
        }

        private a() {
        }
    }

    public whd(@dza AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.b = renderNodeCreate;
        this.c = androidx.compose.ui.graphics.a.b.m547getAutoNrFUSI();
        if (m) {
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
            discardDisplayListInternal();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            m = false;
        }
        if (l) {
            throw new NoClassDefFoundError();
        }
    }

    private final void discardDisplayListInternal() {
        ejd.a.discardDisplayList(this.b);
    }

    private final void verifyShadowColorProperties(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            gjd gjdVar = gjd.a;
            gjdVar.setAmbientShadowColor(renderNode, gjdVar.getAmbientShadowColor(renderNode));
            gjdVar.setSpotShadowColor(renderNode, gjdVar.getSpotShadowColor(renderNode));
        }
    }

    @Override // defpackage.j24
    public void discardDisplayList() {
        discardDisplayListInternal();
    }

    @Override // defpackage.j24
    public void drawInto(@dza Canvas canvas) {
        t08.checkNotNull(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas) canvas).drawRenderNode(this.b);
    }

    @Override // defpackage.j24
    @dza
    public k24 dumpRenderNodeData() {
        return new k24(0L, 0, 0, 0, 0, 0, 0, this.b.getScaleX(), this.b.getScaleY(), this.b.getTranslationX(), this.b.getTranslationY(), this.b.getElevation(), getAmbientShadowColor(), getSpotShadowColor(), this.b.getRotation(), this.b.getRotationX(), this.b.getRotationY(), this.b.getCameraDistance(), this.b.getPivotX(), this.b.getPivotY(), this.b.getClipToOutline(), getClipToBounds(), this.b.getAlpha(), getRenderEffect(), this.c, null);
    }

    @Override // defpackage.j24
    public float getAlpha() {
        return this.b.getAlpha();
    }

    @Override // defpackage.j24
    public int getAmbientShadowColor() {
        if (Build.VERSION.SDK_INT >= 28) {
            return gjd.a.getAmbientShadowColor(this.b);
        }
        return -16777216;
    }

    @Override // defpackage.j24
    public int getBottom() {
        return this.g;
    }

    @Override // defpackage.j24
    public float getCameraDistance() {
        return -this.b.getCameraDistance();
    }

    @Override // defpackage.j24
    public boolean getClipToBounds() {
        return this.i;
    }

    @Override // defpackage.j24
    public boolean getClipToOutline() {
        return this.b.getClipToOutline();
    }

    @Override // defpackage.j24
    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI */
    public int mo2410getCompositingStrategyNrFUSI() {
        return this.c;
    }

    @Override // defpackage.j24
    public float getElevation() {
        return this.b.getElevation();
    }

    @Override // defpackage.j24
    public boolean getHasDisplayList() {
        return this.b.isValid();
    }

    @Override // defpackage.j24
    public int getHeight() {
        return getBottom() - getTop();
    }

    @Override // defpackage.j24
    public void getInverseMatrix(@dza Matrix matrix) {
        this.b.getInverseMatrix(matrix);
    }

    public final int getLayerType$ui_release() {
        return androidx.compose.ui.graphics.a.m543equalsimpl0(this.c, androidx.compose.ui.graphics.a.b.m549getOffscreenNrFUSI()) ? 2 : 0;
    }

    @Override // defpackage.j24
    public int getLeft() {
        return this.d;
    }

    @Override // defpackage.j24
    public void getMatrix(@dza Matrix matrix) {
        this.b.getMatrix(matrix);
    }

    @dza
    public final AndroidComposeView getOwnerView() {
        return this.a;
    }

    @Override // defpackage.j24
    public float getPivotX() {
        return this.b.getPivotX();
    }

    @Override // defpackage.j24
    public float getPivotY() {
        return this.b.getPivotY();
    }

    @Override // defpackage.j24
    @k1b
    public mhd getRenderEffect() {
        return this.h;
    }

    @Override // defpackage.j24
    public int getRight() {
        return this.f;
    }

    @Override // defpackage.j24
    public float getRotationX() {
        return this.b.getRotationX();
    }

    @Override // defpackage.j24
    public float getRotationY() {
        return this.b.getRotationY();
    }

    @Override // defpackage.j24
    public float getRotationZ() {
        return this.b.getRotation();
    }

    @Override // defpackage.j24
    public float getScaleX() {
        return this.b.getScaleX();
    }

    @Override // defpackage.j24
    public float getScaleY() {
        return this.b.getScaleY();
    }

    @Override // defpackage.j24
    public int getSpotShadowColor() {
        if (Build.VERSION.SDK_INT >= 28) {
            return gjd.a.getSpotShadowColor(this.b);
        }
        return -16777216;
    }

    @Override // defpackage.j24
    public int getTop() {
        return this.e;
    }

    @Override // defpackage.j24
    public float getTranslationX() {
        return this.b.getTranslationX();
    }

    @Override // defpackage.j24
    public float getTranslationY() {
        return this.b.getTranslationY();
    }

    @Override // defpackage.j24
    public long getUniqueId() {
        return 0L;
    }

    @Override // defpackage.j24
    public int getWidth() {
        return getRight() - getLeft();
    }

    public final boolean hasOverlappingRendering$ui_release() {
        return this.b.hasOverlappingRendering();
    }

    @Override // defpackage.j24
    public void offsetLeftAndRight(int i) {
        setLeft(getLeft() + i);
        setRight(getRight() + i);
        this.b.offsetLeftAndRight(i);
    }

    @Override // defpackage.j24
    public void offsetTopAndBottom(int i) {
        setTop(getTop() + i);
        setBottom(getBottom() + i);
        this.b.offsetTopAndBottom(i);
    }

    @Override // defpackage.j24
    public void record(@dza wp1 wp1Var, @k1b w1c w1cVar, @dza gm6<? super cp1, u1h> gm6Var) {
        DisplayListCanvas displayListCanvasStart = this.b.start(getWidth(), getHeight());
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas((Canvas) displayListCanvasStart);
        aq androidCanvas = wp1Var.getAndroidCanvas();
        if (w1cVar != null) {
            androidCanvas.save();
            cp1.m1064clipPathmtrdDE$default(androidCanvas, w1cVar, 0, 2, null);
        }
        gm6Var.invoke(androidCanvas);
        if (w1cVar != null) {
            androidCanvas.restore();
        }
        wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
        this.b.end(displayListCanvasStart);
    }

    @Override // defpackage.j24
    public void setAlpha(float f) {
        this.b.setAlpha(f);
    }

    @Override // defpackage.j24
    public void setAmbientShadowColor(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            gjd.a.setAmbientShadowColor(this.b, i);
        }
    }

    public void setBottom(int i) {
        this.g = i;
    }

    @Override // defpackage.j24
    public void setCameraDistance(float f) {
        this.b.setCameraDistance(-f);
    }

    @Override // defpackage.j24
    public void setClipToBounds(boolean z) {
        this.i = z;
        this.b.setClipToBounds(z);
    }

    @Override // defpackage.j24
    public void setClipToOutline(boolean z) {
        this.b.setClipToOutline(z);
    }

    @Override // defpackage.j24
    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE */
    public void mo2411setCompositingStrategyaDBOjCE(int i) {
        androidx.compose.ui.graphics.a.C0099a c0099a = androidx.compose.ui.graphics.a.b;
        if (androidx.compose.ui.graphics.a.m543equalsimpl0(i, c0099a.m549getOffscreenNrFUSI())) {
            this.b.setLayerType(2);
            this.b.setHasOverlappingRendering(true);
        } else if (androidx.compose.ui.graphics.a.m543equalsimpl0(i, c0099a.m548getModulateAlphaNrFUSI())) {
            this.b.setLayerType(0);
            this.b.setHasOverlappingRendering(false);
        } else {
            this.b.setLayerType(0);
            this.b.setHasOverlappingRendering(true);
        }
        this.c = i;
    }

    @Override // defpackage.j24
    public void setElevation(float f) {
        this.b.setElevation(f);
    }

    @Override // defpackage.j24
    public boolean setHasOverlappingRendering(boolean z) {
        return this.b.setHasOverlappingRendering(z);
    }

    public void setLeft(int i) {
        this.d = i;
    }

    @Override // defpackage.j24
    public void setOutline(@k1b Outline outline) {
        this.b.setOutline(outline);
    }

    @Override // defpackage.j24
    public void setPivotX(float f) {
        this.b.setPivotX(f);
    }

    @Override // defpackage.j24
    public void setPivotY(float f) {
        this.b.setPivotY(f);
    }

    @Override // defpackage.j24
    public boolean setPosition(int i, int i2, int i3, int i4) {
        setLeft(i);
        setTop(i2);
        setRight(i3);
        setBottom(i4);
        return this.b.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.j24
    public void setRenderEffect(@k1b mhd mhdVar) {
        this.h = mhdVar;
    }

    public void setRight(int i) {
        this.f = i;
    }

    @Override // defpackage.j24
    public void setRotationX(float f) {
        this.b.setRotationX(f);
    }

    @Override // defpackage.j24
    public void setRotationY(float f) {
        this.b.setRotationY(f);
    }

    @Override // defpackage.j24
    public void setRotationZ(float f) {
        this.b.setRotation(f);
    }

    @Override // defpackage.j24
    public void setScaleX(float f) {
        this.b.setScaleX(f);
    }

    @Override // defpackage.j24
    public void setScaleY(float f) {
        this.b.setScaleY(f);
    }

    @Override // defpackage.j24
    public void setSpotShadowColor(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            gjd.a.setSpotShadowColor(this.b, i);
        }
    }

    public void setTop(int i) {
        this.e = i;
    }

    @Override // defpackage.j24
    public void setTranslationX(float f) {
        this.b.setTranslationX(f);
    }

    @Override // defpackage.j24
    public void setTranslationY(float f) {
        this.b.setTranslationY(f);
    }
}
