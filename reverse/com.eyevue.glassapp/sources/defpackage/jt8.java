package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class jt8 implements LineHeightSpan {
    public static final int b = 0;
    public final float a;

    public jt8(float f) {
        this.a = f;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(@dza CharSequence charSequence, int i, int i2, int i3, int i4, @dza Paint.FontMetricsInt fontMetricsInt) {
        int iLineHeight = mt8.lineHeight(fontMetricsInt);
        if (iLineHeight <= 0) {
            return;
        }
        int iCeil = (int) Math.ceil(this.a);
        int iCeil2 = (int) Math.ceil(((double) fontMetricsInt.descent) * ((double) ((iCeil * 1.0f) / iLineHeight)));
        fontMetricsInt.descent = iCeil2;
        fontMetricsInt.ascent = iCeil2 - iCeil;
    }

    public final float getLineHeight() {
        return this.a;
    }
}
