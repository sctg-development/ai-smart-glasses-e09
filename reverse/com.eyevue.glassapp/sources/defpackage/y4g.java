package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1#2:1156\n*E\n"})
public final class y4g {
    public static final int s = 8;

    @dza
    public final TextPaint a;
    public final boolean b;
    public final boolean c;

    @dza
    public final dj8 d;
    public final boolean e;

    @k1b
    public nwh f;

    @dza
    public final Layout g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final float l;
    public final boolean m;

    @k1b
    public final Paint.FontMetricsInt n;
    public final int o;

    @k1b
    public final lt8[] p;

    @dza
    public final Rect q;

    @k1b
    public vi8 r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public y4g(@dza CharSequence charSequence, float f, @dza TextPaint textPaint, int i, @k1b TextUtils.TruncateAt truncateAt, int i2, float f2, @v1d float f3, boolean z, boolean z2, int i3, int i4, int i5, int i6, int i7, int i8, @k1b int[] iArr, @k1b int[] iArr2, @dza dj8 dj8Var) {
        boolean z3;
        boolean z4;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutCreate;
        this.a = textPaint;
        this.b = z;
        this.c = z2;
        this.d = dj8Var;
        this.q = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristic2 = j5g.getTextDirectionHeuristic(i2);
        Layout.Alignment alignment = b1g.a.get(i);
        boolean z5 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, gt0.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics boringMetrics = dj8Var.getBoringMetrics();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (boringMetrics == null || dj8Var.getMaxIntrinsicWidth() > f || z5) {
                z3 = true;
                this.m = false;
                z4 = false;
                textDirectionHeuristic = textDirectionHeuristic2;
                layoutCreate = mgf.a.create(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristic2, alignment, i3, truncateAt, (int) Math.ceil(d), f2, f3, i8, z, z2, i4, i5, i6, i7, iArr, iArr2);
            } else {
                this.m = true;
                z3 = true;
                layoutCreate = aa1.a.create(charSequence, textPaint, iCeil, boringMetrics, alignment, z, z2, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristic2;
                z4 = false;
            }
            this.g = layoutCreate;
            Trace.endSection();
            int iMin = Math.min(layoutCreate.getLineCount(), i3);
            this.h = iMin;
            int i9 = iMin - 1;
            this.e = (iMin >= i3 && (layoutCreate.getEllipsisCount(i9) > 0 || layoutCreate.getLineEnd(i9) != charSequence.length())) ? z3 : z4;
            long verticalPaddings = j5g.getVerticalPaddings(this);
            lt8[] lineHeightSpans = j5g.getLineHeightSpans(this);
            this.p = lineHeightSpans;
            long lineHeightPaddings = lineHeightSpans != null ? j5g.getLineHeightPaddings(lineHeightSpans) : j5g.b;
            this.i = Math.max(jdh.m2441getTopPaddingimpl(verticalPaddings), jdh.m2441getTopPaddingimpl(lineHeightPaddings));
            this.j = Math.max(jdh.m2440getBottomPaddingimpl(verticalPaddings), jdh.m2440getBottomPaddingimpl(lineHeightPaddings));
            Paint.FontMetricsInt lastLineMetrics = j5g.getLastLineMetrics(this, textPaint, textDirectionHeuristic, lineHeightSpans);
            this.o = lastLineMetrics != null ? lastLineMetrics.bottom - ((int) getLineHeight(i9)) : z4;
            this.n = lastLineMetrics;
            this.k = zm7.getEllipsizedLeftPadding$default(layoutCreate, i9, null, 2, null);
            this.l = zm7.getEllipsizedRightPadding$default(layoutCreate, i9, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @mkh
    public static /* synthetic */ void getBottomPadding$ui_text_release$annotations() {
    }

    private final float getHorizontalPadding(int i) {
        if (i == this.h - 1) {
            return this.k + this.l;
        }
        return 0.0f;
    }

    @mkh
    public static /* synthetic */ void getLayout$annotations() {
    }

    private final vi8 getLayoutHelper() {
        vi8 vi8Var = this.r;
        if (vi8Var != null) {
            t08.checkNotNull(vi8Var);
            return vi8Var;
        }
        vi8 vi8Var2 = new vi8(this.g);
        this.r = vi8Var2;
        return vi8Var2;
    }

    public static /* synthetic */ float getPrimaryHorizontal$default(y4g y4gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return y4gVar.getPrimaryHorizontal(i, z);
    }

    public static /* synthetic */ float getSecondaryHorizontal$default(y4g y4gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return y4gVar.getSecondaryHorizontal(i, z);
    }

    @mkh
    public static /* synthetic */ void getTopPadding$ui_text_release$annotations() {
    }

    public final void fillBoundingBoxes(int i, int i2, @dza float[] fArr, int i3) {
        float secondaryDownstream;
        float secondaryUpstream;
        int length = getText().length();
        if (i < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if (i >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if (i2 <= i) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (i2 > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (fArr.length - i3 < (i2 - i) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int lineForOffset = getLineForOffset(i);
        int lineForOffset2 = getLineForOffset(i2 - 1);
        w87 w87Var = new w87(this);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        while (true) {
            int lineStart = getLineStart(lineForOffset);
            int lineEnd = getLineEnd(lineForOffset);
            int iMin = Math.min(i2, lineEnd);
            float lineTop = getLineTop(lineForOffset);
            float lineBottom = getLineBottom(lineForOffset);
            boolean z = getParagraphDirection(lineForOffset) == 1;
            for (int iMax = Math.max(i, lineStart); iMax < iMin; iMax++) {
                boolean zIsRtlCharAt = isRtlCharAt(iMax);
                if (z && !zIsRtlCharAt) {
                    secondaryDownstream = w87Var.getPrimaryDownstream(iMax);
                    secondaryUpstream = w87Var.getPrimaryUpstream(iMax + 1);
                } else if (z && zIsRtlCharAt) {
                    secondaryUpstream = w87Var.getSecondaryDownstream(iMax);
                    secondaryDownstream = w87Var.getSecondaryUpstream(iMax + 1);
                } else if (z || !zIsRtlCharAt) {
                    secondaryDownstream = w87Var.getSecondaryDownstream(iMax);
                    secondaryUpstream = w87Var.getSecondaryUpstream(iMax + 1);
                } else {
                    secondaryUpstream = w87Var.getPrimaryDownstream(iMax);
                    secondaryDownstream = w87Var.getPrimaryUpstream(iMax + 1);
                }
                fArr[i3] = secondaryDownstream;
                fArr[i3 + 1] = lineTop;
                fArr[i3 + 2] = secondaryUpstream;
                fArr[i3 + 3] = lineBottom;
                i3 += 4;
            }
            if (lineForOffset == lineForOffset2) {
                return;
            } else {
                lineForOffset++;
            }
        }
    }

    public final void fillLineHorizontalBounds$ui_text_release(int i, @dza float[] fArr) {
        float secondaryDownstream;
        float secondaryUpstream;
        int lineStart = getLineStart(i);
        int lineEnd = getLineEnd(i);
        if (fArr.length < (lineEnd - lineStart) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        w87 w87Var = new w87(this);
        int i2 = 0;
        boolean z = getParagraphDirection(i) == 1;
        while (lineStart < lineEnd) {
            boolean zIsRtlCharAt = isRtlCharAt(lineStart);
            if (z && !zIsRtlCharAt) {
                secondaryDownstream = w87Var.getPrimaryDownstream(lineStart);
                secondaryUpstream = w87Var.getPrimaryUpstream(lineStart + 1);
            } else if (z && zIsRtlCharAt) {
                secondaryUpstream = w87Var.getSecondaryDownstream(lineStart);
                secondaryDownstream = w87Var.getSecondaryUpstream(lineStart + 1);
            } else if (zIsRtlCharAt) {
                secondaryUpstream = w87Var.getPrimaryDownstream(lineStart);
                secondaryDownstream = w87Var.getPrimaryUpstream(lineStart + 1);
            } else {
                secondaryDownstream = w87Var.getSecondaryDownstream(lineStart);
                secondaryUpstream = w87Var.getSecondaryUpstream(lineStart + 1);
            }
            fArr[i2] = secondaryDownstream;
            fArr[i2 + 1] = secondaryUpstream;
            i2 += 2;
            lineStart++;
        }
    }

    public final int getBottomPadding$ui_text_release() {
        return this.j;
    }

    @dza
    public final RectF getBoundingBox(int i) {
        float secondaryHorizontal;
        float secondaryHorizontal2;
        float primaryHorizontal;
        float primaryHorizontal2;
        int lineForOffset = getLineForOffset(i);
        float lineTop = getLineTop(lineForOffset);
        float lineBottom = getLineBottom(lineForOffset);
        boolean z = getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = this.g.isRtlCharAt(i);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                primaryHorizontal = getSecondaryHorizontal(i, false);
                primaryHorizontal2 = getSecondaryHorizontal(i + 1, true);
            } else if (zIsRtlCharAt) {
                primaryHorizontal = getPrimaryHorizontal(i, false);
                primaryHorizontal2 = getPrimaryHorizontal(i + 1, true);
            } else {
                secondaryHorizontal = getSecondaryHorizontal(i, false);
                secondaryHorizontal2 = getSecondaryHorizontal(i + 1, true);
            }
            float f = primaryHorizontal;
            secondaryHorizontal = primaryHorizontal2;
            secondaryHorizontal2 = f;
        } else {
            secondaryHorizontal = getPrimaryHorizontal(i, false);
            secondaryHorizontal2 = getPrimaryHorizontal(i + 1, true);
        }
        return new RectF(secondaryHorizontal, lineTop, secondaryHorizontal2, lineBottom);
    }

    public final boolean getDidExceedMaxLines() {
        return this.e;
    }

    public final boolean getFallbackLineSpacing() {
        return this.c;
    }

    public final int getHeight() {
        return (this.e ? this.g.getLineBottom(this.h - 1) : this.g.getHeight()) + this.i + this.j + this.o;
    }

    public final boolean getIncludePadding() {
        return this.b;
    }

    @dza
    public final Layout getLayout() {
        return this.g;
    }

    @dza
    public final dj8 getLayoutIntrinsics() {
        return this.d;
    }

    public final float getLineAscent(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i != this.h + (-1) || (fontMetricsInt = this.n) == null) ? this.g.getLineAscent(i) : fontMetricsInt.ascent;
    }

    public final float getLineBaseline(int i) {
        return this.i + ((i != this.h + (-1) || this.n == null) ? this.g.getLineBaseline(i) : getLineTop(i) - this.n.ascent);
    }

    public final float getLineBottom(int i) {
        if (i != this.h - 1 || this.n == null) {
            return this.i + this.g.getLineBottom(i) + (i == this.h + (-1) ? this.j : 0);
        }
        return this.g.getLineBottom(i - 1) + this.n.bottom;
    }

    public final int getLineCount() {
        return this.h;
    }

    public final float getLineDescent(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i != this.h + (-1) || (fontMetricsInt = this.n) == null) ? this.g.getLineDescent(i) : fontMetricsInt.descent;
    }

    public final int getLineEllipsisCount(int i) {
        return this.g.getEllipsisCount(i);
    }

    public final int getLineEllipsisOffset(int i) {
        return this.g.getEllipsisStart(i);
    }

    public final int getLineEnd(int i) {
        return this.g.getEllipsisStart(i) == 0 ? this.g.getLineEnd(i) : this.g.getText().length();
    }

    public final int getLineForOffset(int i) {
        return this.g.getLineForOffset(i);
    }

    public final int getLineForVertical(int i) {
        return this.g.getLineForVertical(i - this.i);
    }

    public final float getLineHeight(int i) {
        return getLineBottom(i) - getLineTop(i);
    }

    public final float getLineLeft(int i) {
        return this.g.getLineLeft(i) + (i == this.h + (-1) ? this.k : 0.0f);
    }

    public final float getLineRight(int i) {
        return this.g.getLineRight(i) + (i == this.h + (-1) ? this.l : 0.0f);
    }

    public final int getLineStart(int i) {
        return this.g.getLineStart(i);
    }

    public final float getLineTop(int i) {
        return this.g.getLineTop(i) + (i == 0 ? 0 : this.i);
    }

    public final int getLineVisibleEnd(int i) {
        if (this.g.getEllipsisStart(i) == 0) {
            return getLayoutHelper().getLineVisibleEnd(i);
        }
        return this.g.getEllipsisStart(i) + this.g.getLineStart(i);
    }

    public final float getLineWidth(int i) {
        return this.g.getLineWidth(i);
    }

    public final float getMaxIntrinsicWidth() {
        return this.d.getMaxIntrinsicWidth();
    }

    public final float getMinIntrinsicWidth() {
        return this.d.getMinIntrinsicWidth();
    }

    public final int getOffsetForHorizontal(int i, float f) {
        return this.g.getOffsetForHorizontal(i, f + ((-1) * getHorizontalPadding(i)));
    }

    public final int getParagraphDirection(int i) {
        return this.g.getParagraphDirection(i);
    }

    public final float getPrimaryHorizontal(int i, boolean z) {
        return getLayoutHelper().getHorizontalPosition(i, true, z) + getHorizontalPadding(getLineForOffset(i));
    }

    @k1b
    public final int[] getRangeForRect(@dza RectF rectF, int i, @dza wm6<? super RectF, ? super RectF, Boolean> wm6Var) {
        return Build.VERSION.SDK_INT >= 34 ? ht.a.getRangeForRect$ui_text_release(this, rectF, i, wm6Var) : a5g.getRangeForRect(this, this.g, getLayoutHelper(), rectF, i, wm6Var);
    }

    public final float getSecondaryHorizontal(int i, boolean z) {
        return getLayoutHelper().getHorizontalPosition(i, false, z) + getHorizontalPadding(getLineForOffset(i));
    }

    public final void getSelectionPath(int i, int i2, @dza Path path) {
        this.g.getSelectionPath(i, i2, path);
        if (this.i == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.i);
    }

    @dza
    public final CharSequence getText() {
        return this.g.getText();
    }

    @dza
    public final TextPaint getTextPaint() {
        return this.a;
    }

    public final int getTopPadding$ui_text_release() {
        return this.i;
    }

    @dza
    public final nwh getWordIterator() {
        nwh nwhVar = this.f;
        if (nwhVar != null) {
            return nwhVar;
        }
        nwh nwhVar2 = new nwh(this.g.getText(), 0, this.g.getText().length(), this.a.getTextLocale());
        this.f = nwhVar2;
        return nwhVar2;
    }

    public final boolean isFallbackLinespacingApplied$ui_text_release() {
        if (this.m) {
            aa1 aa1Var = aa1.a;
            Layout layout = this.g;
            t08.checkNotNull(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return aa1Var.isFallbackLineSpacingEnabled((BoringLayout) layout);
        }
        mgf mgfVar = mgf.a;
        Layout layout2 = this.g;
        t08.checkNotNull(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return mgfVar.isFallbackLineSpacingEnabled((StaticLayout) layout2, this.c);
    }

    public final boolean isLineEllipsized(int i) {
        return j5g.isLineEllipsized(this.g, i);
    }

    public final boolean isRtlCharAt(int i) {
        return this.g.isRtlCharAt(i);
    }

    public final void paint(@dza Canvas canvas) {
        if (canvas.getClipBounds(this.q)) {
            int i = this.i;
            if (i != 0) {
                canvas.translate(0.0f, i);
            }
            c1g c1gVar = j5g.a;
            c1gVar.setCanvas(canvas);
            this.g.draw(c1gVar);
            int i2 = this.i;
            if (i2 != 0) {
                canvas.translate(0.0f, (-1) * i2);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ y4g(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, float f2, float f3, boolean z, boolean z2, int i3, int i4, int i5, int i6, int i7, int i8, int[] iArr, int[] iArr2, dj8 dj8Var, int i9, oo3 oo3Var) {
        int i10 = (i9 & 8) != 0 ? 0 : i;
        TextUtils.TruncateAt truncateAt2 = (i9 & 16) != 0 ? null : truncateAt;
        int i11 = (i9 & 32) != 0 ? 2 : i2;
        this(charSequence, f, textPaint, i10, truncateAt2, i11, (i9 & 64) != 0 ? 1.0f : f2, (i9 & 128) != 0 ? 0.0f : f3, (i9 & 256) != 0 ? false : z, (i9 & 512) != 0 ? true : z2, (i9 & 1024) != 0 ? Integer.MAX_VALUE : i3, (i9 & 2048) != 0 ? 0 : i4, (i9 & 4096) != 0 ? 0 : i5, (i9 & 8192) != 0 ? 0 : i6, (i9 & 16384) != 0 ? 0 : i7, (32768 & i9) != 0 ? 0 : i8, (65536 & i9) != 0 ? null : iArr, (131072 & i9) != 0 ? null : iArr2, (i9 & 262144) != 0 ? new dj8(charSequence, textPaint, i11) : dj8Var);
    }
}
