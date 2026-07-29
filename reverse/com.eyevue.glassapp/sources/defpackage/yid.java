package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRenderNodeApi29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n+ 2 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,274:1\n47#2,5:275\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n*L\n204#1:275,5\n*E\n"})
@smd(29)
public final class yid implements j24 {
    public static final int e = 8;

    @dza
    public final AndroidComposeView a;

    @k1b
    public mhd c;

    @dza
    public final RenderNode b = di4.a("Compose");
    public int d = a.b.m547getAutoNrFUSI();

    public yid(@dza AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
    }

    @Override // defpackage.j24
    public void discardDisplayList() {
        this.b.discardDisplayList();
    }

    @Override // defpackage.j24
    public void drawInto(@dza Canvas canvas) {
        canvas.drawRenderNode(this.b);
    }

    @Override // defpackage.j24
    @dza
    public k24 dumpRenderNodeData() {
        return new k24(this.b.getUniqueId(), this.b.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom(), this.b.getWidth(), this.b.getHeight(), this.b.getScaleX(), this.b.getScaleY(), this.b.getTranslationX(), this.b.getTranslationY(), this.b.getElevation(), this.b.getAmbientShadowColor(), this.b.getSpotShadowColor(), this.b.getRotationZ(), this.b.getRotationX(), this.b.getRotationY(), this.b.getCameraDistance(), this.b.getPivotX(), this.b.getPivotY(), this.b.getClipToOutline(), this.b.getClipToBounds(), this.b.getAlpha(), this.c, this.d, null);
    }

    @Override // defpackage.j24
    public float getAlpha() {
        return this.b.getAlpha();
    }

    @Override // defpackage.j24
    public int getAmbientShadowColor() {
        return this.b.getAmbientShadowColor();
    }

    @Override // defpackage.j24
    public int getBottom() {
        return this.b.getBottom();
    }

    @Override // defpackage.j24
    public float getCameraDistance() {
        return this.b.getCameraDistance();
    }

    @Override // defpackage.j24
    public boolean getClipToBounds() {
        return this.b.getClipToBounds();
    }

    @Override // defpackage.j24
    public boolean getClipToOutline() {
        return this.b.getClipToOutline();
    }

    @Override // defpackage.j24
    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI */
    public int mo2410getCompositingStrategyNrFUSI() {
        return this.d;
    }

    @Override // defpackage.j24
    public float getElevation() {
        return this.b.getElevation();
    }

    @Override // defpackage.j24
    public boolean getHasDisplayList() {
        return this.b.hasDisplayList();
    }

    @Override // defpackage.j24
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // defpackage.j24
    public void getInverseMatrix(@dza Matrix matrix) {
        this.b.getInverseMatrix(matrix);
    }

    @Override // defpackage.j24
    public int getLeft() {
        return this.b.getLeft();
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
        return this.c;
    }

    @Override // defpackage.j24
    public int getRight() {
        return this.b.getRight();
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
        return this.b.getRotationZ();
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
        return this.b.getSpotShadowColor();
    }

    @Override // defpackage.j24
    public int getTop() {
        return this.b.getTop();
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
        return this.b.getUniqueId();
    }

    @Override // defpackage.j24
    public int getWidth() {
        return this.b.getWidth();
    }

    public final boolean hasOverlappingRendering$ui_release() {
        return this.b.hasOverlappingRendering();
    }

    public final boolean isUsingCompositingLayer$ui_release() {
        return this.b.getUseCompositingLayer();
    }

    @Override // defpackage.j24
    public void offsetLeftAndRight(int i) {
        this.b.offsetLeftAndRight(i);
    }

    @Override // defpackage.j24
    public void offsetTopAndBottom(int i) {
        this.b.offsetTopAndBottom(i);
    }

    @Override // defpackage.j24
    public void record(@dza wp1 wp1Var, @k1b w1c w1cVar, @dza gm6<? super cp1, u1h> gm6Var) {
        RecordingCanvas recordingCanvasBeginRecording = this.b.beginRecording();
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas(recordingCanvasBeginRecording);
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
        this.b.endRecording();
    }

    @Override // defpackage.j24
    public void setAlpha(float f) {
        this.b.setAlpha(f);
    }

    @Override // defpackage.j24
    public void setAmbientShadowColor(int i) {
        this.b.setAmbientShadowColor(i);
    }

    @Override // defpackage.j24
    public void setCameraDistance(float f) {
        this.b.setCameraDistance(f);
    }

    @Override // defpackage.j24
    public void setClipToBounds(boolean z) {
        this.b.setClipToBounds(z);
    }

    @Override // defpackage.j24
    public void setClipToOutline(boolean z) {
        this.b.setClipToOutline(z);
    }

    @Override // defpackage.j24
    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE */
    public void mo2411setCompositingStrategyaDBOjCE(int i) {
        RenderNode renderNode = this.b;
        a.C0099a c0099a = a.b;
        if (a.m543equalsimpl0(i, c0099a.m549getOffscreenNrFUSI())) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (a.m543equalsimpl0(i, c0099a.m548getModulateAlphaNrFUSI())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        this.d = i;
    }

    @Override // defpackage.j24
    public void setElevation(float f) {
        this.b.setElevation(f);
    }

    @Override // defpackage.j24
    public boolean setHasOverlappingRendering(boolean z) {
        return this.b.setHasOverlappingRendering(z);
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
        return this.b.setPosition(i, i2, i3, i4);
    }

    @Override // defpackage.j24
    public void setRenderEffect(@k1b mhd mhdVar) {
        this.c = mhdVar;
        if (Build.VERSION.SDK_INT >= 31) {
            zid.a.setRenderEffect(this.b, mhdVar);
        }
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
        this.b.setRotationZ(f);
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
        this.b.setSpotShadowColor(i);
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
