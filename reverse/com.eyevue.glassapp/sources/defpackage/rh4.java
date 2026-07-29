package defpackage;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class rh4 extends ns7 implements sh4 {

    @dza
    public final bs d;

    @dza
    public final tn4 e;

    @dza
    public final btb f;

    public rh4(@dza bs bsVar, @dza tn4 tn4Var, @dza btb btbVar, @dza gm6<? super ms7, u1h> gm6Var) {
        super(gm6Var);
        this.d = bsVar;
        this.e = tn4Var;
        this.f = btbVar;
    }

    private final boolean drawBottomGlow(wh4 wh4Var, EdgeEffect edgeEffect, Canvas canvas) {
        return m4140drawWithRotationAndOffsetubNVwUQ(180.0f, oib.Offset(-v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc()), (-v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc())) + wh4Var.mo648toPx0680j_4(this.f.getDrawPadding().mo1095calculateBottomPaddingD9Ej5fM())), edgeEffect, canvas);
    }

    private final boolean drawLeftGlow(wh4 wh4Var, EdgeEffect edgeEffect, Canvas canvas) {
        return m4140drawWithRotationAndOffsetubNVwUQ(270.0f, oib.Offset(-v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()), wh4Var.mo648toPx0680j_4(this.f.getDrawPadding().mo1096calculateLeftPaddingu2uoSUM(wh4Var.getLayoutDirection()))), edgeEffect, canvas);
    }

    private final boolean drawRightGlow(wh4 wh4Var, EdgeEffect edgeEffect, Canvas canvas) {
        return m4140drawWithRotationAndOffsetubNVwUQ(90.0f, oib.Offset(0.0f, (-fq9.roundToInt(v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc()))) + wh4Var.mo648toPx0680j_4(this.f.getDrawPadding().mo1097calculateRightPaddingu2uoSUM(wh4Var.getLayoutDirection()))), edgeEffect, canvas);
    }

    private final boolean drawTopGlow(wh4 wh4Var, EdgeEffect edgeEffect, Canvas canvas) {
        return m4140drawWithRotationAndOffsetubNVwUQ(0.0f, oib.Offset(0.0f, wh4Var.mo648toPx0680j_4(this.f.getDrawPadding().mo1098calculateTopPaddingD9Ej5fM())), edgeEffect, canvas);
    }

    /* JADX INFO: renamed from: drawWithRotationAndOffset-ubNVwUQ, reason: not valid java name */
    private final boolean m4140drawWithRotationAndOffsetubNVwUQ(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.sh4
    public void draw(@dza lv2 lv2Var) {
        this.d.m930updateSizeuvyYCjk$foundation_release(lv2Var.mo4389getSizeNHjbRc());
        if (v3f.m4820isEmptyimpl(lv2Var.mo4389getSizeNHjbRc())) {
            lv2Var.drawContent();
            return;
        }
        lv2Var.drawContent();
        this.d.getRedrawSignal$foundation_release().getValue();
        Canvas nativeCanvas = bq.getNativeCanvas(lv2Var.getDrawContext().getCanvas());
        tn4 tn4Var = this.e;
        boolean zDrawLeftGlow = tn4Var.isLeftAnimating() ? drawLeftGlow(lv2Var, tn4Var.getOrCreateLeftEffect(), nativeCanvas) : false;
        if (tn4Var.isTopAnimating()) {
            zDrawLeftGlow = drawTopGlow(lv2Var, tn4Var.getOrCreateTopEffect(), nativeCanvas) || zDrawLeftGlow;
        }
        if (tn4Var.isRightAnimating()) {
            zDrawLeftGlow = drawRightGlow(lv2Var, tn4Var.getOrCreateRightEffect(), nativeCanvas) || zDrawLeftGlow;
        }
        if (tn4Var.isBottomAnimating()) {
            zDrawLeftGlow = drawBottomGlow(lv2Var, tn4Var.getOrCreateBottomEffect(), nativeCanvas) || zDrawLeftGlow;
        }
        if (zDrawLeftGlow) {
            this.d.invalidateOverscroll$foundation_release();
        }
    }
}
