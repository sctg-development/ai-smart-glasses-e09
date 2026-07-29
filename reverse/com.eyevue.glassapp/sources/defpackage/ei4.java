package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/DrawStretchOverscrollModifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,875:1\n1#2:876\n317#3,27:877\n128#3,7:904\n345#3,10:911\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/DrawStretchOverscrollModifier\n*L\n253#1:877,27\n254#1:904,7\n253#1:911,10\n*E\n"})
@smd(31)
public final class ei4 extends ns7 implements sh4 {

    @dza
    public final bs d;

    @dza
    public final tn4 e;

    @k1b
    public RenderNode f;

    public ei4(@dza bs bsVar, @dza tn4 tn4Var, @dza gm6<? super ms7, u1h> gm6Var) {
        super(gm6Var);
        this.d = bsVar;
        this.e = tn4Var;
    }

    private final boolean drawBottomStretch(EdgeEffect edgeEffect, Canvas canvas) {
        return drawWithRotation(180.0f, edgeEffect, canvas);
    }

    private final boolean drawLeftStretch(EdgeEffect edgeEffect, Canvas canvas) {
        return drawWithRotation(270.0f, edgeEffect, canvas);
    }

    private final boolean drawRightStretch(EdgeEffect edgeEffect, Canvas canvas) {
        return drawWithRotation(90.0f, edgeEffect, canvas);
    }

    private final boolean drawTopStretch(EdgeEffect edgeEffect, Canvas canvas) {
        return drawWithRotation(0.0f, edgeEffect, canvas);
    }

