package defpackage;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dj8 {
    public static final int h = 8;

    @dza
    public final CharSequence a;

    @dza
    public final TextPaint b;
    public final int c;
    public float d = Float.NaN;
    public float e = Float.NaN;

    @k1b
    public BoringLayout.Metrics f;
    public boolean g;

    public dj8(@dza CharSequence charSequence, @dza TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
    }

    @k1b
    public final BoringLayout.Metrics getBoringMetrics() {
        if (!this.g) {
            this.f = aa1.a.measure(this.a, this.b, j5g.getTextDirectionHeuristic(this.c));
            this.g = true;
        }
        return this.f;
    }

    public final float getMaxIntrinsicWidth() {
        if (!Float.isNaN(this.d)) {
            return this.d;
        }
        BoringLayout.Metrics boringMetrics = getBoringMetrics();
        float fCeil = boringMetrics != null ? boringMetrics.width : -1;
        if (fCeil < 0.0f) {
            CharSequence charSequence = this.a;
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.b));
        }
        if (fj8.shouldIncreaseMaxIntrinsic(fCeil, this.a, this.b)) {
            fCeil += 0.5f;
        }
        this.d = fCeil;
        return fCeil;
    }

    public final float getMinIntrinsicWidth() {
        if (!Float.isNaN(this.e)) {
            return this.e;
        }
        float fMinIntrinsicWidth = fj8.minIntrinsicWidth(this.a, this.b);
        this.e = fMinIntrinsicWidth;
        return fMinIntrinsicWidth;
    }
}
