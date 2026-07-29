package defpackage;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class lwg extends MetricAffectingSpan {
    public static final int b = 8;

    @dza
    public final Typeface a;

    public lwg(@dza Typeface typeface) {
        this.a = typeface;
    }

    private final void updateTypeface(Paint paint) {
        paint.setTypeface(this.a);
    }

    @dza
    public final Typeface getTypeface() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        updateTypeface(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@dza TextPaint textPaint) {
        updateTypeface(textPaint);
    }
}
