package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: loaded from: classes6.dex */
public class tf1 implements LeadingMarginSpan {
    public static final boolean f = false;
    public ph9 a;
    public final Paint b = x3b.a();
    public final RectF c = x3b.c();
    public final Rect d = x3b.b();
    public final int e;

    public tf1(@kya ph9 ph9Var, @nu7(from = 0) int i) {
        this.a = ph9Var;
        this.e = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iMin;
        int iMax;
        if (z && oq8.selfStart(i6, charSequence, this)) {
            this.b.set(paint);
            this.a.applyListItemStyle(this.b);
            int iSave = canvas.save();
            try {
                int blockMargin = this.a.getBlockMargin();
                int bulletWidth = this.a.getBulletWidth((int) ((this.b.descent() - this.b.ascent()) + 0.5f));
                int i8 = (blockMargin - bulletWidth) / 2;
                if (f) {
                    int width = i2 < 0 ? i - (layout.getWidth() - (blockMargin * this.e)) : (blockMargin * this.e) - i;
                    int i9 = i + (i8 * i2);
                    int i10 = (i2 * bulletWidth) + i9;
                    int i11 = i2 * width;
                    iMin = Math.min(i9, i10) + i11;
                    iMax = Math.max(i9, i10) + i11;
                } else {
                    if (i2 <= 0) {
                        i -= blockMargin;
                    }
                    iMin = i + i8;
                    iMax = iMin + bulletWidth;
                }
                int iDescent = (i4 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (bulletWidth / 2);
                int i12 = bulletWidth + iDescent;
                int i13 = this.e;
                if (i13 == 0 || i13 == 1) {
                    this.c.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(this.e == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.c, this.b);
                } else {
                    this.d.set(iMin, iDescent, iMax, i12);
                    this.b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.d, this.b);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.a.getBlockMargin();
    }
}
