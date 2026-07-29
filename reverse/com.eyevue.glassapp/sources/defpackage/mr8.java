package defpackage;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class mr8 extends MetricAffectingSpan {
    public static final int b = 0;
    public final float a;

    public mr8(float f) {
        this.a = f;
    }

    public final float getLetterSpacing() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        textPaint.setLetterSpacing(this.a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@dza TextPaint textPaint) {
        textPaint.setLetterSpacing(this.a);
    }
}
