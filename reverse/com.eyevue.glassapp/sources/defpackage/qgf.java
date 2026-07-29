package defpackage;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nStaticLayoutFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticLayoutFactory.android.kt\nandroidx/compose/ui/text/android/StaticLayoutParams\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class qgf {

    @dza
    public final CharSequence a;
    public final int b;
    public final int c;

    @dza
    public final TextPaint d;
    public final int e;

    @dza
    public final TextDirectionHeuristic f;

    @dza
    public final Layout.Alignment g;
    public final int h;

    @k1b
    public final TextUtils.TruncateAt i;
    public final int j;
    public final float k;
    public final float l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;

    @k1b
    public final int[] t;

    @k1b
    public final int[] u;

    public qgf(@dza CharSequence charSequence, int i, int i2, @dza TextPaint textPaint, int i3, @dza TextDirectionHeuristic textDirectionHeuristic, @dza Layout.Alignment alignment, int i4, @k1b TextUtils.TruncateAt truncateAt, int i5, float f, float f2, int i6, boolean z, boolean z2, int i7, int i8, int i9, int i10, @k1b int[] iArr, @k1b int[] iArr2) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = textPaint;
        this.e = i3;
        this.f = textDirectionHeuristic;
        this.g = alignment;
        this.h = i4;
        this.i = truncateAt;
        this.j = i5;
        this.k = f;
        this.l = f2;
        this.m = i6;
        this.n = z;
        this.o = z2;
        this.p = i7;
        this.q = i8;
        this.r = i9;
        this.s = i10;
        this.t = iArr;
        this.u = iArr2;
        if (i < 0 || i > i2) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
        if (f < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
        }
    }

    @dza
    public final Layout.Alignment getAlignment() {
        return this.g;
    }

    public final int getBreakStrategy() {
        return this.p;
    }

    @k1b
    public final TextUtils.TruncateAt getEllipsize() {
        return this.i;
    }

    public final int getEllipsizedWidth() {
        return this.j;
    }

    public final int getEnd() {
        return this.c;
    }

    public final int getHyphenationFrequency() {
        return this.s;
    }

    public final boolean getIncludePadding() {
        return this.n;
    }

    public final int getJustificationMode() {
        return this.m;
    }

    @k1b
    public final int[] getLeftIndents() {
        return this.t;
    }

    public final int getLineBreakStyle() {
        return this.q;
    }

    public final int getLineBreakWordStyle() {
        return this.r;
    }

    public final float getLineSpacingExtra() {
        return this.l;
    }

    public final float getLineSpacingMultiplier() {
        return this.k;
    }

    public final int getMaxLines() {
        return this.h;
    }

    @dza
    public final TextPaint getPaint() {
        return this.d;
    }

    @k1b
    public final int[] getRightIndents() {
        return this.u;
    }

    public final int getStart() {
        return this.b;
    }

    @dza
    public final CharSequence getText() {
        return this.a;
    }

    @dza
    public final TextDirectionHeuristic getTextDir() {
        return this.f;
    }

    public final boolean getUseFallbackLineSpacing() {
        return this.o;
    }

    public final int getWidth() {
        return this.e;
    }

    public /* synthetic */ qgf(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, float f, float f2, int i6, boolean z, boolean z2, int i7, int i8, int i9, int i10, int[] iArr, int[] iArr2, int i11, oo3 oo3Var) {
        this(charSequence, (i11 & 2) != 0 ? 0 : i, i2, textPaint, i3, textDirectionHeuristic, alignment, i4, truncateAt, i5, f, f2, i6, z, z2, i7, i8, i9, i10, iArr, iArr2);
    }
}
