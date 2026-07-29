package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public class vqb implements LeadingMarginSpan {
    public final ph9 a;
    public final String b;
    public final Paint c = x3b.a();
    public int d;

    public vqb(@kya ph9 ph9Var, @kya String str) {
        this.a = ph9Var;
        this.b = str;
    }

    public static void measure(@kya TextView textView, @kya CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            vqb[] vqbVarArr = (vqb[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), vqb.class);
            if (vqbVarArr != null) {
                TextPaint paint = textView.getPaint();
                for (vqb vqbVar : vqbVarArr) {
                    vqbVar.d = (int) (paint.measureText(vqbVar.b) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (z && oq8.selfStart(i6, charSequence, this)) {
            this.c.set(paint);
            this.a.applyListItemStyle(this.c);
            int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
            int blockMargin = this.a.getBlockMargin();
            if (iMeasureText > blockMargin) {
                this.d = iMeasureText;
                blockMargin = iMeasureText;
            } else {
                this.d = 0;
            }
            canvas.drawText(this.b, i2 > 0 ? (i + (blockMargin * i2)) - iMeasureText : i + (i2 * blockMargin) + (blockMargin - iMeasureText), i4, this.c);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return Math.max(this.d, this.a.getBlockMargin());
    }
}
