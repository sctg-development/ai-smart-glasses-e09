package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes6.dex */
public class pd3 extends MetricAffectingSpan {
    public final Typeface a;
    public final boolean b;

    @Deprecated
    public pd3(@kya Typeface typeface) {
        this(typeface, false);
    }

    @kya
    public static pd3 create(@kya Typeface typeface) {
        return create(typeface, false);
    }

    private void updatePaint(@kya TextPaint textPaint) {
        Typeface typeface = textPaint.getTypeface();
        if (!this.b || typeface == null || typeface.getStyle() == 0) {
            textPaint.setTypeface(this.a);
        } else {
            textPaint.setTypeface(Typeface.create(this.a, typeface.getStyle() | this.a.getStyle()));
        }
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@kya TextPaint textPaint) {
        updatePaint(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@kya TextPaint textPaint) {
        updatePaint(textPaint);
    }

    public pd3(@kya Typeface typeface, boolean z) {
        this.a = typeface;
        this.b = z;
    }

    @kya
    public static pd3 create(@kya Typeface typeface, boolean z) {
        return new pd3(typeface, z);
    }
}
