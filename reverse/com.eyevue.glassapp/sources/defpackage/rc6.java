package defpackage;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rc6 extends MetricAffectingSpan {
    public static final int b = 0;

    @dza
    public final String a;

    public rc6(@dza String str) {
        this.a = str;
    }

    @dza
    public final String getFontFeatureSettings() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        textPaint.setFontFeatureSettings(this.a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@dza TextPaint textPaint) {
        textPaint.setFontFeatureSettings(this.a);
    }
}
