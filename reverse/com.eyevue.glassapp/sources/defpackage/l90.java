package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes6.dex */
public class l90 extends ReplacementSpan {
    public static final int e = 0;
    public static final int f = 1;
    public static final int m = 2;
    public final ph9 a;
    public final h90 b;
    public final int c;
    public final boolean d;

    public l90(@kya ph9 ph9Var, @kya h90 h90Var, int i, boolean z) {
        this.a = ph9Var;
        this.b = h90Var;
        this.c = i;
        this.d = z;
    }

    private static float textCenterY(int i, int i2, @kya Paint paint) {
        return (int) ((i + ((i2 - i) / 2)) - (((paint.descent() + paint.ascent()) / 2.0f) + 0.5f));
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@kya Canvas canvas, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, float f2, int i3, int i4, int i5, @kya Paint paint) {
        int iHeight;
        this.b.initWithKnownDimensions(haf.width(canvas, charSequence), paint.getTextSize());
        h90 h90Var = this.b;
        if (!h90Var.hasResult()) {
            float fTextCenterY = textCenterY(i3, i5, paint);
            if (this.d) {
                this.a.applyLinkStyle(paint);
            }
            canvas.drawText(charSequence, i, i2, f2, fTextCenterY, paint);
            return;
        }
        int i6 = i5 - h90Var.getBounds().bottom;
        int iSave = canvas.save();
        try {
            int i7 = this.c;
            if (2 != i7) {
                if (1 == i7) {
                    iHeight = paint.getFontMetricsInt().descent;
                }
                canvas.translate(f2, i6);
                h90Var.draw(canvas);
            }
            iHeight = ((i5 - i3) - h90Var.getBounds().height()) / 2;
            i6 -= iHeight;
            canvas.translate(f2, i6);
            h90Var.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @kya
    public h90 getDrawable() {
        return this.b;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@kya Paint paint, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, @l1b Paint.FontMetricsInt fontMetricsInt) {
        if (!this.b.hasResult()) {
            if (this.d) {
                this.a.applyLinkStyle(paint);
            }
            return (int) (paint.measureText(charSequence, i, i2) + 0.5f);
        }
        Rect bounds = this.b.getBounds();
        if (fontMetricsInt != null) {
            int i3 = -bounds.bottom;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }
}
