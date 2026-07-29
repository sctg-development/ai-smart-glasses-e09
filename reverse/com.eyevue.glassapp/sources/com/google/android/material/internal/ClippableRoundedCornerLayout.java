package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ClippableRoundedCornerLayout extends FrameLayout {

    @l1b
    public Path a;

    public ClippableRoundedCornerLayout(@kya Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void resetClipBoundsAndCornerRadius() {
        this.a = null;
        invalidate();
    }

    public void updateClipBoundsAndCornerRadius(@kya Rect rect, float f) {
        updateClipBoundsAndCornerRadius(rect.left, rect.top, rect.right, rect.bottom, f);
    }

    public ClippableRoundedCornerLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void updateClipBoundsAndCornerRadius(float f, float f2, float f3, float f4, float f5) {
        updateClipBoundsAndCornerRadius(new RectF(f, f2, f3, f4), f5);
    }

    public ClippableRoundedCornerLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void updateClipBoundsAndCornerRadius(@kya RectF rectF, float f) {
        if (this.a == null) {
            this.a = new Path();
        }
        this.a.reset();
        this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.a.close();
        invalidate();
    }
}
