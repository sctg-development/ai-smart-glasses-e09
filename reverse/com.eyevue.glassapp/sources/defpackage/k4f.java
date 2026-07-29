package defpackage;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public class k4f extends MetricAffectingSpan {
    public static final int b = 0;
    public final float a;

    public k4f(float f) {
        this.a = f;
    }

    public final float getSkewX() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        textPaint.setTextSkewX(this.a + textPaint.getTextSkewX());
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@dza TextPaint textPaint) {
        textPaint.setTextSkewX(this.a + textPaint.getTextSkewX());
    }
}
