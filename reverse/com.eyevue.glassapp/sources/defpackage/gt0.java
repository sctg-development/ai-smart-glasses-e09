package defpackage;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public class gt0 extends MetricAffectingSpan {
    public static final int b = 0;
    public final float a;

    public gt0(float f) {
        this.a = f;
    }

    public final float getMultiplier() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@dza TextPaint textPaint) {
        textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.a);
    }
}
