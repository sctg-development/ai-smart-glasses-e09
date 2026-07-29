package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class lt8 implements LineHeightSpan {
    public static final int N = 8;
    public int L;
    public int M;
    public final float a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public int m = Integer.MIN_VALUE;
    public int C = Integer.MIN_VALUE;
    public int F = Integer.MIN_VALUE;
    public int H = Integer.MIN_VALUE;

    public lt8(float f, int i, int i2, boolean z, boolean z2, @it5(from = -1.0d, to = 1.0d) float f2) {
        this.a = f;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
        this.f = f2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    private final void calculateTargetMetrics(Paint.FontMetricsInt fontMetricsInt) {
        int iLineHeight = mt8.lineHeight(fontMetricsInt);
        int iCeil = (int) Math.ceil(this.a);
        int i = iCeil - iLineHeight;
        float fAbs = this.f;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / mt8.lineHeight(fontMetricsInt);
        }
        int iCeil2 = (int) (i <= 0 ? Math.ceil(i * fAbs) : Math.ceil(i * (1.0f - fAbs)));
        int i2 = fontMetricsInt.descent;
        int i3 = iCeil2 + i2;
        this.F = i3;
        int i4 = i3 - iCeil;
        this.C = i4;
        if (this.d) {
            i4 = fontMetricsInt.ascent;
        }
        this.m = i4;
        if (this.e) {
            i3 = i2;
        }
        this.H = i3;
        this.L = fontMetricsInt.ascent - i4;
        this.M = i3 - i2;
    }

    public static /* synthetic */ lt8 copy$ui_text_release$default(lt8 lt8Var, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = lt8Var.d;
        }
        return lt8Var.copy$ui_text_release(i, i2, z);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(@dza CharSequence charSequence, int i, int i2, int i3, int i4, @dza Paint.FontMetricsInt fontMetricsInt) {
        if (mt8.lineHeight(fontMetricsInt) <= 0) {
            return;
        }
        boolean z = i == this.b;
        boolean z2 = i2 == this.c;
        if (z && z2 && this.d && this.e) {
            return;
        }
        if (this.m == Integer.MIN_VALUE) {
            calculateTargetMetrics(fontMetricsInt);
        }
        fontMetricsInt.ascent = z ? this.m : this.C;
        fontMetricsInt.descent = z2 ? this.H : this.F;
    }

    @dza
    public final lt8 copy$ui_text_release(int i, int i2, boolean z) {
        return new lt8(this.a, i, i2, z, this.e, this.f);
    }

    public final int getFirstAscentDiff() {
        return this.L;
    }

    public final int getLastDescentDiff() {
        return this.M;
    }

    public final float getLineHeight() {
        return this.a;
    }

    public final boolean getTrimLastLineBottom() {
        return this.e;
    }
}