    private final boolean drawWithRotation(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode getRenderNode() {
        RenderNode renderNode = this.f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = di4.a("AndroidEdgeEffectOverscrollEffect");
        this.f = renderNodeA;
        return renderNodeA;
    }

    private final boolean shouldDrawHorizontalStretch() {
        tn4 tn4Var = this.e;
        return tn4Var.isLeftAnimating() || tn4Var.isLeftNegationStretched() || tn4Var.isRightAnimating() || tn4Var.isRightNegationStretched();
    }

    private final boolean shouldDrawVerticalStretch() {
        tn4 tn4Var = this.e;
        return tn4Var.isTopAnimating() || tn4Var.isTopNegationStretched() || tn4Var.isBottomAnimating() || tn4Var.isBottomNegationStretched();
    }

    @Override // defpackage.sh4
    public void draw(@dza lv2 lv2Var) {
        boolean zDrawLeftStretch;
        this.d.m930updateSizeuvyYCjk$foundation_release(lv2Var.mo4389getSizeNHjbRc());
        if (v3f.m4820isEmptyimpl(lv2Var.mo4389getSizeNHjbRc())) {
            lv2Var.drawContent();
            return;
        }
        this.d.getRedrawSignal$foundation_release().getValue();
        float fMo648toPx0680j_4 = lv2Var.mo648toPx0680j_4(n22.getMaxSupportedElevation());
        Canvas nativeCanvas = bq.getNativeCanvas(lv2Var.getDrawContext().getCanvas());
        tn4 tn4Var = this.e;
        boolean zShouldDrawVerticalStretch = shouldDrawVerticalStretch();
        boolean zShouldDrawHorizontalStretch = shouldDrawHorizontalStretch();
        if (zShouldDrawVerticalStretch && zShouldDrawHorizontalStretch) {
            getRenderNode().setPosition(0, 0, nativeCanvas.getWidth(), nativeCanvas.getHeight());
        } else if (zShouldDrawVerticalStretch) {
            getRenderNode().setPosition(0, 0, nativeCanvas.getWidth() + (fq9.roundToInt(fMo648toPx0680j_4) * 2), nativeCanvas.getHeight());
        } else {
            if (!zShouldDrawHorizontalStretch) {
                lv2Var.drawContent();
                return;
            }
            getRenderNode().setPosition(0, 0, nativeCanvas.getWidth(), nativeCanvas.getHeight() + (fq9.roundToInt(fMo648toPx0680j_4) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = getRenderNode().beginRecording();
        if (tn4Var.isLeftNegationStretched()) {
            EdgeEffect orCreateLeftEffectNegation = tn4Var.getOrCreateLeftEffectNegation();
            drawRightStretch(orCreateLeftEffectNegation, recordingCanvasBeginRecording);
            orCreateLeftEffectNegation.finish();
        }
        if (tn4Var.isLeftAnimating()) {
            EdgeEffect orCreateLeftEffect = tn4Var.getOrCreateLeftEffect();
            zDrawLeftStretch = drawLeftStretch(orCreateLeftEffect, recordingCanvasBeginRecording);
            if (tn4Var.isLeftStretched()) {
                float fM2900getYimpl = kib.m2900getYimpl(this.d.m929displacementF1C5BW0$foundation_release());
                sn4 sn4Var = sn4.a;
                sn4Var.onPullDistanceCompat(tn4Var.getOrCreateLeftEffectNegation(), sn4Var.getDistanceCompat(orCreateLeftEffect), 1 - fM2900getYimpl);
            }
        } else {
            zDrawLeftStretch = false;
        }
        if (tn4Var.isTopNegationStretched()) {
            EdgeEffect orCreateTopEffectNegation = tn4Var.getOrCreateTopEffectNegation();
            drawBottomStretch(orCreateTopEffectNegation, recordingCanvasBeginRecording);
            orCreateTopEffectNegation.finish();
        }
        if (tn4Var.isTopAnimating()) {
            EdgeEffect orCreateTopEffect = tn4Var.getOrCreateTopEffect();
            zDrawLeftStretch = drawTopStretch(orCreateTopEffect, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (tn4Var.isTopStretched()) {
                float fM2899getXimpl = kib.m2899getXimpl(this.d.m929displacementF1C5BW0$foundation_release());
                sn4 sn4Var2 = sn4.a;
                sn4Var2.onPullDistanceCompat(tn4Var.getOrCreateTopEffectNegation(), sn4Var2.getDistanceCompat(orCreateTopEffect), fM2899getXimpl);
            }
        }
        if (tn4Var.isRightNegationStretched()) {
            EdgeEffect orCreateRightEffectNegation = tn4Var.getOrCreateRightEffectNegation();
            drawLeftStretch(orCreateRightEffectNegation, recordingCanvasBeginRecording);
            orCreateRightEffectNegation.finish();
        }
        if (tn4Var.isRightAnimating()) {
            EdgeEffect orCreateRightEffect = tn4Var.getOrCreateRightEffect();
            zDrawLeftStretch = drawRightStretch(orCreateRightEffect, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (tn4Var.isRightStretched()) {
                float fM2900getYimpl2 = kib.m2900getYimpl(this.d.m929displacementF1C5BW0$foundation_release());
                sn4 sn4Var3 = sn4.a;
                sn4Var3.onPullDistanceCompat(tn4Var.getOrCreateRightEffectNegation(), sn4Var3.getDistanceCompat(orCreateRightEffect), fM2900getYimpl2);
            }
        }
        if (tn4Var.isBottomNegationStretched()) {
            EdgeEffect orCreateBottomEffectNegation = tn4Var.getOrCreateBottomEffectNegation();
            drawTopStretch(orCreateBottomEffectNegation, recordingCanvasBeginRecording);
            orCreateBottomEffectNegation.finish();
        }
        if (tn4Var.isBottomAnimating()) {
            EdgeEffect orCreateBottomEffect = tn4Var.getOrCreateBottomEffect();
            boolean z = drawBottomStretch(orCreateBottomEffect, recordingCanvasBeginRecording) || zDrawLeftStretch;
            if (tn4Var.isBottomStretched()) {
                float fM2899getXimpl2 = kib.m2899getXimpl(this.d.m929displacementF1C5BW0$foundation_release());
                sn4 sn4Var4 = sn4.a;
                sn4Var4.onPullDistanceCompat(tn4Var.getOrCreateBottomEffectNegation(), sn4Var4.getDistanceCompat(orCreateBottomEffect), 1 - fM2899getXimpl2);
            }
            zDrawLeftStretch = z;
        }
        if (zDrawLeftStretch) {
            this.d.invalidateOverscroll$foundation_release();
        }
        float f = zShouldDrawHorizontalStretch ? 0.0f : fMo648toPx0680j_4;
        if (zShouldDrawVerticalStretch) {
            fMo648toPx0680j_4 = 0.0f;
        }
        ti8 layoutDirection = lv2Var.getLayoutDirection();
        cp1 cp1VarCanvas = bq.Canvas(recordingCanvasBeginRecording);
        long jMo4389getSizeNHjbRc = lv2Var.mo4389getSizeNHjbRc();
        cz3 density = lv2Var.getDrawContext().getDensity();
        ti8 layoutDirection2 = lv2Var.getDrawContext().getLayoutDirection();
        cp1 canvas = lv2Var.getDrawContext().getCanvas();
        long jMo3854getSizeNHjbRc = lv2Var.getDrawContext().mo3854getSizeNHjbRc();
        gx6 graphicsLayer = lv2Var.getDrawContext().getGraphicsLayer();
        ph4 drawContext = lv2Var.getDrawContext();
        drawContext.setDensity(lv2Var);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(cp1VarCanvas);
        drawContext.mo3855setSizeuvyYCjk(jMo4389getSizeNHjbRc);
        drawContext.setGraphicsLayer(null);
        cp1VarCanvas.save();
        try {
            lv2Var.getDrawContext().getTransform().translate(f, fMo648toPx0680j_4);
            try {
                lv2Var.drawContent();
                float f2 = -f;
                float f3 = -fMo648toPx0680j_4;
                lv2Var.getDrawContext().getTransform().translate(f2, f3);
                cp1VarCanvas.restore();
                ph4 drawContext2 = lv2Var.getDrawContext();
                drawContext2.setDensity(density);
                drawContext2.setLayoutDirection(layoutDirection2);
                drawContext2.setCanvas(canvas);
                drawContext2.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                drawContext2.setGraphicsLayer(graphicsLayer);
                getRenderNode().endRecording();
                int iSave = nativeCanvas.save();
                nativeCanvas.translate(f2, f3);
                nativeCanvas.drawRenderNode(getRenderNode());
                nativeCanvas.restoreToCount(iSave);
            } catch (Throwable th) {
                lv2Var.getDrawContext().getTransform().translate(-f, -fMo648toPx0680j_4);
                throw th;
            }
        } catch (Throwable th2) {
            cp1VarCanvas.restore();
            ph4 drawContext3 = lv2Var.getDrawContext();
            drawContext3.setDensity(density);
            drawContext3.setLayoutDirection(layoutDirection2);
            drawContext3.setCanvas(canvas);
            drawContext3.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            drawContext3.setGraphicsLayer(graphicsLayer);
            throw th2;
        }
    }
}
