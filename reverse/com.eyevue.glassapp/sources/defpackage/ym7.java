package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ym7 implements LeadingMarginSpan {
    public static final int a = 0;

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(@k1b Canvas canvas, @k1b Paint paint, int i, int i2, int i3, int i4, int i5, @k1b CharSequence charSequence, int i6, int i7, boolean z, @k1b Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1 || !j5g.isLineEllipsized(layout, lineForOffset)) {
            return;
        }
        float ellipsizedLeftPadding = zm7.getEllipsizedLeftPadding(layout, lineForOffset, paint) + zm7.getEllipsizedRightPadding(layout, lineForOffset, paint);
        if (ellipsizedLeftPadding == 0.0f) {
            return;
        }
        t08.checkNotNull(canvas);
        canvas.translate(ellipsizedLeftPadding, 0.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }
}
